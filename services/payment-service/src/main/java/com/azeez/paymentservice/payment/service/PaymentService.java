package com.azeez.paymentservice.payment.service;

import com.azeez.paymentservice.common.enums.ResponseMessage;
import com.azeez.paymentservice.common.exception.ResourceNotFoundException;
import com.azeez.paymentservice.messaging.producer.notification.NotificationProducer;
import com.azeez.paymentservice.messaging.producer.notification.PaymentNotificationRequest;
import com.azeez.paymentservice.payment.dto.PaymentRequestDTO;
import com.azeez.paymentservice.payment.dto.PaymentResponseDTO;
import com.azeez.paymentservice.payment.mapper.PaymentMapper;
import com.azeez.paymentservice.payment.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final PaymentMapper paymentMapper;
    private final NotificationProducer notificationProducer;

    public List<PaymentResponseDTO> findAll() {
        return paymentRepository.findAll().stream()
                .map(paymentMapper::toResponse)
                .toList();
    }

    public PaymentResponseDTO findById(Long id) {
        return paymentMapper.toResponse(paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ResponseMessage.RESOURCE_NOT_FOUND.getMessage())));
    }

    @Transactional
    public Long createPayment(PaymentRequestDTO request) {
        var payment = paymentRepository.save(paymentMapper.toEntity(request));

        notificationProducer.sendPaymentNotification(
                PaymentNotificationRequest.builder()
                        .orderReference(request.orderReference())
                        .amount(request.amount())
                        .paymentMethod(request.paymentMethod())
                        .customerFirstName(request.customer().firstName())
                        .customerLastName(request.customer().lastName())
                        .customerEmail(request.customer().email())
                        .build()
        );

        return payment.getId();
    }

    public void deleteProduct(Long id) {
        var product = paymentRepository.findById(id).
                orElseThrow(() -> new ResourceNotFoundException(ResponseMessage.RESOURCE_NOT_EXISTS.getMessage()));
        paymentRepository.delete(product);
    }

}
