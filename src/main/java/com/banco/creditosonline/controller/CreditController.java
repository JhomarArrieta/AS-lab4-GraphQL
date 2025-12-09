package com.banco.creditosonline.controller;

import com.banco.creditosonline.entity.Credit;
import com.banco.creditosonline.entity.Customer;
import com.banco.creditosonline.service.CreditService;
import com.banco.creditosonline.service.CustomerService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class CreditController {

    private final CreditService creditService;
    private final CustomerService customerService;

    public CreditController(CreditService creditService, CustomerService customerService) {
        this.creditService = creditService;
        this.customerService = customerService;
    }

    // --- QUERIES (Consultas) ---

    @QueryMapping
    public Credit creditById(@Argument Long id) {
        return creditService.getCreditById(id);
    }

    @QueryMapping
    public List<Credit> creditsByCategory(@Argument String category) {
        return creditService.getCreditsByCategory(category);
    }

    @QueryMapping
    public List<Customer> allCustomers() {
        return customerService.getAllCustomers();
    }

    // --- MUTATIONS (Cambios/Creación) ---

    @MutationMapping
    public Credit createCredit(@Argument Long customerId, @Argument Double amount, @Argument String category) {
        return creditService.createCredit(customerId, amount, category);
    }

    @MutationMapping
    public Customer createCustomer(@Argument String fullName, @Argument String documentNumber) {
        return customerService.createCustomer(fullName, documentNumber);
    }
}