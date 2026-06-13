package com.azeez.ecommerce.notification.entity;

import com.azeez.ecommerce.common.enums.NotificationType;
import com.azeez.ecommerce.messaging.consumer.order.dto.OrderConfirmation;
import com.azeez.ecommerce.messaging.consumer.payment.PaymentConfirmation;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Notification {

    @Id
    private String id;
    private NotificationType type;
    private OrderConfirmation orderConfirmation;
    private PaymentConfirmation paymentConfirmation;
    private LocalDateTime createdAt;

}
