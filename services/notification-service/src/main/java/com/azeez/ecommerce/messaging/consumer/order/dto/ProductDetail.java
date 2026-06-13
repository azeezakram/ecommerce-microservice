package com.azeez.ecommerce.messaging.consumer.order.dto;

import java.math.BigDecimal;

public record ProductDetail(
        Long productId,
        String name,
        String description,
        BigDecimal price,
        Double quantity
) {
}
