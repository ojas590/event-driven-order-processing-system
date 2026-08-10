package com.ojas.orderprocessing.service;

import com.ojas.orderprocessing.dto.CreateOrderRequest;
import com.ojas.orderprocessing.exception.OrderNotFoundException;
import com.ojas.orderprocessing.kafka.OrderCreatedEvent;
import com.ojas.orderprocessing.kafka.OrderEventProducer;
import com.ojas.orderprocessing.model.Order;
import com.ojas.orderprocessing.model.OrderStatus;
import com.ojas.orderprocessing.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderEventProducer eventProducer;

    public OrderService(
            OrderRepository orderRepository,
            OrderEventProducer eventProducer) {

        this.orderRepository = orderRepository;
        this.eventProducer = eventProducer;
    }

    public Order createOrder(CreateOrderRequest request) {

        Order order = new Order();

        order.setCustomerName(request.customerName());
        order.setProductName(request.productName());
        order.setQuantity(request.quantity());
        order.setTotalAmount(request.totalAmount());
        order.setStatus(OrderStatus.CREATED);

        Order savedOrder = orderRepository.save(order);

        OrderCreatedEvent event = new OrderCreatedEvent(
                savedOrder.getId(),
                savedOrder.getCustomerName(),
                savedOrder.getProductName(),
                savedOrder.getQuantity(),
                savedOrder.getTotalAmount()
        );

        eventProducer.publishOrderCreated(event);

        return savedOrder;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {

        return orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));
    }

    public Order updateOrderStatus(
            Long id,
            OrderStatus status) {

        Order order = getOrderById(id);

        order.setStatus(status);

        return orderRepository.save(order);
    }

    public void deleteOrder(Long id) {

        Order order = getOrderById(id);

        orderRepository.delete(order);
    }
}