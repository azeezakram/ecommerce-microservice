//package com.azeez.ecommerce.notification.service;
//
//import com.azeez.ecommerce.common.enums.ResponseMessage;
//import com.azeez.ecommerce.common.exception.ResourceNotFoundException;
//import com.azeez.ecommerce.messaging.consumer.order.KafkaOrderConfirmationConsumer;
//import com.azeez.ecommerce.notification.dto.NotificationRequestDTO;
//import com.azeez.ecommerce.notification.dto.NotificationResponseDTO;
//import com.azeez.ecommerce.notification.mapper.NotificationMapper;
//import com.azeez.ecommerce.notification.repository.NotificationRepository;
//import com.azeez.paymentservice.messaging.producer.notification.NotificationProducer;
//import com.azeez.paymentservice.messaging.producer.notification.PaymentNotificationRequest;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.List;
//
//@Service
//@RequiredArgsConstructor
//public class NotificationService {
//
//    private final NotificationRepository repository;
//    private final NotificationMapper mapper;
//    private final KafkaOrderConfirmationConsumer notificationProducer;
//
//    public List<NotificationResponseDTO> findAll() {
//        return repository.findAll().stream()
//                .map(mapper::toResponse)
//                .toList();
//    }
//
//    public NotificationResponseDTO findById(Long id) {
//        return mapper.toResponse(repository.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException(ResponseMessage.RESOURCE_NOT_FOUND.getMessage())));
//    }
//
//    @Transactional
//    public Long createNotification(NotificationRequestDTO request) {
//        var payment = repository.save(mapper.toEntity(request));
//
//        notificationProducer.sendPaymentNotification(
//                PaymentNotificationRequest.builder()
//                        .orderReference(request.orderReference())
//                        .amount(request.amount())
//                        .paymentMethod(request.paymentMehod())
//                        .customerFirstName(request.customer().firstName())
//                        .customerLastName(request.customer().lastName())
//                        .customerEmail(request.customer().email())
//                        .build()
//        );
//
//        return payment.getId();
//    }
//
//    public void deleteProduct(Long id) {
//        var product = repository.findById(id).
//                orElseThrow(() -> new ResourceNotFoundException(ResponseMessage.RESOURCE_NOT_EXISTS.getMessage()));
//        repository.delete(product);
//    }
//
//}
