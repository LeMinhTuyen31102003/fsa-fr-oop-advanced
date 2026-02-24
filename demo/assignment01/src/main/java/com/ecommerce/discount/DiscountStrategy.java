package com.ecommerce.discount;

import com.ecommerce.model.Product;

public interface DiscountStrategy {
    double apply(double price, Product product);
}
