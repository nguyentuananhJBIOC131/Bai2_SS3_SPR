package com.example.customer.service;

import com.example.customer.dto.CustomerRequestDTO;
import com.example.customer.dto.CustomerResponseDTO;
import com.example.customer.dto.LoginRequestDTO;

public interface CustomerService {
    CustomerResponseDTO register(CustomerRequestDTO request);
    CustomerResponseDTO getCustomerById(Long id);
    CustomerResponseDTO login(LoginRequestDTO request);
}