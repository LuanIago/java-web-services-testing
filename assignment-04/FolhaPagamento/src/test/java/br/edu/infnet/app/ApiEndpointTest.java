package br.edu.infnet.app;

import io.javalin.Javalin;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

class ApiEndpointTest {
    private Javalin app;
    private String baseUrl;

    @BeforeEach
    void setUp() {
        // Inicialização do servidor Javalin para executar cada teste de forma isolada
        app = Main.criarAplicacao().start(0);
        baseUrl = "http://localhost:" + app.port();
    }

    @AfterEach
    void tearDown() {
        if (app != null) {
            app.stop();
        }
    }

    @Test
    void deveRetornarHelloJavalinComStatus200() throws Exception {
        HttpURLConnection conn = abrirConexao(baseUrl + "/hello", "GET");

        int status = conn.getResponseCode();
        String body = lerResposta(conn);

        assertEquals(200, status);
        assertEquals("Hello, Javalin!", body);
    }

    @Test
    void deveCriarNovoMensalistaComStatus201() throws Exception {
        String jsonMensalista = """
                {
                    "matricula": 1001,
                    "nome": "Luan Marques",
                    "cargo": "Desenvolvedor Java",
                    "tipo": "mensalista",
                    "salario": 8231.29
                }
                """;

        HttpURLConnection conn = enviarPost(baseUrl + "/mensalistas", jsonMensalista);
        int status = conn.getResponseCode();
        String body = lerResposta(conn);

        assertEquals(201, status);
        assertTrue(body.contains("\"matricula\":1001"));
        assertTrue(body.contains("Luan Marques"));
    }

    @Test
    void deveBuscarMensalistaPorMatriculaAposCadastro() throws Exception {
        // Utilização do Arrange para cadastrar o mensalista antes da busca
        String jsonMensalista = """
                {
                    "matricula": 2002,
                    "nome": "Armênio Cardoso",
                    "cargo": "Analista de Sistemas",
                    "tipo": "mensalista",
                    "salario": 7200.0
                }
                """;
        HttpURLConnection postConn = enviarPost(baseUrl + "/mensalistas", jsonMensalista);
        assertEquals(201, postConn.getResponseCode());

        // Utilização do Act para realizar a busca pela matrícula via GET
        HttpURLConnection getConn = abrirConexao(baseUrl + "/mensalistas/2002", "GET");
        int status = getConn.getResponseCode();
        String body = lerResposta(getConn);

        // Utilização do Assert
        assertEquals(200, status);
        assertTrue(body.contains("\"matricula\":2002"));
        assertTrue(body.contains("Armênio Cardoso"));
    }

    @Test
    void deveListarTodosMensalistasRetornandoArrayNaoVazio() throws Exception {
        // Utilização do Arrange para garantir ao menos um item cadastrado
        String jsonMensalista = """
                {
                    "matricula": 3003,
                    "nome": "Elberth Moraes",
                    "cargo": "Arquiteta de Software",
                    "tipo": "mensalista",
                    "salario": 9500.0
                }
                """;
        HttpURLConnection postConn = enviarPost(baseUrl + "/mensalistas", jsonMensalista);
        assertEquals(201, postConn.getResponseCode());

        // Utilização do Act para consultar a listagem geral
        HttpURLConnection getConn = abrirConexao(baseUrl + "/mensalistas", "GET");
        int status = getConn.getResponseCode();
        String body = lerResposta(getConn);

        // Utilização do Assert
        assertEquals(200, status);
        assertTrue(body.startsWith("["));
        assertTrue(body.endsWith("]"));
        assertNotEquals("[]", body);
        assertTrue(body.contains("Elberth Moraes"));
    }

    // Utilização de métodos auxiliares para os testes:
    private HttpURLConnection abrirConexao(String path, String metodo) throws Exception {
        URL url = new URL(path);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod(metodo);
        conn.setRequestProperty("Accept", "application/json");
        return conn;
    }

    private HttpURLConnection enviarPost(String path, String jsonBody) throws Exception {
        URL url = new URL(path);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
        conn.setDoOutput(true);
        try (OutputStream os = conn.getOutputStream()) {
            os.write(jsonBody.getBytes(StandardCharsets.UTF_8));
        }
        return conn;
    }

    private String lerResposta(HttpURLConnection conn) throws Exception {
        try (BufferedReader in = new BufferedReader(
                new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = in.readLine()) != null) {
                sb.append(line);
            }
            return sb.toString();
        }
    }
}
