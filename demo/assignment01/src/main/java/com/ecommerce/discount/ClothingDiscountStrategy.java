package com.ecommerce.discount;

import com.ecommerce.model.Product;

/**
 * 10% discount on all clothing
 */
public class ClothingDiscountStrategy implements DiscountStrategy {
    @Override
    public double apply(double price, Product product) {
        if ("CLOTHING".equals(product.getCategory())) {
            return price * 0.90;
        }
        return price;
    }
}
