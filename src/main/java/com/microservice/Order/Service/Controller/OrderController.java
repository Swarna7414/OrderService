package com.microservice.Order.Service.Controller;


import com.microservice.Order.Service.Model.Order;
import com.microservice.Order.Service.Service.LoadTestService;
import com.microservice.Order.Service.Service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    private final LoadTestService loadTestService;

    @PostMapping("/create")
    public ResponseEntity<Order> createOrder(@RequestBody Order order){
        return ResponseEntity.ok(orderService.createOrder(order));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Order> getOrder(@PathVariable Long id){
        return ResponseEntity.ok(orderService.getOrder(id));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id){
        orderService.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/test")
    public ResponseEntity<Map<String, Object>> loadTest(@RequestParam(defaultValue = "3") int seconds){
        seconds = Math.max(1, Math.min(seconds, 5));

        long startTime = System.currentTimeMillis();

        log.info("Start Seconds {}",startTime);

        long iterations = loadTestService.genrateCompute(seconds);

        log.info("Service Iterations {}",iterations);

        long executionTime = System.currentTimeMillis()-startTime;

        Map<String, Object> response = new HashMap<>();
        response.put("service", "Order-Service");
        response.put("status", "COMPLETED");
        response.put("requestedSeconds", seconds);
        response.put("executionTimeMs", executionTime);
        response.put("totalIterations", iterations);
        response.put("instance",  System.getenv().getOrDefault("HOSTNAME", "local"));

        return ResponseEntity.ok(response);
    }

    @GetMapping("/vertical-test")
    public ResponseEntity<Map<String, Object>> verticalScalingTest(
            @RequestParam(defaultValue = "10") int seconds) {

        seconds = Math.max(1, Math.min(seconds, 30));

        long startTime = System.currentTimeMillis();

        long iterations = loadTestService.performCpuWork(seconds);

        long executionTime = System.currentTimeMillis() - startTime;

        Map<String, Object> response = new HashMap<>();

        response.put("service", "Order-Service");
        response.put("status", "COMPLETED");
        response.put("requestedSeconds", seconds);
        response.put("executionTimeMs", executionTime);
        response.put("totalIterations", iterations);
        response.put("instance",
                System.getenv().getOrDefault("HOSTNAME", "local"));

        return ResponseEntity.ok(response);
    }


    @GetMapping("check-inventory")
    public ResponseEntity<String> getInventory(){
        return ResponseEntity.ok(orderService.checkInventroyURL());
    }


    @GetMapping("/check")
    public ResponseEntity<String> check(){
        log.info("Hitted Perfectly");
        return ResponseEntity.ok("Working Perfectly");
    }

}