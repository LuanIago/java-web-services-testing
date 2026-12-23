package br.edu.infnet;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class Exercicio09 {
    public static void main(String[] args) {
        String endpoint = "https://apichallenges.com/sim/entities/9";

        // Deleta a entidade 9
        System.out.println("=== ETAPA 1: Enviando DELETE para entidade 9 ===");
        executarRequisicao(endpoint, "DELETE");

        // Tenta acessar a entidade 9 com GET logo após o DELETE
        System.out.println("\n=== ETAPA 2: Tentando acessar entidade 9 com GET ===");
        executarRequisicao(endpoint, "GET");
    }

    private static void executarRequisicao(String endpoint, String metodo) {
        HttpURLConnection connection = null;
        try {
            URL url = URI.create(endpoint).toURL();
            connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod(metodo);
            connection.setRequestProperty("Accept", "application/json");
            connection.setConnectTimeout(10_000);

            int statusCode = connection.getResponseCode();
            System.out.println("Método: " + metodo + " | Status HTTP: " + statusCode);

            if (statusCode == HttpURLConnection.HTTP_NOT_FOUND) {
                System.out.println("Confirmação: A entidade 9 retornou 404 (Não encontrada).");
            }

            InputStream stream = (statusCode >= 400)
                    ? connection.getErrorStream()
                    : connection.getInputStream();

            if (stream != null) {
                StringBuilder resposta = new StringBuilder();
                try (BufferedReader in = new BufferedReader(
                        new InputStreamReader(stream, StandardCharsets.UTF_8))) {
                    String line;
                    while ((line = in.readLine()) != null) {
                        resposta.append(line);
                    }
                }
                String corpo = resposta.toString();
                System.out.println("Resposta do Servidor: " + (corpo.isEmpty() ? "[Corpo vazio]" : corpo));
            }

        } catch (Exception e) {
            System.err.println("Erro na requisição (" + metodo + "): " + e.getMessage());
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }
}

