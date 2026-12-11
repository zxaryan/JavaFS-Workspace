package com.bank.customer_service.service;

import com.bank.customer_service.entity.Customer;
import com.bank.customer_service.repository.CustomerRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@Service
public class CustomerServiceImpl implements CustomerService{
    private final CustomerRepository customerRepository;

    @Override
    public Customer createCustomer(Customer customer) {
        return null;
    }

    @Override
    public List<Customer> getAllCustomer() {
        return List.of();
    }

    @Override
    public Customer getCustomerById(UUID id) {
        return null;
    }

    @Override
    public Customer updateCustomerById(UUID id, Customer customer) {
        return null;
    }

    @Override
    public void deleteCustomerById(UUID id) {

    }
}