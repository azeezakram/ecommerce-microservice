package com.azeez.ecommerce.messaging.consumer.order.dto;

import com.azeez.ecommerce.common.enums.PaymentMethod;

import java.math.BigDecimal;
import java.util.List;

public record OrderConfirmation(
        String orderReference,
        BigDecimal totalAmount,
        PaymentMethod paymentMethod,
        CustomerDetail customer,
        List<ProductDetail> products
) {
}
