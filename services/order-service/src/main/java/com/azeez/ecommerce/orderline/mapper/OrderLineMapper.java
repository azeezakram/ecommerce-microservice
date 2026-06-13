package com.azeez.ecommerce.orderline.mapper;

import com.azeez.ecommerce.order.dto.OrderRequestDTO;
import com.azeez.ecommerce.order.dto.OrderResponseDTO;
import com.azeez.ecommerce.order.entity.Order;
import com.azeez.ecommerce.orderline.dto.OrderLineRequestDTO;
import com.azeez.ecommerce.orderline.dto.OrderLineResponseDTO;
import com.azeez.ecommerce.orderline.entity.OrderLine;
import org.springframework.stereotype.Service;

@Service
public class OrderLineMapper {
    public OrderLine toOrderEntity(OrderLineRequestDTO request) {
        if (request == null) return null;

        return OrderLine.builder()
                .id(request.id())
                .order(
                        Order.builder().id(request.orderId()).build()
                )
                .productId(request.productId())
                .quantity(request.quantity())
                .build();
    }

    public OrderLineResponseDTO toOrderResponse(OrderLine entity) {
        if (entity == null) return null;

        return OrderLineResponseDTO.builder()
                .id(entity.getId())
                .orderId(entity.getOrder().getId())
                .productId(entity.getProductId())
                .quantity(entity.getQuantity())
                .build();
    }
}
