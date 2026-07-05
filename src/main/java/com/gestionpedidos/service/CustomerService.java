package com.gestionpedidos.service;

import com.gestionpedidos.model.Customer;
import com.gestionpedidos.repository.CustomerRepository;

public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer registerCustomer(int id, String name, String email, String phone) {
        Customer customer = new Customer(id, name, email, phone);
        customerRepository.save(customer);
        return customer;
    }

    public boolean isValidEmail(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }
}
