package com.ecommerce.payment;

public interface PaymentProcessor {
    /**
     * Processes payment for the given amount.
     * 
     * @return true if payment succeeded, false otherwise
     */
    boolean process(double amount);

    /**
     * Returns the fee multiplier applied to the total (e.g., 1.03 for 3% fee).
     */
    double getFeeMultiplier();
}
