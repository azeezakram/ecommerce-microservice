package com.azeez.ecommerce.product.service;

import com.azeez.ecommerce.common.enums.ResponseMessage;
import com.azeez.ecommerce.product.dto.ProductPurchaseRequestDTO;
import com.azeez.ecommerce.product.dto.ProductPurchaseResponseDTO;
import com.azeez.ecommerce.product.dto.ProductRequestDTO;
import com.azeez.ecommerce.product.dto.ProductResponseDTO;
import com.azeez.ecommerce.product.entity.Product;
import com.azeez.ecommerce.product.exception.ResourceNotFoundException;
import com.azeez.ecommerce.product.mapper.ProductMapper;
import com.azeez.ecommerce.product.repository.CategoryRepository;
import com.azeez.ecommerce.product.repository.ProductRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;

    public List<ProductResponseDTO> findAll() {
        return productRepository.findAll().stream()
                .map(productMapper::toResponse)
                .toList();
    }

    public ProductResponseDTO findById(Long id) {
        return productMapper.toResponse(productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ResponseMessage.RESOURCE_NOT_FOUND.getMessage())));
    }

    public Long createProduct(ProductRequestDTO request) {
        if (request.categoryId() == null) {
            throw new ResourceNotFoundException("Category id is required");
        }

        var category = categoryRepository.findById(request.categoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        var product = productMapper.toEntity(request);
        product.setCategory(category);

        return productRepository.save(product).getId();
    }

    public void updateProduct(ProductRequestDTO request) {
        if (request.id() == null) {
            throw new ResourceNotFoundException("Product id is required");
        }
        if (request.categoryId() == null) {
            throw new ResourceNotFoundException("Category id is required");
        }

        var product = productRepository.findById(request.id()).
                orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        var category = categoryRepository.findById(request.categoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        mergeProduct(request, product);
        product.setCategory(category);
        productRepository.save(productMapper.toEntity(request));
    }

    private void mergeProduct(ProductRequestDTO request, Product product) {
        if (StringUtils.isNotBlank(request.name())) {
            product.setName(request.name());
        }
        if (StringUtils.isNotBlank(request.description())) {
            product.setDescription(request.description());
        }
        if (request.availableQuantity() != null && request.availableQuantity() > 0) {
            product.setAvailableQuantity(request.availableQuantity());
        }
        if (request.price() != null) {
            product.setPrice(request.price());
        }
    }


    public void deleteProduct(Long id) {
        var product = productRepository.findById(id).
                orElseThrow(() -> new ResourceNotFoundException(ResponseMessage.RESOURCE_NOT_EXISTS.getMessage()));
        productRepository.delete(product);
    }

    public List<ProductPurchaseResponseDTO> purchaseProducts(List<ProductPurchaseRequestDTO> request) {

        var productIds = request.stream()
                .map(ProductPurchaseRequestDTO::productId)
                .toList();

        var storedProducts = productRepository.findAllByIdInOrderById(productIds);

        if (productIds.size() != storedProducts.size()) {
            throw new ResourceNotFoundException("One or more products were not found");
        }

        var requestMap = request.stream()
                .collect(Collectors.toMap(ProductPurchaseRequestDTO::productId, r -> r));

        var purchasedProducts = new ArrayList<ProductPurchaseResponseDTO>();

        for (var product : storedProducts) {
            var productRequest = requestMap.get(product.getId());

            if (product.getAvailableQuantity() < productRequest.quantity()) {
                throw new IllegalArgumentException(
                        "Insufficient stock for product id " + product.getId()
                );
            }

            var newAvailableQuantity = product.getAvailableQuantity() - productRequest.quantity();
            product.setAvailableQuantity(newAvailableQuantity);

            purchasedProducts.add(
                    productMapper.toPurchaseResponse(product, productRequest.quantity())
            );
        }

        productRepository.saveAll(storedProducts);

        return purchasedProducts;
    }

//    public List<ProductPurchaseResponseDTO> purchaseProducts(List<ProductPurchaseRequestDTO> request) {
//        var productIds = request.stream()
//                .map(ProductPurchaseRequestDTO::productId)
//                .toList();
//
//        var storedProducts = productRepository.findAllByIdInOrderById(productIds);
//
//        if (productIds.size() != storedProducts.size()) {
//            throw new ResourceNotFoundException("One or more products were not found");
//        }
//
//        var storedRequest = request.stream()
//                .sorted(Comparator.comparing(ProductPurchaseRequestDTO::productId))
//                .toList();
//
//        var purchasedProducts = new ArrayList<ProductPurchaseResponseDTO>();
//
//        for (int i = 0; i < storedProducts.size(); i++) {
//            var product = storedProducts.get(i);
//            var productRequest = storedRequest.get(i);
//
//            if (product.getAvailableQuantity() < productRequest.quantity()) {
//                throw new IllegalArgumentException("Insufficient stock quantity for product with id " + product.getId());
//            }
//            var newAvailableQuantity = product.getAvailableQuantity() - productRequest.quantity();
//            product.setAvailableQuantity(newAvailableQuantity);
//            productRepository.save(product);
//
//            purchasedProducts.add(productMapper.toPurchaseResponse(product, productRequest.quantity()));
//        }
//
//        return purchasedProducts;
//    }
}
