package com.azeez.ecommerce.order.mapper;

import com.azeez.ecommerce.order.dto.OrderRequestDTO;
import com.azeez.ecommerce.order.dto.OrderResponseDTO;
import com.azeez.ecommerce.order.entity.Order;
import org.springframework.stereotype.Service;

@Service
public class OrderMapper {
    public Order toOrderEntity(OrderRequestDTO request) {
        if (request == null) return null;

        return Order.builder()
                .id(request.id())
                .reference(request.reference())
                .customerId(request.customerId())
                .totalAmount(request.totalAmount())
                .paymentMethod(request.paymentMethod())
                .build();
    }

    public OrderResponseDTO toOrderResponse(Order entity) {
        if (entity == null) return null;

        return OrderResponseDTO.builder()
                .id(entity.getId())
                .reference(entity.getReference())
                .totalAmount(entity.getTotalAmount())
                .paymentMethod(entity.getPaymentMethod())
                .customerId(entity.getCustomerId())
                .build();
    }

}
