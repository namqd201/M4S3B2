package com.tmdt.m4s3b2.service;

import com.tmdt.m4s3b2.dto.CustomerRequestDTO;
import com.tmdt.m4s3b2.dto.CustomerResponseDTO;
import com.tmdt.m4s3b2.entity.Customer;
import com.tmdt.m4s3b2.exception.CustomerNotFoundException;
import com.tmdt.m4s3b2.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    public CustomerResponseDTO register(CustomerRequestDTO request) {
        if (customerRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        Customer customer = new Customer();
        customer.setFullName(request.getFullName());
        customer.setEmail(request.getEmail());
        customer.setPassword(passwordEncoder.encode(request.getPassword()));

        Customer saved = customerRepository.save(customer);

        return mapToResponseDTO(saved);
    }

    public CustomerResponseDTO getCustomerById(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException("Khách hàng với ID " + id + " không tồn tại!"));
        return mapToResponseDTO(customer);
    }

    public CustomerResponseDTO login(String email, String password) {
        Customer customer = customerRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("email or password incorrect"));

        if (!passwordEncoder.matches(password, customer.getPassword())) {
            throw new RuntimeException("email or password incorrect");
        }

        return mapToResponseDTO(customer);
    }

    private CustomerResponseDTO mapToResponseDTO(Customer customer) {
        CustomerResponseDTO dto = new CustomerResponseDTO();
        dto.setId(customer.getId());
        dto.setFullName(customer.getFullName());
        dto.setEmail(customer.getEmail());
        return dto;
    }
}
