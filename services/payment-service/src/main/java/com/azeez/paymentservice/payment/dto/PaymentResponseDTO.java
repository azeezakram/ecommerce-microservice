package com.azeez.paymentservice.payment.dto;

import com.azeez.paymentservice.payment.entity.PaymentMethod;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Builder
public record PaymentResponseDTO(
        Long id,
        BigDecimal amount,
        PaymentMethod paymentMethod,
        Long orderId,
        LocalDateTime createdAt
) {

}
