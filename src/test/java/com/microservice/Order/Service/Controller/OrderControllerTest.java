
package com.microservice.Order.Service.Controller;

import com.microservice.Order.Service.Model.Order;
import com.microservice.Order.Service.Service.OrderService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private OrderService orderService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testOrderHit() throws Exception {

        mockMvc.perform(get("/api/orders/hit/order"))
                .andExpect(status().isOk())
                .andExpect(content().string(
                        "Hitting this order controller"));
    }

    @Test
    void testCreateOrder() throws Exception {

        Order order = new Order();

        when(orderService.createOrder(any(Order.class)))
                .thenReturn(order);

        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(order)))
                .andExpect(status().isOk());

        verify(orderService, times(1))
                .createOrder(any(Order.class));
    }
}
