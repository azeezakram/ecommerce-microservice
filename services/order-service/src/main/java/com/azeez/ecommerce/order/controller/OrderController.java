package com.azeez.ecommerce.order.controller;

import com.azeez.ecommerce.common.enums.ResponseMessage;
import com.azeez.ecommerce.common.template.ResponseBody;
import com.azeez.ecommerce.order.dto.OrderRequestDTO;
import com.azeez.ecommerce.order.dto.OrderResponseDTO;
import com.azeez.ecommerce.order.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService service;

    @GetMapping("/{id}")
    public ResponseEntity<ResponseBody<OrderResponseDTO>> findById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.FOUND).body(
                new ResponseBody<>(
                        HttpStatus.FOUND.value(),
                        ResponseMessage.RESOURCE_FOUNDED.getMessage(),
                        service.findById(id)
                )
        );
    }

    @GetMapping
    public ResponseEntity<ResponseBody<List<OrderResponseDTO>>> findAll() {
        return ResponseEntity.status(HttpStatus.FOUND).body(
                new ResponseBody<>(
                        HttpStatus.FOUND.value(),
                        ResponseMessage.RESOURCE_FOUNDED.getMessage(),
                        service.findAll()
                )
        );
    }

    @PostMapping
    public ResponseEntity<ResponseBody<Long>> createOrder(@RequestBody @Valid OrderRequestDTO request) {
        return ResponseEntity.ok().body(
                new ResponseBody<>(
                        HttpStatus.CREATED.value(),
                        ResponseMessage.RESOURCE_CREATED.getMessage(),
                        service.createOrder(request)
                )
        );
    }

//    @PostMapping("/purchase")
//    public ResponseEntity<ResponseBody<List<OrderLineResponseDTO>>> purchaseProducts(
//            @RequestBody @Valid List<OrderLineRequestDTO> request
//    ) {
//        return ResponseEntity.ok().body(
//                new ResponseBody<>(
//                        HttpStatus.CREATED.value(),
//                        ResponseMessage.RESOURCE_CREATED.getMessage(),
//                        service.purchaseProducts(request)
//                )
//        );
//    }
//
//    @PutMapping
//    public ResponseEntity<Void> updateProduct(@RequestBody @Valid OrderRequestDTO request) {
//        service.updateProduct(request);
//        return ResponseEntity.accepted().build();
//    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        service.deleteProduct(id);
        return ResponseEntity.accepted().build();
    }


}
