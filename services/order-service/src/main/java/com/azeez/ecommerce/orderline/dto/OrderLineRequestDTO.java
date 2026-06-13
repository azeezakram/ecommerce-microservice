package com.azeez.ecommerce.orderline.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record OrderLineRequestDTO(
        Long id,
        @NotNull(message = "Order id is mandatory")
        Long orderId,
        @NotNull(message = "Product is mandatory")
        Long productId,
        @NotNull(message = "Quantity is mandatory")
        Double quantity
) {
}
