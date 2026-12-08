# Question 3 — Evaluating Object-Oriented Design

## Part A — Object-Oriented Design Evaluation

### 1. Poor Encapsulation

The `ReservationProcessor` class exposes all of its instance variables publicly, including `requesterName`, `requesterEmail`, `facilityType`, and `hours`.  This allows external classes to directly access and modify the object's internal state.  These attributes should be private and accessed through appropriate methods.

### 2. Violation of the Single Responsibility Principle

The `ReservationProcessor` class has too many responsibilities.  Its `processReservation()` method calculates reservation costs, applies discounts, displays confirmation information, writes reservation records to a file, and handles confirmation notifications.  These responsibilities should be distributed among separate classes.

### 3. Low Cohesion

The class combines responsibilities that serve different purposes.  For example, calculating reservation costs and writing reservation records to a file are unrelated operations.  Separating these responsibilities would allow each class to focus on a specific purpose.

### 4. High Coupling

The reservation-processing logic is directly coupled to the storage and notification implementations.  The `processReservation()` method directly uses `FileWriter` to store reservations and `System.out.println()` to represent notifications.  Changing either implementation would require modifying the reservation-processing class.

### 5. Violation of the Open-Closed Principle

The class uses conditional statements to determine hourly rates based on facility type and discounts based on requester type.  Introducing a new facility or requester type would require modifying the existing `processReservation()` method rather than extending the design through additional classes.

### 6. Lack of Polymorphism

Different facility types and requester types are represented using strings rather than objects with specialized behaviors.  Polymorphism could be used to allow individual facility types to determine their hourly rates and individual requester types to determine their applicable discounts.

### 7. Insufficient Object-Oriented Decomposition

The design represents the requester, facility, and reservation as a collection of attributes within a single class.  These are distinct entities within the application and should be represented by separate classes with their own attributes and responsibilities.  This would provide a clearer representation of the problem domain and distribute responsibilities more appropriately.