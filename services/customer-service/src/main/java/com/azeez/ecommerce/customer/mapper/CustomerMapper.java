package com.azeez.ecommerce.customer.mapper;

import com.azeez.ecommerce.customer.dto.CustomerRequestDTO;
import com.azeez.ecommerce.customer.dto.CustomerResponseDTO;
import com.azeez.ecommerce.customer.entity.Customer;
import org.springframework.stereotype.Service;

@Service
public class CustomerMapper {
    public Customer toEntity(CustomerRequestDTO request) {
        if (request == null) return null;

        return Customer.builder()
                .id(request.id())
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .address(request.address())
                .build();
    }

    public CustomerResponseDTO toResponse(Customer entity) {
        if (entity == null) return null;

        return CustomerResponseDTO.builder()
                .id(entity.getId())
                .firstName(entity.getFirstName())
                .lastName(entity.getLastName())
                .email(entity.getEmail())
                .address(entity.getAddress())
                .build();
    }
}
