package com.ojas.orderprocessing.kafka;

import java.math.BigDecimal;

public record OrderCreatedEvent(
        Long orderId,
        String customerName,
        String productName,
        Integer quantity,
        BigDecimal totalAmount
) {
}