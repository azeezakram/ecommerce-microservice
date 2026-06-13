package com.azeez.ecommerce.client.customer;

public record CustomerResponseDTO(
    String id,
    String firstName,
    String lastName,
    String email
) {
}
