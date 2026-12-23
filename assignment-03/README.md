# 🌐 Assignment 03 — HTTP & REST Integration with `HttpURLConnection`

## 📖 About the Project

This project contains the third assignment developed for the **Web Services Development and Testing with Java** course (Instituto Infnet). It consists of 12 standalone Java classes practicing HTTP/REST operations (`GET`, `POST`, `PUT`, `DELETE`, and `OPTIONS`) using only the native **`HttpURLConnection`** API, `BufferedReader`, and `DataOutputStream`, without external HTTP or JSON libraries.

Two simulation APIs are used:
- **Entities API (Stateless):** `https://apichallenges.com/sim/entities`
- **Simple API (Temporary persistence):** `https://apichallenges.com/simpleapi/items`

---

## 🛠️ Technologies Used

- **Java** (`java.net.HttpURLConnection`, `java.io.BufferedReader`, `java.io.DataOutputStream`, `java.net.URLEncoder`)
- **Maven**

---

## 📋 Exercises Overview

| Exercise | Method(s) | Endpoint / Focus | Description |
| :--- | :--- | :--- | :--- |
| [`Exercicio01.java`](src/main/java/br/edu/infnet/Exercicio01.java) | `GET` | `/sim/entities` | Lists all entities, printing the HTTP status code and formatted JSON entries. |
| [`Exercicio02.java`](src/main/java/br/edu/infnet/Exercicio02.java) | `GET` | `/sim/entities/{1..8}` | Iterates through entity IDs 1 to 8, printing each status code and response body. |
| [`Exercicio03.java`](src/main/java/br/edu/infnet/Exercicio03.java) | `GET` | `/sim/entities/13` | Requests a non-existent ID to handle `404 Not Found` via `getErrorStream()`. |
| [`Exercicio04.java`](src/main/java/br/edu/infnet/Exercicio04.java) | `GET` | `/sim/entities?categoria=teste&limite=5` | Encodes query parameters with `URLEncoder` and prints the final URL and status. |
| [`Exercicio05.java`](src/main/java/br/edu/infnet/Exercicio05.java) | `POST` | `/sim/entities` | Sends `{"name": "aluno"}` and extracts the generated `id` from the JSON response. |
| [`Exercicio06.java`](src/main/java/br/edu/infnet/Exercicio06.java) | `GET` | `/sim/entities/11` | Retrieves the newly created entity by its ID to inspect the returned payload. |
| [`Exercicio07.java`](src/main/java/br/edu/infnet/Exercicio07.java) | `POST` + `GET` | `/sim/entities/10` | Updates entity 10 with `{"name": "atualizado"}` via `POST`, then verifies with `GET`. |
| [`Exercicio08.java`](src/main/java/br/edu/infnet/Exercicio08.java) | `PUT` + `GET` | `/sim/entities/10` | Updates entity 10 via `PUT` and compares API behavior against `POST`. |
| [`Exercicio09.java`](src/main/java/br/edu/infnet/Exercicio09.java) | `DELETE` + `GET` | `/sim/entities/9` | Deletes entity 9 and performs a follow-up `GET` to confirm `404 Not Found`. |
| [`Exercicio10.java`](src/main/java/br/edu/infnet/Exercicio10.java) | `DELETE` | `/sim/entities/2` | Attempts to delete a protected entity and handles `403 Forbidden` / `405 Method Not Allowed`. |
| [`Exercicio11.java`](src/main/java/br/edu/infnet/Exercicio11.java) | `OPTIONS` | `/sim/entities` | Reads the `Allow` response header to list permitted HTTP methods. |
| [`Exercicio12.java`](src/main/java/br/edu/infnet/Exercicio12.java) | `GET`, `POST`, `PUT`, `DELETE` | `/simpleapi/items` | Full CRUD flow: lists items, generates a random ISBN, creates a book, updates it, deletes it, and re-lists. |

---

## 📂 Structure

```text
assignment-03/
├── pom.xml
├── README.md
└── src/main/java/br/edu/infnet/
    ├── Exercicio01.java
    ├── Exercicio02.java
    ├── ...
    └── Exercicio12.java
```

---

## ⚙️ How to Run

Open the project in **IntelliJ IDEA**, reload Maven (`pom.xml`), and run the `main()` method of any `ExercicioXX` class directly. *(Note: active internet access is required to reach the external simulation APIs.)*

---

## 👨‍💻 Author

Developed by **Luan Marques** as part of the Web Services Development and Testing with Java coursework.
