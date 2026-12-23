# ☕ Desenvolvimento de Serviços Web e Testes com Java

*Leia em outros idiomas: [English](README.md) | [Português](README.pt-br.md)*

## 📖 Sobre o Repositório

Este repositório reúne todos os trabalhos práticos desenvolvidos na disciplina **Desenvolvimento de Serviços Web e Testes com Java** (Engenharia de Software — **Instituto Infnet**).

Os projetos evoluem desde **testes unitários com JUnit 5** até **TDD e dublês de teste com Mockito**, integração **HTTP/REST nativa com `HttpURLConnection`** e, por fim, uma **API RESTful de Folha de Pagamento em camadas com Javalin**, acompanhada de testes de integração e clientes HTTP independentes.

---

## 🛠️ Tecnologias e Ferramentas

- **Java**
- **Maven**
- **JUnit 5** (`junit-jupiter`)
- **Mockito** (`mockito-core`)
- **Javalin** (framework leve para APIs REST)
- **`HttpURLConnection`** e **`json-simple`**
- **IntelliJ IDEA**

---

## 📂 Visão Geral dos Trabalhos

| Pasta | Projeto | Principais Conceitos | Tecnologias |
| :--- | :--- | :--- | :--- |
| [`assignment-01/`](assignment-01/) | **ScientificCalculator** | Testes unitários, fixture `@BeforeEach`, padrão de 4 fases, *happy paths*, *corner cases* (`assertThrows`), nomenclatura expressiva | Java, Maven, JUnit 5 |
| [`assignment-02/`](assignment-02/) | **CalculadoraReembolso** | Princípios de TDD, Dublês de Teste (**Dummy, Fake, Stub, Spy, Mock**), exceções customizadas, teto de reembolso, métodos *helper* | Java, Maven, JUnit 5, Mockito |
| [`assignment-03/`](assignment-03/) | **Exercícios HTTP & REST (01–12)** | Consumo REST nativo (`GET`, `POST`, `PUT`, `DELETE`, `OPTIONS`), *URL encoding*, tratamento de erros (`404`, `403`/`405`), fluxo CRUD | Java, Maven, `HttpURLConnection` |
| [`assignment-04/`](assignment-04/) | **API de Folha de Pagamento & Clientes HTTP** | Arquitetura em camadas (`app`, `domain`, `services`, `infra`), endpoints REST com Javalin, validação de entrada, testes de integração, clientes HTTP | Java, Maven, Javalin, JUnit 5, `HttpURLConnection` |

---

## 🗂️ Estrutura do Repositório

```text
java-web-services-testing/
├── assignment-01/                        # Testes unitários com JUnit 5 (ScientificCalculator)
├── assignment-02/                        # TDD e Dublês de Teste (CalculadoraReembolso)
├── assignment-03/                        # 12 exercícios HTTP/REST (HttpURLConnection)
├── assignment-04/                        # API de Folha de Pagamento (Javalin) + Clientes HTTP
│   ├── FolhaPagamento/                   # API REST e testes de integração
│   └── FolhaPagamentoClientesHttp/       # Clientes HttpURLConnection independentes
├── .gitignore
├── LICENSE
├── README.md
└── README.pt-br.md
```

---

## ⚙️ Como Executar

Cada trabalho é um projeto **Maven** independente, com seu próprio `pom.xml` e `README.md` detalhado.

1. **Pelo IntelliJ IDEA (recomendado):**
   - Abra a pasta do trabalho desejado (ou clique com o botão direito no `pom.xml` → *Add as Maven Project*).
   - Aguarde o Maven baixar as dependências.
   - Execute as classes de teste (`assignment-01`, `assignment-02`, `assignment-04`) ou os métodos `main()` (`assignment-03`, `assignment-04`).

2. **Pelo Terminal (requer Maven instalado no `PATH`):**
   ```bash
   cd assignment-01
   mvn test
   ```

---

## 👨‍💻 Autor

Desenvolvido por **Luan Marques** ([@LuanIago](https://github.com/LuanIago)) — Estudante de Engenharia de Software no Instituto Infnet.

---

## 📄 Licença

Este repositório está licenciado sob a [Licença MIT](LICENSE).
