package com.gestionpedidos.service;

import com.gestionpedidos.model.Customer;
import com.gestionpedidos.model.Order;
import com.gestionpedidos.model.OrderStatus;
import com.gestionpedidos.model.Product;
import com.gestionpedidos.repository.CustomerRepository;
import com.gestionpedidos.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {
    private OrderRepository orderRepository;
    private CustomerRepository customerRepository;
    private OrderService orderService;
    private CustomerService customerService;

    @BeforeEach
    void setUp() {
        orderRepository = new OrderRepository();
        customerRepository = new CustomerRepository();
        orderService = new OrderService(orderRepository, customerRepository);
        customerService = new CustomerService(customerRepository);
    }

    @Test
    void shouldCreateOrderWithPendingStatus() {
        Product laptop = new Product(1, "Laptop", 1200.0);
        Product mouse = new Product(2, "Mouse", 25.0);
        List<Product> products = Arrays.asList(laptop, mouse);

        Order order = orderService.createOrder(1, 1, products);

        assertEquals(1, order.getId());
        assertEquals(1, order.getCustomerId());
        assertEquals(OrderStatus.PENDING, order.getStatus());
        assertEquals(1225.0, order.getTotal(), 0.01);
    }

    @Test
    void shouldCalculateTotalFromProducts() {
        Product laptop = new Product(1, "Laptop", 1200.0);
        Product mouse = new Product(2, "Mouse", 25.0);
        List<Product> products = Arrays.asList(laptop, mouse);

        double total = orderService.calculateTotal(products);

        assertEquals(1225.0, total, 0.01);
    }

    @Test
    void shouldReturnEmptyDiscountForSmallOrders() {
        Product mouse = new Product(2, "Mouse", 25.0);
        List<Product> products = Arrays.asList(mouse);
        Order order = orderService.createOrder(2, 1, products);

        Optional<Double> discount = orderService.applyDiscount(order);

        assertTrue(discount.isEmpty());
    }

    @Test
    void shouldApplyDiscountForLargeOrders() {
        Product laptop = new Product(1, "Laptop", 1200.0);
        List<Product> products = Arrays.asList(laptop);
        Order order = orderService.createOrder(3, 1, products);

        Optional<Double> discount = orderService.applyDiscount(order);

        assertTrue(discount.isPresent());
        assertEquals(120.0, discount.get(), 0.01);
    }

    @Test
    void shouldShipPendingOrder() {
        Product laptop = new Product(1, "Laptop", 1200.0);
        List<Product> products = Arrays.asList(laptop);
        orderService.createOrder(4, 1, products);

        boolean result = orderService.shipOrder(4);

        assertTrue(result);
        Order shippedOrder = orderRepository.findById(4).orElseThrow();
        assertEquals(OrderStatus.SHIPPED, shippedOrder.getStatus());
    }

    @Test
    void shouldNotShipNonPendingOrder() {
        Product laptop = new Product(1, "Laptop", 1200.0);
        List<Product> products = Arrays.asList(laptop);
        orderService.createOrder(5, 1, products);
        orderService.shipOrder(5);

        boolean result = orderService.shipOrder(5);

        assertFalse(result);
    }

    @Test
    void shouldReturnFalseWhenShippingNonExistentOrder() {
        boolean result = orderService.shipOrder(999);

        assertFalse(result);
    }

    @Test
    void shouldReturnCorrectStatusDescriptionForPending() {
        Product laptop = new Product(1, "Laptop", 1200.0);
        List<Product> products = Arrays.asList(laptop);
        Order order = orderService.createOrder(6, 1, products);

        String description = orderService.getStatusDescription(order);

        assertEquals("Order 6 is pending", description);
    }

    @Test
    void shouldReturnCorrectStatusDescriptionForShipped() {
        Product laptop = new Product(1, "Laptop", 1200.0);
        List<Product> products = Arrays.asList(laptop);
        Order order = orderService.createOrder(7, 1, products);
        orderService.shipOrder(7);

        String description = orderService.getStatusDescription(order);

        assertEquals("Order 7 has been shipped", description);
    }

    @Test
    void shouldGenerateOrderSummary() {
        Product laptop = new Product(1, "Laptop", 1200.0);
        List<Product> products = Arrays.asList(laptop);
        Order order = orderService.createOrder(8, 1, products);

        String summary = orderService.getOrderSummary(order);

        assertTrue(summary.contains("Order 8"));
        assertTrue(summary.contains("Laptop"));
        assertTrue(summary.contains("1200.00"));
    }
}
