package com.ecommerce.notification;

import com.ecommerce.model.Order;

public class LogNotificationService implements NotificationService {
    @Override
    public void notifyOrderConfirmed(Order order) {
        System.out.println("[LOG] Order created: " + order.getOrderId() + " for customer " + order.getCustomerId());
        System.out.println("[ANALYTICS] New order: $" + order.getTotal());
    }

    @Override
    public void notifyOrderCancelled(Order order) {
        System.out.println("[LOG] Order cancelled: " + order.getOrderId());
    }

    @Override
    public void notifyOrderShipped(Order order, String trackingNumber) {
        System.out.println("[LOG] Order shipped: " + order.getOrderId());
    }
}
