package com.azeez.ecommerce.orderline.dto;

import lombok.Builder;

@Builder
public record OrderLineResponseDTO(
        Long id,
        Long orderId,
        Long productId,
        Double quantity
) {
}
