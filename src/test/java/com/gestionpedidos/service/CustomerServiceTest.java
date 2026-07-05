package com.gestionpedidos.service;

import com.gestionpedidos.model.Customer;
import com.gestionpedidos.repository.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomerServiceTest {
    private CustomerRepository customerRepository;
    private CustomerService customerService;

    @BeforeEach
    void setUp() {
        customerRepository = new CustomerRepository();
        customerService = new CustomerService(customerRepository);
    }

    @Test
    void shouldRegisterCustomer() {
        Customer customer = customerService.registerCustomer(1, "Juan", "juan@mail.com", "123456789");

        assertNotNull(customer);
        assertEquals(1, customer.getId());
        assertEquals("Juan", customer.getName());
        assertEquals("juan@mail.com", customer.getEmail());
    }

    @Test
    void shouldValidateCorrectEmail() {
        assertTrue(customerService.isValidEmail("test@example.com"));
    }

    @Test
    void shouldInvalidateEmailWithoutAtSign() {
        assertFalse(customerService.isValidEmail("testexample.com"));
    }

    @Test
    void shouldInvalidateEmailWithoutDot() {
        assertFalse(customerService.isValidEmail("test@example"));
    }

    @Test
    void shouldInvalidateNullEmail() {
        assertFalse(customerService.isValidEmail(null));
    }

    @Test
    void shouldInvalidateEmptyEmail() {
        assertFalse(customerService.isValidEmail(""));
    }
}
