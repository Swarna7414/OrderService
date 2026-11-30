
package com.microservice.Order.Service.Service;

import com.microservice.Order.Service.Model.Order;
import com.microservice.Order.Service.Repository.OrderRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository repository;

    @Mock
    private InventoryClient inventoryClient;

    @InjectMocks
    private OrderService orderService;


    // 1. Test successful order creation
    @Test
    void testCreateOrder() {

        // Given
        Order order = new Order(
                null,
                101L,
                5,
                "PENDING"
        );

        when(repository.save(any(Order.class)))
                .thenReturn(order);

        // When
        Order result = orderService.createOrder(order);

        // Then
        assertNotNull(result);
        assertEquals(101L, result.getProductId());
        assertEquals(5, result.getQuantity());
        assertEquals("CONFIRMED", result.getStatus());

        verify(inventoryClient, times(1))
                .reduceStock(101L, 5);

        verify(repository, times(1))
                .save(order);
    }


    // 2. Test inventory service is called
    @Test
    void testInventoryClientCalled() {

        // Given
        Order order = new Order(
                null,
                102L,
                3,
                "PENDING"
        );

        when(repository.save(any(Order.class)))
                .thenReturn(order);

        // When
        orderService.createOrder(order);

        // Then
        verify(inventoryClient, times(1))
                .reduceStock(102L, 3);
    }


    // 3. Test order status
    @Test
    void testOrderStatusConfirmed() {

        // Given
        Order order = new Order(
                null,
                103L,
                2,
                "PENDING"
        );

        when(repository.save(any(Order.class)))
                .thenReturn(order);

        // When
        Order result = orderService.createOrder(order);

        // Then
        assertEquals("CONFIRMED", result.getStatus());
    }


    // 4. Test inventory service failure
    @Test
    void testInventoryFailure() {

        // Given
        Order order = new Order(
                null,
                104L,
                5,
                "PENDING"
        );

        doThrow(new RuntimeException(
                "Inventory service unavailable"))
                .when(inventoryClient)
                .reduceStock(104L, 5);

        // When & Then
        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> orderService.createOrder(order)
        );

        assertEquals(
                "Inventory service unavailable",
                exception.getMessage()
        );

        verify(repository, never())
                .save(any(Order.class));
    }
}
