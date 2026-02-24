package com.ecommerce.model;

public class Product {
    private final String id;
    private final String name;
    private final double price;
    private int stock;
    private final String category;

    public Product(String id, String name, double price, int stock, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.category = category;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public String getCategory() {
        return category;
    }

    public void decreaseStock() {
        this.stock--;
    }

    public void increaseStock() {
        this.stock++;
    }

    public boolean isInStock() {
        return stock > 0;
    }
}
