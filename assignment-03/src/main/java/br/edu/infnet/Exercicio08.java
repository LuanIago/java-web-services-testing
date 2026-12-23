package br.edu.infnet;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class Exercicio08 {
    public static void main(String[] args) {
        String endpoint = "https://apichallenges.com/sim/entities/10";
        String jsonUpdate = "{\"name\": \"atualizado\"}";

        // Envia o PUT para atualizar a entidade 10
        System.out.println("=== ETAPA 1: Enviando PUT de atualização ===");
        executarRequisicao(endpoint, "PUT", jsonUpdate);

        // Faz o GET posterior para avaliar o comportamento da API
        System.out.println("\n=== ETAPA 2: Verificando entidade 10 com GET ===");
        executarRequisicao(endpoint, "GET", null);
    }

    private static void executarRequisicao(String endpoint, String metodo, String jsonBody) {
        HttpURLConnection connection = null;
        try {
            URL url = URI.create(endpoint).toURL();
            connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod(metodo);
            connection.setRequestProperty("Accept", "application/json");
            connection.setConnectTimeout(10_000);

            if (jsonBody != null) {
                connection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                connection.setDoOutput(true);
                try (DataOutputStream out = new DataOutputStream(connection.getOutputStream())) {
                    out.write(jsonBody.getBytes(StandardCharsets.UTF_8));
                    out.flush();
                }
            }

            int statusCode = connection.getResponseCode();
            System.out.println("Método: " + metodo + " | Status HTTP: " + statusCode);

            StringBuilder resposta = new StringBuilder();
            try (BufferedReader in = new BufferedReader(
                    new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = in.readLine()) != null) {
                    resposta.append(line);
                }
            }
            System.out.println("Resposta do Servidor: " + resposta);

        } catch (Exception e) {
            System.err.println("Erro na requisição (" + metodo + "): " + e.getMessage());
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }
}

