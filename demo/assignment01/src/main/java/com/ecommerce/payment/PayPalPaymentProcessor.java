package com.ecommerce.payment;

public class PayPalPaymentProcessor implements PaymentProcessor {
    @Override
    public boolean process(double amount) {
        System.out.println("Redirecting to PayPal for $" + String.format("%.2f", amount) + "...");
        return Math.random() > 0.05; // 95% success rate
    }

    @Override
    public double getFeeMultiplier() {
        return 1.025; // 2.5% fee
    }
}
