package com.ecommerce.notification;

import com.ecommerce.model.Order;

public class EmailNotificationService implements NotificationService {
    @Override
    public void notifyOrderConfirmed(Order order) {
        System.out.println("Sending email to " + order.getCustomerEmail() + "...");
        System.out.println("Subject: Order Confirmed - " + order.getOrderId());
        System.out.println("Body: Your order total is $" + String.format("%.2f", order.getTotal()));
    }

    @Override
    public void notifyOrderCancelled(Order order) {
        System.out.println("[EMAIL] Your order " + order.getOrderId() + " has been cancelled.");
    }

    @Override
    public void notifyOrderShipped(Order order, String trackingNumber) {
        System.out.println("[EMAIL] Your order " + order.getOrderId() + " has been shipped!");
        System.out.println("Tracking: " + trackingNumber);
    }
}
