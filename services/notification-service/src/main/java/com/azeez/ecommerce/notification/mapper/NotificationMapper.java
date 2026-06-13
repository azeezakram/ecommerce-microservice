package com.azeez.ecommerce.notification.mapper;

import com.azeez.ecommerce.notification.dto.NotificationRequestDTO;
import com.azeez.ecommerce.notification.dto.NotificationResponseDTO;
import com.azeez.ecommerce.notification.entity.Notification;
import org.springframework.stereotype.Service;

@Service
public class NotificationMapper {
    public Notification toEntity(NotificationRequestDTO request) {
        if (request == null) return null;

        return Notification.builder()
                .id(request.id())
                .type(request.type())
                .build();
    }

    public NotificationResponseDTO toResponse(Notification entity) {
        if (entity == null) return null;

        return NotificationResponseDTO.builder()
                .id(entity.getId())
                .type(entity.getType())
                .orderConfirmation(entity.getOrderConfirmation())
                .paymentConfirmation(entity.getPaymentConfirmation())
                .createdAt(entity.getCreatedAt())
                .build();
    }

}
