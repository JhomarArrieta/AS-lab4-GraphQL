package com.banco.creditosonline.service;

import com.banco.creditosonline.entity.Customer;
import com.banco.creditosonline.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Customer createCustomer(String fullName, String documentNumber) {
        Customer customer = new Customer();
        customer.setFullName(fullName);
        customer.setDocumentNumber(documentNumber);
        return customerRepository.save(customer);
    }

    public Customer getCustomerById(Long id) {
        return customerRepository.findById(id).orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }
}