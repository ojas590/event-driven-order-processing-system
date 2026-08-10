package com.ojas.orderprocessing.kafka;

import com.ojas.orderprocessing.model.OrderStatus;
import com.ojas.orderprocessing.repository.OrderRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationConsumer {

    private final OrderRepository orderRepository;

    public NotificationConsumer(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @KafkaListener(
            topics = "payment.completed",
            groupId = "notification-service"
    )
    public void handlePaymentCompleted(
            PaymentCompletedEvent event) {

        System.out.println(
                "📧 Notification Service: Order "
                        + event.orderId()
                        + " payment completed."
        );

        orderRepository.findById(event.orderId()).ifPresent(order -> {

            order.setStatus(OrderStatus.COMPLETED);
            orderRepository.save(order);

            System.out.println(
                    "🎉 Order "
                            + event.orderId()
                            + " completed successfully."
            );
        });
    }
}