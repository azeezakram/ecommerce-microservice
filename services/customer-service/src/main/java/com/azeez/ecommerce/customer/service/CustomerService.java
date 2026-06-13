package com.azeez.ecommerce.customer.service;

import com.azeez.ecommerce.common.enums.ResponseMessage;
import com.azeez.ecommerce.customer.dto.CustomerRequestDTO;
import com.azeez.ecommerce.customer.dto.CustomerResponseDTO;
import com.azeez.ecommerce.customer.entity.Customer;
import com.azeez.ecommerce.customer.exception.ResourceNotFoundException;
import com.azeez.ecommerce.customer.mapper.CustomerMapper;
import com.azeez.ecommerce.customer.repository.CustomerRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository repository;
    private final CustomerMapper mapper;
    private static final String CUSTOMER_NOT_FOUND = "Customer with this id does not exist";

    public List<CustomerResponseDTO> findAll() {
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

    public CustomerResponseDTO findById(String id) {
        return mapper.toResponse(repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        String.format("%s :: %s", ResponseMessage.RESOURCE_NOT_FOUND.getMessage(), CUSTOMER_NOT_FOUND)
                )));
    }

    public String createCustomer(CustomerRequestDTO request) {
        var customer = repository.save(mapper.toEntity(request));
        return customer.getId();
    }

    public void updateCustomer(@Valid CustomerRequestDTO request) {
        var customer = repository.findById(request.id())
                .orElseThrow(() -> new ResourceNotFoundException(
                        String.format("%s :: %s", ResponseMessage.RESOURCE_NOT_FOUND.getMessage(), CUSTOMER_NOT_FOUND)
                ));
        mergeCustomer(request, customer);
        repository.save(mapper.toEntity(request));
    }

    private void mergeCustomer(CustomerRequestDTO request, Customer customer) {
        if (StringUtils.isNotBlank(request.firstName())) {
            customer.setFirstName(request.firstName());
        }
        if (StringUtils.isNotBlank(request.lastName())) {
            customer.setLastName(request.lastName());
        }
        if (StringUtils.isNotBlank(request.email())) {
            customer.setEmail(request.email());
        }
        if (request.address() != null) {
            customer.setAddress(request.address());
        }
    }

    public Boolean existsById(String id) {
        return repository.existsById(id);
    }

    public void deleteCustomer(String id) {
        var customer = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        String.format("%s :: %s", ResponseMessage.RESOURCE_NOT_FOUND.getMessage(), CUSTOMER_NOT_FOUND)
                ));
        repository.delete(customer);
    }
}
