package com.ojas.orderprocessing.kafka;

public record InventoryReservedEvent(
        Long orderId,
        String productName,
        Integer quantity
) {
}