package com.gestionpedidos;

import com.gestionpedidos.model.Customer;
import com.gestionpedidos.model.Order;
import com.gestionpedidos.model.Product;
import com.gestionpedidos.repository.CustomerRepository;
import com.gestionpedidos.repository.OrderRepository;
import com.gestionpedidos.service.CustomerService;
import com.gestionpedidos.service.OrderService;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        OrderRepository orderRepository = new OrderRepository();
        CustomerRepository customerRepository = new CustomerRepository();
        OrderService orderService = new OrderService(orderRepository, customerRepository);
        CustomerService customerService = new CustomerService(customerRepository);

        Customer customer = customerService.registerCustomer(1, "Juan", "juan@mail.com", "123456789");

        Product laptop = new Product(1, "Laptop", 1200.0);
        Product mouse = new Product(2, "Mouse", 25.0);
        List<Product> products = Arrays.asList(laptop, mouse);

        Order order = orderService.createOrder(1, customer.getId(), products);

        System.out.println(orderService.getOrderSummary(order));

        orderService.shipOrder(order.getId());
        System.out.println(orderService.getStatusDescription(order));
    }
}
