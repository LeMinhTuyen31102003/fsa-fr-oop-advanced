package com.ecommerce.notification;

import com.ecommerce.model.Order;

public interface NotificationService {
    void notifyOrderConfirmed(Order order);

    void notifyOrderCancelled(Order order);

    void notifyOrderShipped(Order order, String trackingNumber);
}
