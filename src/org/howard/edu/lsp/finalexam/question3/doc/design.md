# Question 3 — Proposed Object-Oriented Design

## Part B — CRC Cards

### CRC Card 1

**Class:** ReservationProcessor

**Responsibilities:**
- Coordinate the reservation process.
- Request the total reservation cost.
- Coordinate reservation confirmation, storage, and notification.

**Collaborators:**
- Reservation
- CostCalculator
- ReservationRepository
- ConfirmationService

### CRC Card 2

**Class:** Reservation

**Responsibilities:**
- Maintain reservation information using private attributes.
- Maintain the associated requester, facility, and reservation duration.
- Provide controlled access to reservation information.

**Collaborators:**
- Requester
- Facility

### CRC Card 3

**Class:** Facility (Abstract Class)

**Responsibilities:**
- Maintain facility information using private attributes.
- Define a common method for obtaining the hourly rate.

**Collaborators:**
- None

### CRC Card 4

**Class:** Classroom (extends Facility)

**Responsibilities:**
- Provide an hourly reservation rate of $50.00.

**Collaborators:**
- None

### CRC Card 5

**Class:** ConferenceRoom (extends Facility)

**Responsibilities:**
- Provide an hourly reservation rate of $100.00.

**Collaborators:**
- None

### CRC Card 6

**Class:** Auditorium (extends Facility)

**Responsibilities:**
- Provide an hourly reservation rate of $250.00.

**Collaborators:**
- None

### CRC Card 7

**Class:** Requester

**Responsibilities:**
- Maintain the requester's name and email using private attributes.
- Maintain the applicable discount policy.
- Provide controlled access to requester information and discount behavior.

**Collaborators:**
- DiscountPolicy

### CRC Card 8

**Class:** DiscountPolicy (Interface)

**Responsibilities:**
- Define a common method for applying a requester discount.

**Collaborators:**
- None

### CRC Card 9

**Class:** StudentDiscount (implements DiscountPolicy)

**Responsibilities:**
- Apply a 50% discount to the reservation cost.

**Collaborators:**
- None

### CRC Card 10

**Class:** FacultyDiscount (implements DiscountPolicy)

**Responsibilities:**
- Apply a 25% discount to the reservation cost.

**Collaborators:**
- None

### CRC Card 11

**Class:** NoDiscount (implements DiscountPolicy)

**Responsibilities:**
- Return the original reservation cost without applying a discount.

**Collaborators:**
- None

### CRC Card 12

**Class:** CostCalculator

**Responsibilities:**
- Calculate the initial reservation cost using the facility's hourly rate and reservation duration.
- Apply the requester's discount.
- Return the final reservation cost.

**Collaborators:**
- Reservation
- Facility
- Requester

### CRC Card 13

**Class:** ReservationRepository (Interface)

**Responsibilities:**
- Define a common method for storing reservation records.

**Collaborators:**
- Reservation

### CRC Card 14

**Class:** FileReservationRepository (implements ReservationRepository)

**Responsibilities:**
- Append reservation records to reservations.txt.
- Store the requester's name, facility name, reservation duration, and total cost.
- Handle file-writing operations and associated exceptions.

**Collaborators:**
- Reservation
- Requester
- Facility

### CRC Card 15

**Class:** ConfirmationService

**Responsibilities:**
- Display reservation confirmation details and the total cost.
- Notify the requester after the reservation record has been processed.
- Display the reservation processing date and time.

**Collaborators:**
- Reservation
- Requester
- Facility
- NotificationService

### CRC Card 16

**Class:** NotificationService (Interface)

**Responsibilities:**
- Define a common method for