# 🚀 Assignment 04 — Payroll REST API (Javalin) & HTTP Clients

## 📖 About the Project

This project contains the final assessment (AT) developed for the **Web Services Development and Testing with Java** course (Instituto Infnet). It models a **Payroll System (*Folha de Pagamento*)** divided into **two separate Maven projects**:

1. **`projeto-folha-pagamento/`** — A RESTful API built with **Javalin**, structured in layers (`app`, `domain`, `services`, `infra`), with input validation and automated **JUnit 5** integration tests.
2. **`projeto-folha-pagamento-clientes-http/`** — Standalone Java clients consuming the API endpoints via native **`HttpURLConnection`**.

---

## 🛠️ Technologies Used

- **Java**
- **Maven**
- **Javalin** (REST API server on port `7000`)
- **JUnit 5** (`junit-jupiter`)
- **`HttpURLConnection`** & **`json-simple`** (HTTP clients)

---

## 🔌 REST API Endpoints (`FolhaPagamento`)

### Base Endpoints (`BaseController`)
| Method | Endpoint | Description | Status Codes |
| :--- | :--- | :--- | :--- |
| `GET` | `/hello` | Returns `"Hello, Javalin!"` | `200` |
| `GET` | `/status` | Returns JSON with `status: "ok"` and ISO-8601 `timestamp` | `200` |
| `POST` | `/echo` | Receives `{"mensagem": "..."}` and echoes it back | `200`, `400` |
| `GET` | `/saudacao/{nome}` | Returns `{"mensagem": "Olá, <nome>!"}` | `200` |

### Payroll Endpoints (`MensalistaController`)
| Method | Endpoint | Description | Status Codes |
| :--- | :--- | :--- | :--- |
| `GET` | `/mensalistas` | Lists all registered salaried employees (`Mensalista`) | `200` |
| `GET` | `/mensalistas/{matricula}` | Retrieves a `Mensalista` by registration ID (`matricula`) | `200`, `400`, `404` |
| `POST` | `/mensalistas` | Validates and registers a new `Mensalista` | `201`, `400` |

*Validations enforced in `MensalistaService`: non-null payload, `matricula > 0` and unique, non-blank `nome` and `cargo`, and `salario > 0`.*

---

## 🧪 Automated Tests

[`ApiEndpointTest.java`](projeto-folha-pagamento/src/test/java/br/edu/infnet/app/ApiEndpointTest.java) starts an isolated Javalin instance on a dynamic port (`start(0)`) before each test and validates:
- `GET /hello` returns `200` with `"Hello, Javalin!"`.
- `POST /mensalistas` creates a new `Mensalista` and returns `201`.
- `GET /mensalistas/{matricula}` retrieves a newly registered employee (`200`).
- `GET /mensalistas` returns a non-empty JSON array after creation (`200`).

---

## 🌐 HTTP Clients (`FolhaPagamentoClientesHttp`)

| Class | Method | Endpoint | Purpose |
| :--- | :--- | :--- | :--- |
| [`Cliente1CriarMensalistaPost.java`](projeto-folha-pagamento-clientes-http/src/main/java/br/edu/infnet/client/Cliente1CriarMensalistaPost.java) | `POST` | `/mensalistas` | Sends a JSON payload to create a new `Mensalista`. |
| [`Cliente2ListarMensalistasGet.java`](projeto-folha-pagamento-clientes-http/src/main/java/br/edu/infnet/client/Cliente2ListarMensalistasGet.java) | `GET` | `/mensalistas` | Fetches and prints all registered employees. |
| [`Cliente3BuscarMensalistaPorMatriculaGet.java`](projeto-folha-pagamento-clientes-http/src/main/java/br/edu/infnet/client/Cliente3BuscarMensalistaPorMatriculaGet.java) | `GET` | `/mensalistas/{matricula}` | Queries a specific employee by `matricula` (`1001`). |
| [`Cliente4StatusGet.java`](projeto-folha-pagamento-clientes-http/src/main/java/br/edu/infnet/client/Cliente4StatusGet.java) | `GET` | `/status` | Checks server health and prints status + timestamp. |
| [`HttpUtil.java`](projeto-folha-pagamento-clientes-http/src/main/java/br/edu/infnet/util/HttpUtil.java) | — | Utility | Centralizes `HttpURLConnection` setup and response stream reading. |

---

## 📂 Structure

```text
assignment-04/
├── README.md
├── FolhaPagamento/
│   ├── pom.xml
│   └── src/
│       ├── main/java/br/edu/infnet/
│       │   ├── app/        # Main, BaseController, MensalistaController, Mensagem
│       │   ├── domain/     # Funcionario, Mensalista
│       │   ├── infra/      # MensalistaRepository (in-memory)
│       │   └── services/   # MensalistaService (business rules & validations)
│       └── test/java/br/edu/infnet/app/
│           └── ApiEndpointTest.java
└── FolhaPagamentoClientesHttp/
    ├── pom.xml
    └── src/main/java/br/edu/infnet/
        ├── client/         # Cliente1..Cliente4
        └── util/           # HttpUtil
```

---

## ⚙️ How to Run

1. **Start the API:** Open `FolhaPagamento` in IntelliJ IDEA, reload Maven (`pom.xml`), and run `Main.java` (listens on `http://localhost:7000`).
2. **Run the tests:** Execute `ApiEndpointTest` in IntelliJ IDEA (or run `mvn test` inside `FolhaPagamento/`).
3. **Run the HTTP clients:** With the API running, execute the `main()` method of any `Cliente1`–`Cliente4` class inside `FolhaPagamentoClientesHttp`.

---

## 👨‍💻 Author

Developed by **Luan Marques** as part of the Web Services Development and Testing with Java coursework.
