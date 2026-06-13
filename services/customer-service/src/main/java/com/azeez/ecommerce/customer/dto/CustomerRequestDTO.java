package com.azeez.ecommerce.customer.dto;

import com.azeez.ecommerce.customer.entity.Address;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record CustomerRequestDTO(
    String id,
    @NotNull(message = "Customer firstname is required")
    String firstName,
    @NotNull(message = "Customer lastname is required")
    String lastName,
    @NotNull(message = "Customer email is required")
    @Email(message = "Customer email is not valid")
    String email,
    Address address
) {
}
