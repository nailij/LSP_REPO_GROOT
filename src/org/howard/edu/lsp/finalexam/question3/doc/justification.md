# Question 3 — Design Justification

## Part C — Justification of Proposed Design

### Encapsulation

The `Reservation`, `Requester`, and `Facility` classes maintain their own private attributes and provide controlled access to their information.  This improves encapsulation by preventing external classes from directly modifying their internal state.

### Single Responsibility and Cohesion

The proposed design distributes responsibilities among specialized classes.  The `CostCalculator` calculates reservation costs, the `FileReservationRepository` manages storage, and the `ConfirmationService` handles confirmation details.  The `ReservationProcessor` coordinates these operations rather than performing them directly.  This improves cohesion and makes each class easier to maintain and test.

### Reduced Coupling

The `ReservationRepository` and `NotificationService` interfaces separate reservation processing from specific storage and notification implementations.  For example, file storage could be replaced with database storage without modifying the reservation-processing logic.

### Open-Closed Principle and Polymorphism

The `Facility` abstract class and `DiscountPolicy` interface allow specialized behaviors to be implemented through polymorphism.  New facility types and discount policies can be introduced without modifying the `CostCalculator` or existing facility and discount classes.

This eliminates the need for conditional statements within the cost calculation process and makes the application easier to extend.

### Object-Oriented Decomposition

The proposed design separates the requester, facility, and reservation into distinct objects that collaborate with one another.  This provides a more accurate representation of the application's problem domain and establishes clearer relationships between classes.

Overall, the proposed design preserves the original functionality while improving encapsulation, cohesion, maintainability, extensibility, and testability.  Although the redesign introduces additional classes, each class has a clearly defined purpose.