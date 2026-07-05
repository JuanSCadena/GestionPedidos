package com.gestionpedidos.service;

import com.gestionpedidos.model.Order;
import com.gestionpedidos.model.OrderStatus;
import com.gestionpedidos.model.Product;
import com.gestionpedidos.repository.CustomerRepository;
import com.gestionpedidos.repository.OrderRepository;

import java.util.List;
import java.util.Locale;
import java.util.Optional;

public class OrderService {
    private static final double DISCOUNT_THRESHOLD = 100.0;
    private static final double DISCOUNT_RATE = 0.1;

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;

    public OrderService(OrderRepository orderRepository, CustomerRepository customerRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
    }

    public Order createOrder(int id, int customerId, List<Product> products) {
        double total = calculateTotal(products);
        Order order = new Order(id, customerId, products, OrderStatus.PENDING, total);
        orderRepository.save(order);
        return order;
    }

    public double calculateTotal(List<Product> products) {
        return products.stream()
                .mapToDouble(Product::getPrice)
                .sum();
    }

    public Optional<Double> applyDiscount(Order order) {
        if (order.getTotal() > DISCOUNT_THRESHOLD) {
            return Optional.of(order.getTotal() * DISCOUNT_RATE);
        }
        return Optional.empty();
    }

    public boolean shipOrder(int orderId) {
        Optional<Order> optionalOrder = orderRepository.findById(orderId);
        if (optionalOrder.isEmpty()) {
            return false;
        }
        Order order = optionalOrder.get();
        if (order.getStatus() != OrderStatus.PENDING) {
            return false;
        }
        order.setStatus(OrderStatus.SHIPPED);
        return true;
    }

    public String getStatusDescription(Order order) {
        switch (order.getStatus()) {
            case PENDING:
                return "Order " + order.getId() + " is pending";
            case SHIPPED:
                return "Order " + order.getId() + " has been shipped";
            case DELIVERED:
                return "Order " + order.getId() + " has been delivered";
            case CANCELLED:
                return "Order " + order.getId() + " has been cancelled";
            default:
                return "Order " + order.getId() + " has unknown status";
        }
    }

    public String getOrderSummary(Order order) {
        StringBuilder summary = new StringBuilder();
        summary.append("Order ").append(order.getId()).append(" summary:\n");
        summary.append("Products: ");
        for (Product product : order.getProducts()) {
            summary.append(product.getName()).append(", ");
        }
        summary.append("\nTotal: $").append(String.format(Locale.US, "%.2f", order.getTotal()));
        return summary.toString();
    }
}
