package org.howard.edu.lsp.finalexam.question1;

/**
 * Implements the payment strategy for PayPal payments.
 */
public class PayPalPayment implements PaymentStrategy {

    /**
     * Processes a PayPal payment.
     *
     * @param amount the payment amount
     * @return the PayPal payment confirmation message
     */
    @Override
    public String processPayment(double amount) {
        return "PayPal payment: $" + amount;
    }
}