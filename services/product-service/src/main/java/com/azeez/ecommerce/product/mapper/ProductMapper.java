package com.azeez.ecommerce.product.mapper;

import com.azeez.ecommerce.product.dto.ProductPurchaseResponseDTO;
import com.azeez.ecommerce.product.dto.ProductRequestDTO;
import com.azeez.ecommerce.product.dto.ProductResponseDTO;
import com.azeez.ecommerce.product.entity.Category;
import com.azeez.ecommerce.product.entity.Product;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class ProductMapper {
    public Product toEntity(ProductRequestDTO request) {
        if (request == null) return null;

        return Product.builder()
                .id(request.id())
                .name(request.name())
                .description(request.description())
                .availableQuantity(request.availableQuantity())
                .price(request.price())
                .category(Category.builder().id(request.categoryId()).build())
                .build();
    }

    public ProductResponseDTO toResponse(Product entity) {
        if (entity == null) return null;

        return ProductResponseDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .availableQuantity(entity.getAvailableQuantity())
                .price(entity.getPrice())
                .categoryId(Objects.isNull(entity.getCategory()) ? null : entity.getCategory().getId())
                .build();
    }

    public ProductPurchaseResponseDTO toPurchaseResponse(Product product, Double quantity) {
        if (product == null || quantity == null) return null;

        return ProductPurchaseResponseDTO.builder()
                .productId(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .quantity(quantity)
                .build();
    }
}
