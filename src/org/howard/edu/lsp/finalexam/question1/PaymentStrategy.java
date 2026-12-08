package org.howard.edu.lsp.finalexam.question1;

/**
 * Defines a common interface for different payment-processing strategies.
 */
public interface PaymentStrategy {

    /**
     * Processes a payment using the selected payment method.
     *
     * @param amount the payment amount
     * @return the payment confirmation message
     */
    String processPayment(double amount);
}