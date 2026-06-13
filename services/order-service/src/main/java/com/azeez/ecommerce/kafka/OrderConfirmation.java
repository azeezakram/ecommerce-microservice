package com.azeez.ecommerce.kafka;

import com.azeez.ecommerce.client.customer.CustomerResponseDTO;
import com.azeez.ecommerce.client.product.dto.PurchaseResponseDTO;
import com.azeez.ecommerce.order.entity.PaymentMethod;

import java.math.BigDecimal;
import java.util.List;

public record OrderConfirmation(
        String orderReference,
        BigDecimal totalAmout,
        PaymentMethod paymentMethod,
        CustomerResponseDTO customer,
        List<PurchaseResponseDTO> products
) {
}
