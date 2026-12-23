package br.edu.infnet;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class Exercicio03 {
    public static void main(String[] args) {
        String endpoint = "https://apichallenges.com/sim/entities/13";
        HttpURLConnection connection = null;

        try {
            // Configura a URL e abre a conexão
            URL url = URI.create(endpoint).toURL();
            connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setRequestProperty("Accept", "application/json");
            connection.setConnectTimeout(10_000);

            // Captura e imprime o status HTTP
            int statusCode = connection.getResponseCode();
            System.out.println("Código de Status HTTP: " + statusCode);

            // Verifica se retornou 404 para exibir a mensagem adequada
            if (statusCode == HttpURLConnection.HTTP_NOT_FOUND) { // HTTP_NOT_FOUND = 404
                System.out.println("Aviso: A entidade solicitada (ID 13) não foi encontrada no servidor.");
            }

            // Escolhe o stream correto = getErrorStream para erros >= 400)
            InputStream stream = (statusCode >= 400)
                    ? connection.getErrorStream()
                    : connection.getInputStream();

            // Lê o corpo da resposta (mesmo no erro 404, a API envia uma mensagem JSON explicando)
            if (stream != null) {
                StringBuilder resposta = new StringBuilder();
                try (BufferedReader in = new BufferedReader(
                        new InputStreamReader(stream, StandardCharsets.UTF_8))) {
                    String line;
                    while ((line = in.readLine()) != null) {
                        resposta.append(line);
                    }
                }
                System.out.println("Resposta do Servidor: " + resposta);
            }

        } catch (Exception e) {
            System.err.println("Erro inesperado na requisição: " + e.getMessage());
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }
}
