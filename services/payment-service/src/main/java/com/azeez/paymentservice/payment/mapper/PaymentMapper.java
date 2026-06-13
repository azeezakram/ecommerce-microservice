package com.azeez.paymentservice.payment.mapper;

import com.azeez.paymentservice.payment.dto.PaymentRequestDTO;
import com.azeez.paymentservice.payment.dto.PaymentResponseDTO;
import com.azeez.paymentservice.payment.entity.Payment;
import org.springframework.stereotype.Service;

@Service
public class PaymentMapper {
    public Payment toEntity(PaymentRequestDTO request) {
        if (request == null) return null;

        return Payment.builder()
                .id(request.id())
                .amount(request.amount())
                .paymentMethod(request.paymentMethod())
                .orderId(request.orderId())
                .build();
    }

    public PaymentResponseDTO toResponse(Payment entity) {
        if (entity == null) return null;

        return PaymentResponseDTO.builder()
                .id(entity.getId())
                .amount(entity.getAmount())
                .paymentMethod(entity.getPaymentMethod())
                .orderId(entity.getOrderId())
                .createdAt(entity.getCreatedAt())
                .build();
    }

}
