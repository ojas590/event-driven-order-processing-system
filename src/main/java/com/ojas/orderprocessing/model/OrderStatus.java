package com.ojas.orderprocessing.model;

public enum OrderStatus {
    CREATED,
    INVENTORY_RESERVED,
    PAYMENT_PENDING,
    CONFIRMED,
    PROCESSING,
    COMPLETED,
    FAILED,
    CANCELLED
}