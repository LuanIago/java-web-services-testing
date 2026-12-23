# 🧪 Assignment 01 — Unit Testing with JUnit 5 (`ScientificCalculator`)

## 📖 About the Project

This project contains the first assignment developed for the **Web Services Development and Testing with Java** course (Instituto Infnet). The goal is to build a structured unit test suite for a `ScientificCalculator` class using **JUnit 5** and **Maven**, applying core testing principles such as test fixtures, the four-phase test pattern, exception testing, behavior-based grouping, and expressive naming conventions.

---

## 🛠️ Technologies Used

- **Java**
- **Maven**
- **JUnit 5** (`junit-jupiter`)

---

## 🧠 Concepts & Test Coverage

The test suite in [`ScientificCalculatorTest.java`](src/test/java/br/edu/infnet/ScientificCalculatorTest.java) covers both **happy paths** and **corner cases** using the following practices:

| Practice / Concept | Implementation |
| :--- | :--- |
| **Test Fixture (`@BeforeEach`)** | `prepararCalculadora()` instantiates a fresh `ScientificCalculator` before every test method to guarantee isolation. |
| **Four-Phase Test Pattern** | Explicitly demonstrated in `subtract_TwoNumbers_ReturnsCorrectDifference()` (*Setup*, *Execution*, *Assertion*, *Teardown*). |
| **Happy Path Testing** | Covers `add`, `subtract`, `squareRoot` (positive input), `sin` (degrees with delta `0.0001`), and `log` (with delta `0.0001`). |
| **Corner Cases & Exceptions** | Uses `Assertions.assertThrows()` to validate `IllegalArgumentException` on `squareRoot(-5.0)` and `divide(20, 0)`. |
| **Naming Convention** | Follows the `method_scenario_expectedResult` pattern for clarity (e.g., `divide_ByZero_ThrowsIllegalArgumentException`). |
| **Logical Grouping** | Tests are organized by behavior: setup, basic operations, advanced functions, and exception scenarios. |

---

## 📂 Structure

```text
assignment-01/
├── pom.xml
├── README.md
└── src/
    ├── main/java/br/edu/infnet/
    │   └── ScientificCalculator.java
    └── test/java/br/edu/infnet/
        └── ScientificCalculatorTest.java
```

---

## ⚙️ How to Run

From inside the `assignment-01/` directory:

```bash
mvn test
```

Or open the project in **IntelliJ IDEA**, reload Maven (`pom.xml`), and run `ScientificCalculatorTest`.

---

## 👨‍💻 Author

Developed by **Luan Marques** as part of the Web Services Development and Testing with Java coursework.
