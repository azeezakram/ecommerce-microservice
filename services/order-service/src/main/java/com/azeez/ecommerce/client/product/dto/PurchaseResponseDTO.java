package com.azeez.ecommerce.client.product.dto;

import java.math.BigDecimal;

public record PurchaseResponseDTO(
        Long productId,
        String name,
        String description,
        BigDecimal price,
        Double quantity
) {
}
