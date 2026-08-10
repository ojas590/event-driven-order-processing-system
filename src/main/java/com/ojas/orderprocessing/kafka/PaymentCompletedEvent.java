package com.ojas.orderprocessing.kafka;

import java.math.BigDecimal;

public record PaymentCompletedEvent(
        Long orderId,
        BigDecimal amount
) {
}