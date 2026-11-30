
package com.microservice.Order.Service.Model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @Test
    void testOrderConstructorAndGetters() {

        Order order = new Order(
                1L,
                101L,
                5,
                "CREATED"
        );


        assertEquals(1L, order.getId());
        assertEquals(101L, order.getProductId());
        assertEquals(5, order.getQuantity());
        assertEquals("CREATED", order.getStatus());
    }

    @Test
    void testOrderSetters() {


        Order order = new Order();


        order.setId(2L);
        order.setProductId(202L);
        order.setQuantity(10);
        order.setStatus("CONFIRMED");


        assertEquals(2L, order.getId());
        assertEquals(202L, order.getProductId());
        assertEquals(10, order.getQuantity());
        assertEquals("CONFIRMED", order.getStatus());
    }

    @Test
    void testNoArgsConstructor() {

        Order order = new Order();

        assertNotNull(order);
        assertNull(order.getId());
        assertNull(order.getProductId());
        assertNull(order.getQuantity());
        assertNull(order.getStatus());
    }
}
