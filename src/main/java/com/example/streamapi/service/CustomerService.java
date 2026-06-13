package com.example.streamapi.service;

import com.example.streamapi.dto.CustomerResponse;
import com.example.streamapi.mapper.EntityMapper;
import com.example.streamapi.repository.CustomerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<CustomerResponse> findAll() {
        return customerRepository.findAll().stream()
                .map(EntityMapper::toCustomerResponse)
                .toList();
    }

    public CustomerResponse findById(Long id) {
        return customerRepository.findById(id)
                .map(EntityMapper::toCustomerResponse)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found: " + id));
    }
}
