package com.azeez.ecommerce.client.product;

import com.azeez.ecommerce.client.product.dto.PurchaseRequestDTO;
import com.azeez.ecommerce.client.product.dto.PurchaseResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(
        name = "product-service",
        url = "${application.config.product-url}"
)
public interface ProductClient {
    @PostMapping("/purchase")
    List<PurchaseResponseDTO> purchaseProduct(
            @RequestBody List<PurchaseRequestDTO> requestBody
    );
}
