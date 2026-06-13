package com.azeez.ecommerce.notification.dto;

import com.azeez.ecommerce.common.enums.NotificationType;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record NotificationRequestDTO(
        String id,
        @NotNull(message = "Notification type should be precised")
        NotificationType type
//        @NotNull(message = "Order confirmation should be present")
//        OrderConfirmation orderConfirmation,
//        @NotNull(message = "Payment confirmation should be present")
//        PaymentConfimation paymentConfimation
) {
}
