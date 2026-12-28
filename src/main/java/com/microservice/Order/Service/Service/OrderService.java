package com.microservice.Order.Service.Service;


import com.microservice.Order.Service.Exception.OrderNotFoundException;
import com.microservice.Order.Service.Model.Order;
import com.microservice.Order.Service.Repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@Transactional
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    private final WebClient inventoryWebclient;

    public Order createOrder(Order request) {
        return orderRepository.save(request);
    }


    public Order getOrder(Long id) {
        return orderRepository.findById(id).orElseThrow(()->new OrderNotFoundException("Order not found in the DB"));
    }


    public void deleteOrder(Long id){
        orderRepository.deleteById(id);
    }


    public String checkInventroyURL(){
        return inventoryWebclient.get().uri("/inventory/check").retrieve().bodyToMono(String.class).block();
    }


}