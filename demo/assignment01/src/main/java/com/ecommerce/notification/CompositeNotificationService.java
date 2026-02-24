package com.ecommerce.notification;

import com.ecommerce.model.Order;

import java.util.List;

/**
 * Composite notification service that delegates to multiple NotificationService
 * implementations.
 * Adding a new notification channel (e.g., Push Notification) requires only
 * adding a new
 * implementation and registering it here — no existing code is modified (OCP).
 */
public class CompositeNotificationService implements NotificationService {
    private final List<NotificationService> services;

    public CompositeNotificationService(List<NotificationService> services) {
        this.services = services;
    }

    @Override
    public void notifyOrderConfirmed(Order order) {
        services.forEach(s -> s.notifyOrderConfirmed(order));
    }

    @Override
    public void notifyOrderCancelled(Order order) {
        services.forEach(s -> s.notifyOrderCancelled(order));
    }

    @Override
    public void notifyOrderShipped(Order order, String trackingNumber) {
        services.forEach(s -> s.notifyOrderShipped(order, trackingNumber));
    }
}
