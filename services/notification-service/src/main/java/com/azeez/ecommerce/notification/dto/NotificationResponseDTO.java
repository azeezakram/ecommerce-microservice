package com.azeez.ecommerce.notification.dto;

import com.azeez.ecommerce.common.enums.NotificationType;
import com.azeez.ecommerce.messaging.consumer.order.dto.OrderConfirmation;
import com.azeez.ecommerce.messaging.consumer.payment.PaymentConfirmation;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record NotificationResponseDTO(
        String id,
        NotificationType type,
        OrderConfirmation orderConfirmation,
        PaymentConfirmation paymentConfirmation,
        LocalDateTime createdAt
) {

}
