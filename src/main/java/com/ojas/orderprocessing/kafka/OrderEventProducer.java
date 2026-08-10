package com.ojas.orderprocessing.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class OrderEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public OrderEventProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishOrderCreated(OrderCreatedEvent event) {
        kafkaTemplate.send(
                "order.created",
                event.orderId().toString(),
                event
        );
    }

    public void publishInventoryReserved(InventoryReservedEvent event) {
        kafkaTemplate.send(
                "inventory.reserved",
                event.orderId().toString(),
                event
        );
    }

    public void publishPaymentCompleted(PaymentCompletedEvent event) {
        kafkaTemplate.send(
                "payment.completed",
                event.orderId().toString(),
                event
        );
    }
}