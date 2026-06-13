package com.azeez.ecommerce.customer.controller;

import com.azeez.ecommerce.common.enums.ResponseMessage;
import com.azeez.ecommerce.common.template.ResponseBody;
import com.azeez.ecommerce.customer.dto.CustomerRequestDTO;
import com.azeez.ecommerce.customer.dto.CustomerResponseDTO;
import com.azeez.ecommerce.customer.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService service;

    @GetMapping("/{id}")
    public ResponseEntity<ResponseBody<CustomerResponseDTO>> findById(@PathVariable String id) {
        return ResponseEntity.status(HttpStatus.OK).body(
                new ResponseBody<>(
                        HttpStatus.FOUND.value(),
                        ResponseMessage.RESOURCE_FOUNDED.getMessage(),
                        service.findById(id)
                )
        );
    }

    @GetMapping("/exists/{id}")
    public ResponseEntity<ResponseBody<Boolean>> existsById(@PathVariable String id) {
        return ResponseEntity.status(HttpStatus.OK).body(
                new ResponseBody<>(
                        HttpStatus.OK.value(),
                        ResponseMessage.RESOURCE_EXISTS.getMessage(),
                        service.existsById(id)
                )
        );
    }

    @GetMapping
    public ResponseEntity<ResponseBody<List<CustomerResponseDTO>>> findAll() {
        return ResponseEntity.status(HttpStatus.OK).body(
                new ResponseBody<>(
                        HttpStatus.FOUND.value(),
                        ResponseMessage.RESOURCE_FOUNDED.getMessage(),
                        service.findAll()
                )
        );
    }

    @PostMapping
    public ResponseEntity<ResponseBody<String>> createCustomer(@RequestBody @Valid CustomerRequestDTO request) {
        return ResponseEntity.ok().body(
                new ResponseBody<>(
                        HttpStatus.CREATED.value(),
                        ResponseMessage.RESOURCE_CREATED.getMessage(),
                        service.createCustomer(request)
                )
        );
    }

    @PutMapping
    public ResponseEntity<Void> updateCustomer(@RequestBody @Valid CustomerRequestDTO request) {
        service.updateCustomer(request);
        return ResponseEntity.accepted().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable String id) {
        service.deleteCustomer(id);
        return ResponseEntity.accepted().build();
    }


}
