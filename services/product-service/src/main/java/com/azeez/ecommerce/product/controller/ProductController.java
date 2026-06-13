package com.azeez.ecommerce.product.controller;

import com.azeez.ecommerce.common.enums.ResponseMessage;
import com.azeez.ecommerce.common.template.ResponseBody;
import com.azeez.ecommerce.product.dto.ProductPurchaseRequestDTO;
import com.azeez.ecommerce.product.dto.ProductPurchaseResponseDTO;
import com.azeez.ecommerce.product.dto.ProductRequestDTO;
import com.azeez.ecommerce.product.dto.ProductResponseDTO;
import com.azeez.ecommerce.product.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    @GetMapping("/{id}")
    public ResponseEntity<ResponseBody<ProductResponseDTO>> findById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.FOUND).body(
                new ResponseBody<>(
                        HttpStatus.FOUND.value(),
                        ResponseMessage.RESOURCE_FOUNDED.getMessage(),
                        service.findById(id)
                )
        );
    }

    @GetMapping
    public ResponseEntity<ResponseBody<List<ProductResponseDTO>>> findAll() {
        return ResponseEntity.status(HttpStatus.FOUND).body(
                new ResponseBody<>(
                        HttpStatus.OK.value(),
                        ResponseMessage.RESOURCE_FOUNDED.getMessage(),
                        service.findAll()
                )
        );
    }

    @PostMapping
    public ResponseEntity<ResponseBody<Long>> createProduct(@RequestBody @Valid ProductRequestDTO request) {
        return ResponseEntity.ok().body(
                new ResponseBody<>(
                        HttpStatus.CREATED.value(),
                        ResponseMessage.RESOURCE_CREATED.getMessage(),
                        service.createProduct(request)
                )
        );
    }

    @PostMapping("/purchase")
    public ResponseEntity<List<ProductPurchaseResponseDTO>> purchaseProducts(
            @RequestBody @Valid List<ProductPurchaseRequestDTO> request
    ) {
        return ResponseEntity.ok().body(
                service.purchaseProducts(request)
        );
    }

    @PutMapping
    public ResponseEntity<Void> updateProduct(@RequestBody @Valid ProductRequestDTO request) {
        service.updateProduct(request);
        return ResponseEntity.accepted().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        service.deleteProduct(id);
        return ResponseEntity.accepted().build();
    }


}
