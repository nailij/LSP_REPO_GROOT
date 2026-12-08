package org.howard.edu.lsp.finalexam.question1;

import java.util.Map;
import java.util.TreeMap;

/**
 * Processes payments using interchangeable payment strategies.
 * Allows the payment method to be changed at runtime.
 */
public class PaymentProcessor {

    private PaymentStrategy strategy;
    private final Map<String, PaymentStrategy> strategies;

    /**
     * Initializes the supported payment strategies without
     * selecting a default payment type.
     */
    public PaymentProcessor() {
        strategies = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

        strategies.put("CREDIT", new CreditCardPayment());
        strategies.put("PAYPAL", new PayPalPayment());
        strategies.put("BANK", new BankTransferPayment());
    }

    /**
     * Selects the payment strategy to use.
     *
     * @param paymentType the requested payment type
     * @throws IllegalArgumentException if the payment type is unsupported
     */
    public void setPaymentType(String paymentType) {
        if (paymentType == null || !strategies.containsKey(paymentType)) {
            throw new IllegalArgumentException("Unsupported payment type");
        }

        strategy = strategies.get(paymentType);
    }

    /**
     * Processes a payment using the currently selected strategy.
     *
     * @param amount the payment amount
     * @return the payment confirmation message
     * @throws IllegalStateException if no payment type has been selected
     */
    public String processPayment(double amount) {
        if (strategy == null) {
            throw new IllegalStateException("No payment type selected");
        }

        return strategy.processPayment(amount);
    }
}