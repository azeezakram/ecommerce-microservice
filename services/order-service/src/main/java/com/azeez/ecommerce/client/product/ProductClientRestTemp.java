//package com.azeez.ecommerce.client.product;
//
//import com.azeez.ecommerce.common.exception.BusinessException;
//import com.azeez.ecommerce.client.product.dto.PurchaseRequestDTO;
//import com.azeez.ecommerce.client.product.dto.PurchaseResponseDTO;
//import lombok.RequiredArgsConstructor;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.core.ParameterizedTypeReference;
//import org.springframework.http.*;
//import org.springframework.stereotype.Service;
//import org.springframework.web.client.RestTemplate;
//
//import java.util.List;
//
//@Service
//@RequiredArgsConstructor
//public class ProductClient {
//
//    @Value("${application.config.product-url}")
//    private String productUrl;
//    private final RestTemplate restTemplate;
//
//    public List<PurchaseResponseDTO> purchaseProduct(List<PurchaseRequestDTO> requestBody) {
//        HttpHeaders headers = new HttpHeaders();
//        headers.set(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE);
//
//        HttpEntity<List<PurchaseRequestDTO>> requestEntity = new HttpEntity<>(requestBody, headers);
//        ParameterizedTypeReference<List<PurchaseResponseDTO>> responseType = new ParameterizedTypeReference<>() {};
//        ResponseEntity<List<PurchaseResponseDTO>> responseEntity = restTemplate.exchange(
//                productUrl + "/purchase",
//                HttpMethod.POST,
//                requestEntity,
//                responseType
//        );
//
//        if (responseEntity.getStatusCode().isError()) {
//            throw new BusinessException("Ann error occurred while product purchase request:: Status code " + responseEntity.getStatusCode());
//        }
//
//        return responseEntity.getBody();
//    }
//
//}
