package com.azeez.ecommerce.order.dto;

import com.azeez.ecommerce.client.product.dto.PurchaseRequestDTO;
import com.azeez.ecommerce.order.entity.PaymentMethod;
import jakarta.validation.constraints.*;
import lombok.Builder;

import java.math.BigDecimal;
import java.util.List;

@Builder
public record OrderRequestDTO(
    Long id,
    String reference,
    @Positive(message = "Order amount should be positive")
    BigDecimal totalAmount,
    @NotNull(message = "Payment method should be precised")
    PaymentMethod paymentMethod,
    @NotNull(message = "Customer should be present")
    @NotEmpty(message = "Customer should be present")
    @NotBlank(message = "Customer should be present")
    String customerId,
    @NotEmpty(message = "Order should at least contain one product")
    List<PurchaseRequestDTO> products
) {
}
