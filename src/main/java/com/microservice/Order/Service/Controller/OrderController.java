package com.microservice.Order.Service.Controller;

import com.microservice.Order.Service.Model.Order;
import com.microservice.Order.Service.Service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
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


    @GetMapping("/hit/order/{name}")
    public ResponseEntity<String> orderhit(@PathVariable String name){
        log.info("hitting this one to check {}",name);
        return ResponseEntity.ok("Hitting this order controller: " + name);
    }

    @GetMapping("/added/point")
    public ResponseEntity<String> hitAnother(){
        return ResponseEntity.ok("Hitted This one");
    }

    @PostMapping("/create")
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


    @GetMapping("/env")
    public String hitthisone(){
        return "hitted the SIt";
    }

    @GetMapping("/slow")
    public ResponseEntity<Map<String, Object>> slowEndpoint() {

        long startTime = System.currentTimeMillis();

        long endTime = System.currentTimeMillis() + 25000;

        while (System.currentTimeMillis() < endTime) {
            log.info("Running the task");
        }

        long processingTime =
                (System.currentTimeMillis() - startTime) / 1000;

        log.info("Completed the Running TASK ___________ Checking with different one");

        Map<String, Object> response = new HashMap<>();

        response.put("service", "order-service");
        response.put("message", "Long-running request completed");
        response.put("processingTimeSeconds", processingTime);

        return ResponseEntity.ok(response);
    }


    @PostMapping("/hit/fake")
    public ResponseEntity<Order> createsomeOrder(@RequestBody Order order){
        return ResponseEntity.ok(service.createsomeOrder(order));
    }


}