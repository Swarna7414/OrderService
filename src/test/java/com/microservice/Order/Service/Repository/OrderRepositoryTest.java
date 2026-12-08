
package com.microservice.Order.Service.Repository;

import com.microservice.Order.Service.Model.Order;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.Optional;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


@DataJpaTest
class OrderRepositoryTest {

    @Autowired
    private OrderRepository orderRepository;

    @Test
    void testSaveOrder() {

        // Given
        Order order = new Order(
                null,
                101L,
                5,
                "CREATED"
        );

        // When
        Order savedOrder = orderRepository.save(order);

        // Then
        assertNotNull(savedOrder.getId());
        assertEquals(101L, savedOrder.getProductId());
        assertEquals(5, savedOrder.getQuantity());
        assertEquals("CREATED", savedOrder.getStatus());
    }

    @Test
    void testFindOrderById() {

        // Given
        Order order = orderRepository.save(
                new Order(null, 102L, 3, "CREATED")
        );

        // When
        Optional<Order> result =
                orderRepository.findById(order.getId());

        // Then
        assertTrue(result.isPresent());
        assertEquals(102L, result.get().getProductId());
    }

    @Test
    void testFindAllOrders() {

        // Given
        orderRepository.save(
                new Order(null, 101L, 2, "CREATED")
        );

        orderRepository.save(
                new Order(null, 102L, 4, "CONFIRMED")
        );

        // When
        List<Order> orders = orderRepository.findAll();

        // Then
        assertEquals(2, orders.size());
    }

    @Test
    void testDeleteOrder() {


        Order order = orderRepository.save(
                new Order(null, 103L, 1, "CREATED")
        );

        Long orderId = order.getId();

        orderRepository.deleteById(orderId);


        assertFalse(orderRepository.existsById(orderId));
    }

    @Test
    void testOrderExists() {

        Order order = orderRepository.save(
                new Order(null, 104L, 6, "CREATED")
        );


        assertTrue(orderRepository.existsById(order.getId()));
    }
}
