# Question 1 — Object-Oriented Design and Refactoring

## Part C — Design Explanation and Justification

### A. Pattern Identification

The design pattern used is the Strategy Pattern.  The `PaymentStrategy` interface defines a common method for processing payments.  The `CreditCardPayment`, `PayPalPayment`, and `BankTransferPayment` classes implement this interface and encapsulate their respective payment behaviors.

The `PaymentProcessor` acts as the context and delegates payment processing to the selected strategy.  The strategy can be changed at runtime using the `setPaymentType()` method without creating a new `PaymentProcessor` instance.

### B. Design Justification

I selected the Strategy Pattern because the application needs to support interchangeable payment methods and accommodate additional methods in the future.

The original implementation combined all payment behaviors into a single method using conditional statements.  The refactored implementation separates these behaviors into individual classes, making the code easier to maintain, test, and extend.

The `PaymentProcessor` uses a case-insensitive `TreeMap` to store and select payment strategies.  Its `processPayment()` method delegates processing to the selected strategy rather than determining which payment behavior to execute through conditional statements.

This design reduces coupling and supports the Open-Closed Principle because new payment behaviors can be introduced without modifying existing strategy classes or the `processPayment()` method.

## Part D — Requirements Evolution

To support Apple Pay and Google Pay, I would make the following changes:

- Create an `ApplePayPayment` class that implements `PaymentStrategy`.
- Create a `GooglePayPayment` class that implements `PaymentStrategy`.
- Implement `processPayment()` in each new class to return its respective payment confirmation message.
- Update the `PaymentProcessor` constructor to register both new strategies in the existing `TreeMap`.

The `PaymentStrategy` interface, existing payment strategy classes, `setPaymentType()` method, and `processPayment()` method would remain unchanged.  Additional JUnit tests could be created to verify the new payment methods and runtime switching.