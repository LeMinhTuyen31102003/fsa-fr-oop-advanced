package com.ecommerce.stock;

import com.ecommerce.model.Product;
import com.ecommerce.repository.ProductRepository;

import java.util.List;

/**
 * Responsible solely for stock availability checks and updates (SRP).
 */
public class StockManager {
    private final ProductRepository productRepository;

    public StockManager(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public boolean isAvailable(String productId) {
        return productRepository.findById(productId)
                .map(Product::isInStock)
                .orElse(false);
    }

    public void reserveStock(List<String> productIds) {
        for (String id : productIds) {
            productRepository.findById(id).ifPresent(Product::decreaseStock);
        }
    }

    public void releaseStock(List<String> productIds) {
        for (String id : productIds) {
            productRepository.findById(id).ifPresent(Product::increaseStock);
        }
    }
}
