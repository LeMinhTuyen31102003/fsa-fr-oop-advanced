package com.ecommerce;

import com.ecommerce.discount.DiscountEngine;
import com.ecommerce.model.Order;
import com.ecommerce.model.OrderItem;
import com.ecommerce.model.Product;
import com.ecommerce.notification.NotificationService;
import com.ecommerce.payment.PaymentProcessor;
import com.ecommerce.repository.OrderRepository;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.stock.StockManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * OrderService is a thin orchestrator. It delegates every sub-concern to a
 * dedicated collaborator injected through the constructor (DIP).
 *
 * SRP – This class only coordinates the order workflow.
 * OCP – Adding a new payment method, discount rule, or notification channel
 * requires zero changes here; only a new implementation + wiring in Main.
 * DIP – All dependencies are interfaces / abstract types injected from outside.
 */
public class OrderService {

    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final DiscountEngine discountEngine;
    private final PaymentProcessor paymentProcessor;
    private final NotificationService notificationService;
    private final StockManager stockManager;

    public OrderService(ProductRepository productRepository,
            OrderRepository orderRepository,
            DiscountEngine discountEngine,
            PaymentProcessor paymentProcessor,
            NotificationService notificationService,
            StockManager stockManager) {
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
        this.discountEngine = discountEngine;
        this.paymentProcessor = paymentProcessor;
        this.notificationService = notificationService;
        this.stockManager = stockManager;
    }

    public String createOrder(String customerId, String customerEmail,
            List<String> productIds, String shippingAddress) {

        // 1. Validate products and build order items
        List<OrderItem> items = new ArrayList<>();
        double subtotal = 0;

        for (String productId : productIds) {
            Optional<Product> opt = productRepository.findById(productId);
            if (opt.isEmpty()) {
                System.out.println("ERROR: Product not found: " + productId);
                return null;
            }
            Product product = opt.get();
            if (!product.isInStock()) {
                System.out.println("ERROR: Out of stock: " + product.getName());
                return null;
            }

            double finalPrice = discountEngine.applyDiscount(product.getPrice(), product);
            subtotal += finalPrice;
            items.add(new OrderItem(product.getId(), product.getName(), finalPrice));
        }

        // 2. Apply payment fee and process payment
        double total = subtotal * paymentProcessor.getFeeMultiplier();
        boolean paymentSuccess = paymentProcessor.process(total);

        if (!paymentSuccess) {
            System.out.println("ERROR: Payment failed!");
            return null;
        }

        // 3. Reserve stock
        stockManager.reserveStock(productIds);

        // 4. Persist order
        String orderId = "ORD-" + System.currentTimeMillis();
        Order order = new Order(orderId, customerId, customerEmail, items, total, shippingAddress);
        orderRepository.save(order);

        // 5. Notify
        notificationService.notifyOrderConfirmed(order);

        return orderId;
    }

    public void cancelOrder(String orderId) {
        orderRepository.findById(orderId).ifPresentOrElse(order -> {
            if (!"CONFIRMED".equals(order.getStatus())) {
                System.out.println("ERROR: Cannot cancel order in status: " + order.getStatus());
                return;
            }
            order.setStatus("CANCELLED");
            List<String> productIds = order.getItems().stream()
                    .map(OrderItem::getProductId).toList();
            stockManager.releaseStock(productIds);
            notificationService.notifyOrderCancelled(order);
        }, () -> System.out.println("ERROR: Order not found: " + orderId));
    }

    public void shipOrder(String orderId, String trackingNumber) {
        orderRepository.findById(orderId).ifPresentOrElse(order -> {
            if (!"CONFIRMED".equals(order.getStatus())) {
                System.out.println("ERROR: Cannot ship order in status: " + order.getStatus());
                return;
            }
            order.setStatus("SHIPPED");
            notificationService.notifyOrderShipped(order, trackingNumber);
        }, () -> System.out.println("ERROR: Order not found: " + orderId));
    }

    public void printAllOrders() {
        orderRepository.findAll().forEach(order -> System.out.println("Order: " + order.getOrderId()
                + " - Status: " + order.getStatus()
                + " - Total: $" + String.format("%.2f", order.getTotal())));
    }
}
