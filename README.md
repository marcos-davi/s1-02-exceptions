# Tasca S1.02 - Exceptions (Java Back-End Specialization)

**Description**: A complete set of Java exercises exploring standard and custom exception handling, resilient console input validation, defensive programming, clean separation of responsibilities, and automated unit testing.

---

## 📌 Module Overview & Exercises

This repository contains the progressive implementation of the three difficulty levels for **Tasca S1.02 - Exceptions**:

### 🟢 Level 1: Custom Exceptions & Standard Error Control (`level1`)
* **Exercise 1 — Sales & Product Management**:
    * Designed `Product` and `Sale` domain classes using `ArrayList<Product>`.
    * Implemented `calculateTotal()` to throw a custom `EmptySaleException` when attempting to calculate a total on an empty sale.
    * Demonstrated triggering and catching standard `IndexOutOfBoundsException` when accessing out-of-range collection indices.
    * Refactored `EmptySaleException` from a *checked* exception (`Exception`) to an *unchecked* exception (`RuntimeException`), documenting the architectural differences between both models.

### 🟡 Level 2: Safe Keyboard Input Reader (`level2`)
* **Exercise 1 — `ConsoleReader` Utility**:
    * Built a reusable utility class (`ConsoleReader`) backed by a single `Scanner` instance and static helper methods (`readByte`, `readInt`, `readFloat`, `readDouble`, `readChar`, `readString`, `readYesNo`).
    * Handled `InputMismatchException` automatically inside validation loops to prevent application crashes on malformed numeric inputs.
    * Created custom exceptions for domain-specific input constraints (e.g., enforcing single-character inputs in `readChar` and strict `'s'`/`'n'` responses in `readYesNo`).

### 🔴 Level 3: Cinema Seat Reservation System (`level3.exercise1`)
* **Exercise 1 — Multi-Class Console Application**:
    * Developed an interactive seat reservation manager for cinema ticket sellers with configurable hall dimensions (`totalRows` × `seatsPerRow`) and a 6-option console menu.
    * Implemented four custom unchecked exceptions extending `RuntimeException`:
        * `InvalidSeatException`: Out-of-bounds seat coordinates or non-positive cinema dimensions.
        * `InvalidPersonNameException`: Null, blank, or numeric-containing customer names.
        * `SeatAlreadyTakenException`: Attempting to reserve an already occupied seat.
        * `SeatAlreadyEmptyException`: Attempting to cancel an unreserved seat or bulk-cancel reservations for a customer with none.

---

## ✨ Key Features & Best Practices Applied

* **Separation of Responsibilities (SRP)**: Clear boundaries between entry points (`Main`), console I/O (`ConsoleUI` / `ConsoleReader`), business rules (`ReservationService` / `Sale`), and immutable domain models (`Seat` / `Product`).
* **Fail-Fast Validation & Defensive Copies**: Inputs are validated before mutating internal state, and collections are exposed via defensive copies (`new ArrayList<>(...)`).
* **Resilient User Interaction**: Malformed inputs and business rule violations are caught cleanly without terminating execution.
* **Automated Testing**: Unit and parameterized tests covering both happy paths and edge cases (`null`, blank strings, numeric names, boundary coordinates, duplicate bookings).

---

## 🛠 Technologies

* **Language**: Java 17 (OpenJDK Temurin)
* **Build & Dependency Management**: Apache Maven 3.10+
* **Testing**: JUnit 5 (`junit-jupiter` 5.11.4) & AssertJ (`assertj-core` 3.27.7)
* **Version Control**: Git & GitHub (Conventional Commits)

---

## 📂 Project Structure

```text
s1-02-exceptions/
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── level1/
│   │       │   └── ...                 # Sale, Product, EmptySaleException, Main
│   │       ├── level2/
│   │       │   └── ...                 # ConsoleReader & custom input exceptions
│   │       └── level3/
│   │           └── exercise1/
│   │               ├── ConsoleUI.java
│   │               ├── InvalidPersonNameException.java
│   │               ├── InvalidSeatException.java
│   │               ├── Main.java
│   │               ├── ReservationService.java
│   │               ├── Seat.java
│   │               ├── SeatAlreadyEmptyException.java
│   │               └── SeatAlreadyTakenException.java
│   └── test/
│       └── java/
│           └── level3/
│               └── exercise1/
│                   └── ReservationServiceTest.java
├── .gitignore
├── pom.xml
└── README.md
```

---

## 🚀 Installation & Execution

### 1. Clone the Repository
```bash
git clone https://github.com/<your-username>/s1-02-exceptions.git
cd s1-02-exceptions
```

### 2. Compile and Run Tests
```bash
mvn clean test
```

### 3. Run an Exercise from the Command Line
```bash
# Compile all sources
mvn compile

# Run Level 3 - Exercise 1 (Cinema Seat Reservation)
java -cp target/classes level3.exercise1.Main
```
*(Replace `level3.exercise1.Main` with the corresponding `Main` class to run Level 1 or Level 2 exercises.)*

---

## 🧩 Technical Reflections: Checked vs. Unchecked Exceptions

* **Checked Exceptions (`extends Exception`)**: Enforced at compile time via `try-catch` or `throws` declarations. Best suited for recoverable external conditions (e.g., I/O or network failures) where the caller is expected to handle the contingency explicitly.
* **Unchecked Exceptions (`extends RuntimeException`)**: Not enforced by the compiler. Ideal for programming errors, invariant violations, and domain validation rules (such as `EmptySaleException` or `InvalidSeatException`), keeping intermediate method signatures clean while allowing a top-level boundary (like `ConsoleUI`) to catch and report errors uniformly.