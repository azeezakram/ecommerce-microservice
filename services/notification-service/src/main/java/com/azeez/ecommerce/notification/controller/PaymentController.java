//package com.azeez.ecommerce.notification.controller;
//
//import com.azeez.paymentservice.common.enums.ResponseMessage;
//import com.azeez.paymentservice.common.template.ResponseBody;
//import com.azeez.paymentservice.payment.dto.PaymentRequestDTO;
//import com.azeez.paymentservice.payment.dto.PaymentResponseDTO;
//import com.azeez.paymentservice.payment.service.PaymentService;
//import jakarta.validation.Valid;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/v1/payment")
//@RequiredArgsConstructor
//public class PaymentController {
//
//    private final PaymentService service;
//
//    @GetMapping("/{id}")
//    public ResponseEntity<ResponseBody<PaymentResponseDTO>> findById(@PathVariable Long id) {
//        return ResponseEntity.status(HttpStatus.FOUND).body(
//                new ResponseBody<>(
//                        HttpStatus.FOUND.value(),
//                        ResponseMessage.RESOURCE_FOUNDED.getMessage(),
//                        service.findById(id)
//                )
//        );
//    }
//
//    @GetMapping
//    public ResponseEntity<ResponseBody<List<PaymentResponseDTO>>> findAll() {
//        return ResponseEntity.status(HttpStatus.FOUND).body(
//                new ResponseBody<>(
//                        HttpStatus.FOUND.value(),
//                        ResponseMessage.RESOURCE_FOUNDED.getMessage(),
//                        service.findAll()
//                )
//        );
//    }
//
//    @PostMapping
//    public ResponseEntity<ResponseBody<Long>> createPayment(@RequestBody @Valid PaymentRequestDTO request) {
//        return ResponseEntity.ok().body(
//                new ResponseBody<>(
//                        HttpStatus.CREATED.value(),
//                        ResponseMessage.RESOURCE_CREATED.getMessage(),
//                        service.createPayment(request)
//                )
//        );
//    }
//
////    @PostMapping("/purchase")
////    public ResponseEntity<ResponseBody<List<OrderLineResponseDTO>>> purchaseProducts(
////            @RequestBody @Valid List<OrderLineRequestDTO> request
////    ) {
////        return ResponseEntity.ok().body(
////                new ResponseBody<>(
////                        HttpStatus.CREATED.value(),
////                        ResponseMessage.RESOURCE_CREATED.getMessage(),
////                        service.purchaseProducts(request)
////                )
////        );
////    }
////
////    @PutMapping
////    public ResponseEntity<Void> updateProduct(@RequestBody @Valid OrderRequestDTO request) {
////        service.updateProduct(request);
////        return ResponseEntity.accepted().build();
////    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
//        service.deleteProduct(id);
//        return ResponseEntity.accepted().build();
//    }
//
//
//}
