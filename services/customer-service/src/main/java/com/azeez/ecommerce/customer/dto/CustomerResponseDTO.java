package com.azeez.ecommerce.customer.dto;

import com.azeez.ecommerce.customer.entity.Address;
import lombok.Builder;

@Builder
public record CustomerResponseDTO(
    String id,
    String firstName,
    String lastName,
    String email,
    Address address
) {

}
