# Cinema Seat Reservation System (Tasca S1.02 - Exceptions)

**Description**: A console-based Java application designed to manage seat reservations in a cinema hall. This project implements custom unchecked exceptions, clean architectural separation (Domain, Service, UI), defensive programming, and automated unit testing with JUnit 5 and AssertJ.

---

## 📌 Exercise Statement (Nivell 3 - Exercici 1)

Develop a seat reservation management system for cinema ticket sellers. Upon startup, the application prompts for the number of rows and seats per row in the hall, then displays an interactive menu:

1. Show all reserved seats.
2. Show reserved seats by person.
3. Reserve a seat.
4. Cancel a seat reservation.
5. Cancel all reservations by person.
0. Exit.

### Key Business Rules & Constraints
* **Resilience**: The system must never crash due to invalid user input (handling `InputMismatchException` and business rule violations gracefully).
* **Custom Unchecked Exceptions**: All domain errors extend `RuntimeException`:
  * `InvalidSeatException`: Thrown when cinema dimensions are non-positive or requested row/seat coordinates are out of bounds.
  * `InvalidPersonNameException`: Thrown when a person's name is null, empty/blank, or contains numeric digits.
  * `SeatAlreadyTakenException`: Thrown when attempting to reserve an already occupied seat.
  * `SeatAlreadyEmptyException`: Thrown when attempting to cancel an unreserved seat or cancel reservations for a person with none.

---

## ✨ Features

* **Dynamic Hall Configuration**: Initializes custom hall dimensions (`totalRows` × `seatsPerRow`) with boundary validation.
* **Seat Reservation & Cancellation**: Book individual seats, cancel single seats, or bulk-cancel all reservations under a specific person's name (case-insensitive matching with trimmed whitespace).
* **Query Capabilities**: View all active reservations or filter reservations by customer name.
* **Defensive Encapsulation**: Returns defensive copies of internal collections to prevent external state mutation.

---

## 🛠 Technologies

* **Language**: Java 17 (OpenJDK Temurin)
* **Build & Dependency Management**: Apache Maven 3.10+
* **Testing Frameworks**: JUnit 5 (`junit-jupiter` 5.11.4) & AssertJ (`assertj-core` 3.27.7)
* **Version Control**: Git & GitHub (Conventional Commits)

---

## 📂 Project Structure

```text
s1-02-exceptions/
├── src/
│   ├── main/
│   │   └── java/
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

### 2. Compile and Run Unit Tests
Execute the Maven test suite to verify business logic and exception handling:
```bash
mvn clean test
```

### 3. Run the Application
Compile and execute the `Main` entry point via Maven or directly from the compiled classes:
```bash
mvn compile exec:java -Dexec.mainClass="level3.exercise1.Main"
```
*(Alternatively, compile with `javac -d out src/main/java/level3/exercise1/*.java` and run with `java -cp out level3.exercise1.Main`)*

---

## 🧩 Technical Decisions & Architecture

* **Separation of Responsibilities (SRP)**:
  * `Main`: Minimal entry point responsible solely for bootstrapping the UI.
  * `ConsoleUI`: Handles console I/O, input type safety (`Scanner` + `InputMismatchException`), and top-level exception presentation without embedding business rules.
  * `ReservationService`: Centralizes domain validation (`validateSeatPosition`, `validatePersonName`) and collection state management.
  * `Seat`: Immutable entity overriding `equals()` and `hashCode()` strictly by `row` and `seat` coordinates to represent physical seat uniqueness.
* **Fail-Fast Validation**: Inputs are validated at the service boundary before mutating internal state, ensuring failed operations leave reservations untouched.