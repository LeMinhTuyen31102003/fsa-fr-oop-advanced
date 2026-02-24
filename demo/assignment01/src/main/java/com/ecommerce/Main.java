package com.ecommerce;

import com.ecommerce.discount.ClothingDiscountStrategy;
import com.ecommerce.discount.DiscountEngine;
import com.ecommerce.discount.ElectronicsDiscountStrategy;
import com.ecommerce.notification.CompositeNotificationService;
import com.ecommerce.notification.EmailNotificationService;
import com.ecommerce.notification.LogNotificationService;
import com.ecommerce.notification.SmsNotificationService;
import com.ecommerce.payment.CreditCardPaymentProcessor;
import com.ecommerce.repository.OrderRepository;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.stock.StockManager;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Compose dependencies (Dependency Injection / DIP)
        ProductRepository productRepository = new ProductRepository();
        OrderRepository orderRepository = new OrderRepository();

        DiscountEngine discountEngine = new DiscountEngine(List.of(
                new ElectronicsDiscountStrategy(),
                new ClothingDiscountStrategy()));

        CreditCardPaymentProcessor paymentProcessor = new CreditCardPaymentProcessor();

        CompositeNotificationService notificationService = new CompositeNotificationService(List.of(
                new EmailNotificationService(),
                new SmsNotificationService(),
                new LogNotificationService()));

        StockManager stockManager = new StockManager(productRepository);

        OrderService service = new OrderService(
                productRepository,
                orderRepository,
                discountEngine,
                paymentProcessor,
                notificationService,
                stockManager);

        // Create order (payment method is now a concern of the injected
        // PaymentProcessor)
        String orderId = service.createOrder(
                "CUST-001",
                "john@example.com",
                Arrays.asList("P001", "P002"),
                "123 Main St, City");

        if (orderId != null) {
            System.out.println("\n=== Order Created: " + orderId + " ===\n");
            service.shipOrder(orderId, "TRACK-12345");
        }

        System.out.println("\n=== All Orders ===");
        service.printAllOrders();
    }
}
