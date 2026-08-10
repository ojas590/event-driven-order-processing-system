package com.ojas.orderprocessing.kafka;

import com.ojas.orderprocessing.model.OrderStatus;
import com.ojas.orderprocessing.repository.OrderRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class PaymentConsumer {

    private final OrderRepository orderRepository;
    private final OrderEventProducer eventProducer;

    public PaymentConsumer(
            OrderRepository orderRepository,
            OrderEventProducer eventProducer) {

        this.orderRepository = orderRepository;
        this.eventProducer = eventProducer;
    }

    @KafkaListener(
            topics = "inventory.reserved",
            groupId = "payment-service"
    )
    public void handleInventoryReserved(
            InventoryReservedEvent event) {

        System.out.println(
                "💳 Payment Service: Processing payment for order "
                        + event.orderId()
        );

        orderRepository.findById(event.orderId()).ifPresent(order -> {

            order.setStatus(OrderStatus.CONFIRMED);
            orderRepository.save(order);

            System.out.println(
                    "✅ Payment completed for order "
                            + event.orderId()
            );

            eventProducer.publishPaymentCompleted(
                    new PaymentCompletedEvent(
                            order.getId(),
                            order.getTotalAmount()
                    )
            );
        });
    }
}