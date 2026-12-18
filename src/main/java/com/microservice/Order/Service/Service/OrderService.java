package com.microservice.Order.Service.Service;

import com.microservice.Order.Service.Model.Order;
import com.microservice.Order.Service.Repository.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderRepository repository;

    private final InventoryClient inventoryClient;

    public OrderService(
            OrderRepository repository,
            InventoryClient inventoryClient) {

        this.repository = repository;
        this.inventoryClient = inventoryClient;
    }


    public Order createOrder(Order order) {


        inventoryClient.reduceStock(
                order.getProductId(),
                order.getQuantity());


        order.setStatus("CONFIRMED");

        return repository.save(order);
    }


    public Order createsomeOrder(Order order){
        return repository.save(order);
    }
}