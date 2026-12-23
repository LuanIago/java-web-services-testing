package br.edu.infnet;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class Exercicio10 {
    public static void main(String[] args) {
        String endpoint = "https://apichallenges.com/sim/entities/2";
        HttpURLConnection connection = null;

        try {
            URL url = URI.create(endpoint).toURL();
            connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("DELETE");
            connection.setRequestProperty("Accept", "application/json");
            connection.setConnectTimeout(10_000);

            // Captura o status HTTP
            int statusCode = connection.getResponseCode();
            System.out.println("Código de Status HTTP: " + statusCode);

            if (statusCode == HttpURLConnection.HTTP_FORBIDDEN) { // 403
                System.out.println("Aviso: Operação proibida (403 Forbidden). Esta entidade não pode ser removida.");
            } else if (statusCode == HttpURLConnection.HTTP_BAD_METHOD) { // 405
                System.out.println("Aviso: Método não permitido (405 Method Not Allowed) para este recurso.");
            }

            InputStream errorStream = connection.getErrorStream();
            if (errorStream != null) {
                StringBuilder resposta = new StringBuilder();
                try (BufferedReader in = new BufferedReader(
                        new InputStreamReader(errorStream, StandardCharsets.UTF_8))) {
                    String line;
                    while ((line = in.readLine()) != null) {
                        resposta.append(line);
                    }
                }
                System.out.println("Resposta do Servidor: " + resposta);
            }

        } catch (Exception e) {
            System.err.println("Erro ao executar DELETE: " + e.getMessage());
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }
}
