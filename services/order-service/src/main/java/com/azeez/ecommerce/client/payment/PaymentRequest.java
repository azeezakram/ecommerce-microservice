package com.azeez.ecommerce.client.payment;

import com.azeez.ecommerce.client.customer.CustomerResponseDTO;
import com.azeez.ecommerce.order.entity.PaymentMethod;
import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record PaymentRequest(
        Long id,
        BigDecimal amount,
        PaymentMethod paymentMethod,
        Long orderId,
        String orderReference,
        CustomerResponseDTO customer
) {
}
