package com.azeez.ecommerce.product.dto;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record ProductResponseDTO(
        Long id,
        String name,
        String description,
        Double availableQuantity,
        BigDecimal price,
        Long categoryId
) {

}
