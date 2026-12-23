# 🧪 Assignment 02 — TDD & Test Doubles (`CalculadoraReembolso`)

## 📖 About the Project

This project contains the second assignment developed for the **Web Services Development and Testing with Java** course (Instituto Infnet). It simulates a healthcare reimbursement calculation module designed with testability in mind, inspired by **Test-Driven Development (TDD)** and applying all major **test double** patterns with **JUnit 5** and **Mockito**.

---

## 🛠️ Technologies Used

- **Java**
- **Maven**
- **JUnit 5** (`junit-jupiter`)
- **Mockito** (`mockito-core`)

---

## 🧩 Test Doubles & Implemented Concepts

The test suite in [`CalculadoraReembolsoTest.java`](src/test/java/br/com/infnet/CalculadoraReembolsoTest.java) covers business rules, edge cases, exception handling, and full integration using the following test doubles:

| Test Double / Concept | Class / Implementation | Purpose |
| :--- | :--- | :--- |
| **Dummy** | `Paciente` | Passed only to fulfill the `Consulta` constructor signature without affecting calculation logic. |
| **Fake** | `HistoricoConsultasFake` | In-memory `List<Consulta>` implementation simulating a database for saving and querying consultations. |
| **Stub** | `PlanoSaudeStub` | Returns a fixed coverage percentage (e.g., `50%`, `70%`, `80%`, `100%`) to isolate calculations. |
| **Spy** | `AuditoriaSpy` | Records whether `registrarConsulta()` was invoked and stores the received `Consulta` for later assertion. |
| **Mock** | `AutorizadorReembolso` (via **Mockito**) | Simulates authorized/unauthorized rules and verifies interaction count (`Mockito.verify`). |
| **Custom Exception** | `ConsultaNaoAutorizadaException` | Thrown when `AutorizadorReembolso.isAutorizado()` returns `false`. |
| **Reimbursement Cap** | `TETO_REEMBOLSO = 150.0` | Enforces a maximum reimbursement of R$ 150.00 per consultation via `Math.min()`. |
| **Test Helpers** | `criarConsultaPadrao()` / `assertValoresComMargemDeErro()` | Reduces duplication and compares floating-point monetary values with a `0.01` delta. |

---

## 📂 Structure

```text
assignment-02/
├── pom.xml
├── README.md
└── src/
    ├── main/java/br/com/infnet/
    │   ├── Auditoria.java
    │   ├── AuditoriaSpy.java
    │   ├── AutorizadorReembolso.java
    │   ├── CalculadoraReembolso.java
    │   ├── Consulta.java
    │   ├── ConsultaNaoAutorizadaException.java
    │   ├── HistoricoConsultas.java
    │   ├── HistoricoConsultasFake.java
    │   ├── Paciente.java
    │   ├── PlanoSaude.java
    │   └── PlanoSaudeStub.java
    └── test/java/br/com/infnet/
        └── CalculadoraReembolsoTest.java
```

---

## ⚙️ How to Run

Open the project in **IntelliJ IDEA**, reload Maven (`pom.xml`), and run `CalculadoraReembolsoTest` — or run from inside `assignment-02/` (with Maven installed in your terminal):

```bash
mvn test
```

---

## 👨‍💻 Author

Developed by **Luan Marques** as part of the Web Services Development and Testing with Java coursework.
