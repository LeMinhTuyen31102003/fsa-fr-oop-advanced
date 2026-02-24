package com.ecommerce.model;

public class OrderItem {
    private final String productId;
    private final String productName;
    private final double finalPrice;

    public OrderItem(String productId, String productName, double finalPrice) {
        this.productId = productId;
        this.productName = productName;
        this.finalPrice = finalPrice;
    }

    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getFinalPrice() {
        return finalPrice;
    }
}
