package com.ojas.orderprocessing.kafka;

import com.ojas.orderprocessing.model.OrderStatus;
import com.ojas.orderprocessing.repository.OrderRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class InventoryConsumer {

    private final OrderRepository orderRepository;
    private final OrderEventProducer eventProducer;

    public InventoryConsumer(
            OrderRepository orderRepository,
            OrderEventProducer eventProducer) {

        this.orderRepository = orderRepository;
        this.eventProducer = eventProducer;
    }

    @KafkaListener(
            topics = "order.created",
            groupId = "inventory-service"
    )
    public void handleOrderCreated(OrderCreatedEvent event) {

        System.out.println(
                "📦 Inventory Service: Processing order "
                        + event.orderId()
        );

        orderRepository.findById(event.orderId()).ifPresent(order -> {

            order.setStatus(OrderStatus.INVENTORY_RESERVED);
            orderRepository.save(order);

            System.out.println(
                    "✅ Inventory reserved for order "
                            + event.orderId()
            );

            eventProducer.publishInventoryReserved(
                    new InventoryReservedEvent(
                            event.orderId(),
                            event.productName(),
                            event.quantity()
                    )
            );
        });
    }
}