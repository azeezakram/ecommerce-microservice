package com.azeez.ecommerce.order.service;

import com.azeez.ecommerce.client.customer.CustomerClient;
import com.azeez.ecommerce.client.payment.PaymentClient;
import com.azeez.ecommerce.client.payment.PaymentRequest;
import com.azeez.ecommerce.client.product.ProductClient;
import com.azeez.ecommerce.client.product.dto.PurchaseRequestDTO;
import com.azeez.ecommerce.common.enums.ResponseMessage;
import com.azeez.ecommerce.common.exception.ResourceNotFoundException;
import com.azeez.ecommerce.kafka.OrderConfirmation;
import com.azeez.ecommerce.kafka.OrderProducer;
import com.azeez.ecommerce.order.dto.OrderRequestDTO;
import com.azeez.ecommerce.order.dto.OrderResponseDTO;
import com.azeez.ecommerce.order.mapper.OrderMapper;
import com.azeez.ecommerce.order.repository.OrderRepository;
import com.azeez.ecommerce.orderline.dto.OrderLineRequestDTO;
import com.azeez.ecommerce.orderline.service.OrderLineService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final CustomerClient customerClient;
    private final ProductClient productClient;
    private final PaymentClient paymentClient;
    private final OrderRepository orderRepository;
    private final OrderLineService orderLineService;
    private final OrderMapper orderMapper;
    private final OrderProducer orderProducer;

    public List<OrderResponseDTO> findAll() {
        return orderRepository.findAll().stream()
                .map(orderMapper::toOrderResponse)
                .toList();
    }

    public OrderResponseDTO findById(Long id) {
        return orderMapper.toOrderResponse(orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ResponseMessage.RESOURCE_NOT_FOUND.getMessage())));
    }

    public Long createOrder(OrderRequestDTO request) {
        if (request.customerId() == null) {
            throw new ResourceNotFoundException("Customer id is required");
        }

        var customer = this.customerClient.findById(request.customerId()).data();

        if (customer == null) {
            throw new ResourceNotFoundException("Cannot create order:: Customer not found");
        }

        var purchasedProducts = productClient.purchaseProduct(request.products());

        var order = orderRepository.save(orderMapper.toOrderEntity(request));

        for (PurchaseRequestDTO purchaseRequest : request.products()) {
            orderLineService.saveOrderLine(
                    new OrderLineRequestDTO(
                            null,
                            order.getId(),
                            purchaseRequest.productId(),
                            purchaseRequest.quantity()
                    )
            );
        }

        var paymentRequest = PaymentRequest.builder()
                .amount(request.totalAmount())
                .paymentMethod(request.paymentMethod())
                .orderId(order.getId())
                .orderReference(order.getReference())
                .customer(customer)
                .build();

        paymentClient.requestOrderPayment(paymentRequest);

        orderProducer.sendOrderConfirmation(
                new OrderConfirmation(
                        request.reference(),
                        request.totalAmount(),
                        request.paymentMethod(),
                        customer,
                        purchasedProducts
                )
        );

        return order.getId();
    }

    public void deleteProduct(Long id) {
        var product = orderRepository.findById(id).
                orElseThrow(() -> new ResourceNotFoundException(ResponseMessage.RESOURCE_NOT_EXISTS.getMessage()));
        orderRepository.delete(product);
    }

}
