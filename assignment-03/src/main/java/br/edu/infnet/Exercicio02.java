package br.edu.infnet;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class Exercicio02 {
    public static void main(String[] args) {
        String baseUrl = "https://apichallenges.com/sim/entities/";

        // Percorre os IDs de 1 até 8
        for (int id = 1; id <= 8; id++) {
            String endpoint = baseUrl + id;
            HttpURLConnection connection = null;

            try {
                // Abre a conexão para o ID atual
                URL url = URI.create(endpoint).toURL();
                connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");
                connection.setRequestProperty("Accept", "application/json");
                connection.setConnectTimeout(10_000);

                // Captura o status HTTP
                int statusCode = connection.getResponseCode();

                // Lê o corpo da resposta
                StringBuilder resposta = new StringBuilder();
                try (BufferedReader in = new BufferedReader(
                        new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8))) {
                    String line;
                    while ((line = in.readLine()) != null) {
                        resposta.append(line);
                    }
                }

                // Imprime o resultado de cada entidade
                System.out.println("ID " + id + " | Status: " + statusCode + " | Resposta: " + resposta);

            } catch (Exception e) {
                System.err.println("Erro ao buscar entidade ID " + id + ": " + e.getMessage());
            } finally {
                if (connection != null) {
                    connection.disconnect();
                }
            }
        }
    }
}
