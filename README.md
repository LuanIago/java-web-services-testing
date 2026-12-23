# ☕ Java Web Services Development & Testing

*Read this in other languages: [English](README.md) | [Português](README.pt-br.md)*

## 📖 About the Repository

This repository gathers all practical assignments developed for the **Web Services Development and Testing with Java** course (Software Engineering — **Instituto Infnet**).

The projects progress from foundational **unit testing with JUnit 5** to **TDD and test doubles with Mockito**, native **HTTP/REST integration with `HttpURLConnection`**, and finally a layered **RESTful Payroll API built with Javalin**, accompanied by integration tests and standalone HTTP clients.

---

## 🛠️ Technologies & Tools

- **Java**
- **Maven**
- **JUnit 5** (`junit-jupiter`)
- **Mockito** (`mockito-core`)
- **Javalin** (lightweight REST API framework)
- **`HttpURLConnection`** & **`json-simple`**
- **IntelliJ IDEA**

---

## 📂 Assignments Overview

| Folder | Project | Main Concepts | Key Technologies |
| :--- | :--- | :--- | :--- |
| [`assignment-01/`](assignment-01/) | **ScientificCalculator** | Unit testing, `@BeforeEach` fixture, four-phase test pattern, happy paths, corner cases (`assertThrows`), expressive naming | Java, Maven, JUnit 5 |
| [`assignment-02/`](assignment-02/) | **CalculadoraReembolso** | TDD principles, Test Doubles (**Dummy, Fake, Stub, Spy, Mock**), custom exceptions, reimbursement cap, test helpers | Java, Maven, JUnit 5, Mockito |
| [`assignment-03/`](assignment-03/) | **HTTP & REST Exercises (01–12)** | Native REST consumption (`GET`, `POST`, `PUT`, `DELETE`, `OPTIONS`), URL encoding, error streams (`404`, `403`/`405`), CRUD flow | Java, Maven, `HttpURLConnection` |
| [`assignment-04/`](assignment-04/) | **Payroll REST API & HTTP Clients** | Layered architecture (`app`, `domain`, `services`, `infra`), Javalin REST endpoints, input validation, integration tests, HTTP clients | Java, Maven, Javalin, JUnit 5, `HttpURLConnection` |

---

## 🗂️ Repository Structure

```text
java-web-services-testing/
├── assignment-01/                        # JUnit 5 unit testing (ScientificCalculator)
├── assignment-02/                        # TDD & Test Doubles (CalculadoraReembolso)
├── assignment-03/                        # 12 HTTP/REST exercises (HttpURLConnection)
├── assignment-04/                        # Javalin Payroll API + HTTP Clients
│   ├── FolhaPagamento/                   # REST API & integration tests
│   └── FolhaPagamentoClientesHttp/       # Standalone HttpURLConnection clients
├── .gitignore
├── LICENSE
├── README.md
└── README.pt-br.md
```

---

## ⚙️ How to Run

Each assignment is an independent **Maven** project with its own `pom.xml` and detailed `README.md`.

1. **Via IntelliJ IDEA (recommended):**
   - Open the desired assignment folder (or add its `pom.xml` via right-click → *Add as Maven Project*).
   - Wait for Maven to download the dependencies.
   - Run the test classes (`assignment-01`, `assignment-02`, `assignment-04`) or `main()` methods (`assignment-03`, `assignment-04`).

2. **Via Terminal (requires Maven installed in your `PATH`):**
   ```bash
   cd assignment-01
   mvn test
   ```

---

## 👨‍💻 Author

Developed by **Luan Marques** ([@LuanIago](https://github.com/LuanIago)) — Software Engineering student at Instituto Infnet.

---

## 📄 License

This repository is licensed under the [MIT License](LICENSE).
