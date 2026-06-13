package com.azeez.ecommerce.messaging.consumer.order.dto;

public record CustomerDetail(
        String id,
        String firstName,
        String lastName,
        String email
) {
}
