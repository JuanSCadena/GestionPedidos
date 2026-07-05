package com.gestionpedidos.repository;

import com.gestionpedidos.model.Customer;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CustomerRepository {
    private final List<Customer> customers = new ArrayList<>();

    public void save(Customer customer) {
        customers.add(customer);
    }

    public Optional<Customer> findById(int id) {
        return customers.stream()
                .filter(customer -> customer.getId() == id)
                .findFirst();
    }

    public List<Customer> findAll() {
        return new ArrayList<>(customers);
    }
}
