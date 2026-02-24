package com.ecommerce.payment;

public class BankTransferPaymentProcessor implements PaymentProcessor {
    @Override
    public boolean process(double amount) {
        System.out.println("Waiting for bank transfer confirmation of $" + String.format("%.2f", amount) + "...");
        return true; // Always succeeds (manual verification later)
    }

    @Override
    public double getFeeMultiplier() {
        return 1.0; // No fee
    }
}
