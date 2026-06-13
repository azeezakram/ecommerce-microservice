package com.azeez.ecommerce.product.dto;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record ProductPurchaseResponseDTO(
        Long productId,
        String name,
        String description,
        BigDecimal price,
        Double quantity
) {
}
