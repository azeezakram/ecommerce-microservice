package com.azeez.paymentservice.payment.dto;

import com.azeez.paymentservice.payment.entity.PaymentMethod;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record PaymentRequestDTO(
        Long id,
        @Positive(message = "Payment amount should be positive")
        BigDecimal amount,
        @NotNull(message = "Payment method should be precised")
        PaymentMethod paymentMethod,
        @NotNull(message = "Order should be present")
        Long orderId,
        String orderReference,
        CustomerDetail customer
) {
}
