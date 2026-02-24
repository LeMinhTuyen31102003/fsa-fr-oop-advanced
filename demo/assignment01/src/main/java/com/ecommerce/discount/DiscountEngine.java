package com.ecommerce.discount;

import com.ecommerce.model.Product;

import java.util.List;

/**
 * Applies a chain of discount strategies in order.
 * The first strategy that changes the price wins (or they can all be composed).
 */
public class DiscountEngine {
    private final List<DiscountStrategy> strategies;

    public DiscountEngine(List<DiscountStrategy> strategies) {
        this.strategies = strategies;
    }

    public double applyDiscount(double originalPrice, Product product) {
        double price = originalPrice;
        for (DiscountStrategy strategy : strategies) {
            double discounted = strategy.apply(price, product);
            if (discounted < price) {
                return discounted; // first matching discount wins
            }
        }
        return price;
    }
}
