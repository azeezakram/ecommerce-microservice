package com.azeez.ecommerce.orderline.service;

import com.azeez.ecommerce.common.enums.ResponseMessage;
import com.azeez.ecommerce.common.exception.ResourceNotFoundException;
import com.azeez.ecommerce.order.dto.OrderResponseDTO;
import com.azeez.ecommerce.order.service.OrderService;
import com.azeez.ecommerce.orderline.dto.OrderLineRequestDTO;
import com.azeez.ecommerce.orderline.dto.OrderLineResponseDTO;
import com.azeez.ecommerce.orderline.mapper.OrderLineMapper;
import com.azeez.ecommerce.orderline.repository.OrderLineRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class OrderLineService {

    private final OrderLineRepository repository;
    private final OrderLineMapper mapper;

    public List<OrderLineResponseDTO> findAll() {
        return repository.findAll().stream()
                .map(mapper::toOrderResponse)
                .toList();
    }

    public OrderLineResponseDTO findById(Long id) {
        return mapper.toOrderResponse(repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ResponseMessage.RESOURCE_NOT_FOUND.getMessage())));
    }

    public List<OrderLineResponseDTO> findAllByOrderId(Long id) {
        return repository.findAllByOrderId(id).stream()
                .map(mapper::toOrderResponse)
                .toList();
    }

    public Long saveOrderLine(OrderLineRequestDTO request) {
        var order = mapper.toOrderEntity(request);
        return repository.save(order).getId();
    }

}
