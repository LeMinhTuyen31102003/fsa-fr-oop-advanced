package com.ecommerce.model;

import java.util.List;

public class Order {
    private final String orderId;
    private final String customerId;
    private final String customerEmail;
    private final List<OrderItem> items;
    private final double total;
    private String status;
    private final String shippingAddress;

    public Order(String orderId, String customerId, String customerEmail,
            List<OrderItem> items, double total, String shippingAddress) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.customerEmail = customerEmail;
        this.items = items;
        this.total = total;
        this.status = "CONFIRMED";
        this.shippingAddress = shippingAddress;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public double getTotal() {
        return total;
    }

    public String getStatus() {
        return status;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
