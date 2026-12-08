package com.microservice.Order.Service.Controller;

import com.microservice.Order.Service.Model.Order;
import com.microservice.Order.Service.Service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }


    @GetMapping("/hit/order")
    public ResponseEntity<String> orderhit(){
        return ResponseEntity.ok("Hitting this order controller");
    }

    @GetMapping("/added/point")
    public ResponseEntity<String> hitAnother(){
        return ResponseEntity.ok("Hitted This one");
    }

    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        log.info("Hitting this point");
        return service.createOrder(order);
    }
}