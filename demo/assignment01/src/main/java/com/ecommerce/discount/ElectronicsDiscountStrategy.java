package com.ecommerce.discount;

import com.ecommerce.model.Product;

/**
 * 5% discount on electronics with price > 500
 */
public class ElectronicsDiscountStrategy implements DiscountStrategy {
    @Override
    public double apply(double price, Product product) {
        if ("ELECTRONICS".equals(product.getCategory()) && price > 500) {
            return price * 0.95;
        }
        return price;
    }
}
