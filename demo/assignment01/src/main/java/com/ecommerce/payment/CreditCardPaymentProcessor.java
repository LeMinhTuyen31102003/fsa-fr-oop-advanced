package com.ecommerce.payment;

public class CreditCardPaymentProcessor implements PaymentProcessor {
    @Override
    public boolean process(double amount) {
        System.out.println("Processing credit card payment of $" + String.format("%.2f", amount) + "...");
        return Math.random() > 0.1; // 90% success rate simulation
    }

    @Override
    public double getFeeMultiplier() {
        return 1.03; // 3% fee
    }
}
