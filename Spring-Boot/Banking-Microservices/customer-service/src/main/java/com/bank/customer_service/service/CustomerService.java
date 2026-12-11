package com.bank.customer_service.service;

import com.bank.customer_service.entity.Customer;

import java.util.List;
import java.util.UUID;

public interface CustomerService {
    Customer createCustomer(Customer customer);
    List<Customer> getAllCustomer();
    Customer getCustomerById(UUID id);
    Customer updateCustomerById(UUID id, Customer customer);
    void deleteCustomerById(UUID id);
}
