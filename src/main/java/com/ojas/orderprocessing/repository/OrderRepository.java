package com.ojas.orderprocessing.repository;

import com.ojas.orderprocessing.model.Order;
import com.ojas.orderprocessing.model.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByStatus(OrderStatus status);
}