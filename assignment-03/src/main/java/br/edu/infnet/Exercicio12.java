package br.edu.infnet;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class Exercicio12 {
    private static final String BASE_URL = "https://apichallenges.com/simpleapi";

    public static void main(String[] args) {
        // 12a) GET todos os itens
        System.out.println("=== 12a) GET todos os itens ===");
        executarRequisicao(BASE_URL + "/items", "GET", null);

        // 12b) Gerar ISBN aleatório
        System.out.println("\n=== 12b) Gerar ISBN aleatório ===");
        String isbnGerado = executarRequisicao(BASE_URL + "/randomisbn", "GET", null);

        if (isbnGerado == null || isbnGerado.isEmpty()) {
            System.err.println("Falha ao obter ISBN. Encerrando fluxo.");
            return;
        }
        isbnGerado = isbnGerado.trim(); // Remove espaços ou quebras de linha extras
        System.out.println(">> ISBN armazenado para os próximos passos: " + isbnGerado);

        // 12c) Criar item com POST
        System.out.println("\n=== 12c) Criar item com POST ===");
        String jsonCriar = String.format(
                "{\"type\": \"book\", \"isbn13\": \"%s\", \"price\": 5.99, \"numberinstock\": 5}",
                isbnGerado
        );
        String respostaCriacao = executarRequisicao(BASE_URL + "/items", "POST", jsonCriar);

        String idCriado = extrairCampoNumerico(respostaCriacao, "\"id\":");

        // 12d) Atualizar item com PUT
        System.out.println("\n=== 12d) Atualizar item com PUT ===");
        String jsonAtualizar;
        if (idCriado != null) {
            jsonAtualizar = String.format(
                    "{\"id\": %s, \"type\": \"book\", \"isbn13\": \"%s\", \"price\": 19.99, \"numberinstock\": 12}",
                    idCriado, isbnGerado
            );
        } else {
            jsonAtualizar = String.format(
                    "{\"type\": \"book\", \"isbn13\": \"%s\", \"price\": 19.99, \"numberinstock\": 12}",
                    isbnGerado
            );
        }
        executarRequisicao(BASE_URL + "/items", "PUT", jsonAtualizar);

        // 12e) Remover item com DELETE
        System.out.println("\n=== 12e) Remover item com DELETE ===");
        executarRequisicao(BASE_URL + "/items/" + isbnGerado, "DELETE", null);

        // Verificação extra, onde listo os itens novamente, a fim de, confirmar que foi removido
        System.out.println("\n=== Verificação Final: GET todos os itens após DELETE ===");
        executarRequisicao(BASE_URL + "/items", "GET", null);
    }

    private static String executarRequisicao(String endpoint, String metodo, String jsonBody) {
        HttpURLConnection connection = null;
        try {
            URL url = URI.create(endpoint).toURL();
            connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod(metodo);
            connection.setRequestProperty("Accept", "application/json");
            connection.setConnectTimeout(10_000);

            if (jsonBody != null && !jsonBody.isEmpty()) {
                connection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                connection.setDoOutput(true);
                try (DataOutputStream out = new DataOutputStream(connection.getOutputStream())) {
                    out.write(jsonBody.getBytes(StandardCharsets.UTF_8));
                    out.flush();
                }
            }

            int statusCode = connection.getResponseCode();
            System.out.println("Método: " + metodo + " | URL: " + endpoint);
            System.out.println("Status HTTP: " + statusCode);

            InputStream stream = (statusCode >= 400)
                    ? connection.getErrorStream()
                    : connection.getInputStream();

            StringBuilder resposta = new StringBuilder();
            if (stream != null) {
                try (BufferedReader in = new BufferedReader(
                        new InputStreamReader(stream, StandardCharsets.UTF_8))) {
                    String line;
                    while ((line = in.readLine()) != null) {
                        resposta.append(line).append("\n");
                    }
                }
            }

            String corpoFinal = resposta.toString().trim();
            System.out.println("Resposta: " + (corpoFinal.isEmpty() ? "[Corpo vazio]" : corpoFinal));
            return corpoFinal;

        } catch (Exception e) {
            System.err.println("Erro na requisição (" + metodo + "): " + e.getMessage());
            return null;
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }

    // Extrai um valor numérico do JSON sem precisar de bibliotecas externas
    private static String extrairCampoNumerico(String json, String chave) {
        if (json == null || !json.contains(chave)) return null;
        int inicio = json.indexOf(chave) + chave.length();
        int fim = json.indexOf(",", inicio);
        if (fim == -1) fim = json.indexOf("}", inicio);
        if (fim == -1) return null;
        return json.substring(inicio, fim).trim();
    }
}
