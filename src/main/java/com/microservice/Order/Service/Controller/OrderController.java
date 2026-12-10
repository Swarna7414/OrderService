package com.microservice.Order.Service.Controller;

import com.microservice.Order.Service.Model.Order;
import com.microservice.Order.Service.Service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;


@Slf4j
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService service;

    @Value("${spring.application.name}")
    private String applicationName;

    @Value("${spring.datasource.url}")
    private String databaseUrl;

    @Value("${server.port}")
    private String serverPort;

    @Value("${inventory.service.url}")
    private String inventoryServiceUrl;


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


    @GetMapping("/api/orders/config")
    public Map<String, String> getConfigurations() {

        return Map.of(
                "applicationName", applicationName,
                "databaseUrl", databaseUrl,
                "serverPort", serverPort,
                "inventoryServiceUrl", inventoryServiceUrl
        );
    }


    @GetMapping("/newendpoint")
    public Map<String, String> retrunname(){
        return Map.of(
                "New version is running","This one"
        );
    }
}