package com.microservice.Order.Service.Repository;

import com.microservice.Order.Service.Model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
