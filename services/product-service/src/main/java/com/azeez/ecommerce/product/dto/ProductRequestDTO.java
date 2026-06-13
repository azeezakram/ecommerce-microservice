package com.azeez.ecommerce.product.dto;

import jakarta.validation.constraints.*;
import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record ProductRequestDTO(
    Long id,
    @NotNull(message = "Name is required")
    @Size(max = 255)
    String name,
    @NotNull(message = "Description is required")
    @Size(max = 255)
    String description,
    @Positive(message = "Available quantity should be positive")
    Double availableQuantity,
    @Positive(message = "Price should be positive")
    BigDecimal price,
    @NotNull(message = "Product category is required")
    Long categoryId
) {
}
