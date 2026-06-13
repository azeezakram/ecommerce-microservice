package com.azeez.ecommerce.orderline.controller;

import com.azeez.ecommerce.common.enums.ResponseMessage;
import com.azeez.ecommerce.common.template.ResponseBody;
import com.azeez.ecommerce.orderline.dto.OrderLineResponseDTO;
import com.azeez.ecommerce.orderline.service.OrderLineService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/order-line")
@RequiredArgsConstructor
public class OrderLineController {

    private final OrderLineService service;

    @GetMapping("/{id}")
    public ResponseEntity<ResponseBody<OrderLineResponseDTO>> findById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.FOUND).body(
                new ResponseBody<>(
                        HttpStatus.FOUND.value(),
                        ResponseMessage.RESOURCE_FOUNDED.getMessage(),
                        service.findById(id)
                )
        );
    }

    @GetMapping("/by-order/{id}")
    public ResponseEntity<ResponseBody<List<OrderLineResponseDTO>>> findAllByOrderId(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.FOUND).body(
                new ResponseBody<>(
                        HttpStatus.FOUND.value(),
                        ResponseMessage.RESOURCE_FOUNDED.getMessage(),
                        service.findAllByOrderId(id)
                )
        );
    }

    @GetMapping
    public ResponseEntity<ResponseBody<List<OrderLineResponseDTO>>> findAll() {
        return ResponseEntity.status(HttpStatus.FOUND).body(
                new ResponseBody<>(
                        HttpStatus.FOUND.value(),
                        ResponseMessage.RESOURCE_FOUNDED.getMessage(),
                        service.findAll()
                )
        );
    }

//    @PostMapping
//    public ResponseEntity<ResponseBody<Long>> saveOrderLine(
//            @RequestBody @Valid OrderLineRequestDTO request
//    ) {
//        return ResponseEntity.ok().body(
//                new ResponseBody<>(
//                        HttpStatus.CREATED.value(),
//                        ResponseMessage.RESOURCE_CREATED.getMessage(),
//                        service.saveOrderLine(request)
//                )
//        );
//    }

//    @PutMapping
//    public ResponseEntity<Void> updateProduct(@RequestBody @Valid OrderRequestDTO request) {
//        service.updateProduct(request);
//        return ResponseEntity.accepted().build();
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
//        service.deleteProduct(id);
//        return ResponseEntity.accepted().build();
//    }


}
