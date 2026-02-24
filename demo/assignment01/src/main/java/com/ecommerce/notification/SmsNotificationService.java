package com.ecommerce.notification;

import com.ecommerce.model.Order;

public class SmsNotificationService implements NotificationService {
    @Override
    public void notifyOrderConfirmed(Order order) {
        // SMS confirmation not implemented in original; no-op
    }

    @Override
    public void notifyOrderCancelled(Order order) {
        // SMS cancellation not implemented in original; no-op
    }

    @Override
    public void notifyOrderShipped(Order order, String trackingNumber) {
        System.out.println("[SMS] Order shipped: " + trackingNumber);
    }
}
