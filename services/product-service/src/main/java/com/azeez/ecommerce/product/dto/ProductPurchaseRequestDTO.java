package com.azeez.ecommerce.product.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record ProductPurchaseRequestDTO(
        @NotNull(message = "Product is mandatory")
        Long productId,
        @NotNull(message = "Quantity is mandatory")
        Double quantity
) {
}
