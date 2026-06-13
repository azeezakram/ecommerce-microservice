package com.azeez.ecommerce.order.dto;

import com.azeez.ecommerce.order.entity.PaymentMethod;
import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record OrderResponseDTO(
        Long id,
        String reference,
        BigDecimal totalAmount,
        PaymentMethod paymentMethod,
        String customerId
) {

}
