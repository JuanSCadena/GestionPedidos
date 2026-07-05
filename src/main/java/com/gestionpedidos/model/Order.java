package com.gestionpedidos.model;

import java.util.List;

public class Order {
    private int id;
    private int customerId;
    private List<Product> products;
    private OrderStatus status;
    private double total;

    public Order(int id, int customerId, List<Product> products, OrderStatus status, double total) {
        this.id = id;
        this.customerId = customerId;
        this.products = products;
        this.status = status;
        this.total = total;
    }

    public int getId() {
        return id;
    }

    public int getCustomerId() {
        return customerId;
    }

    public List<Product> getProducts() {
        return products;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public double getTotal() {
        return total;
    }
}
