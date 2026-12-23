package br.edu.infnet;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class Exercicio11 {
    public static void main(String[] args) {
        String endpoint = "https://apichallenges.com/sim/entities";
        HttpURLConnection connection = null;

        try {
            // Configura a URL e define o verbo HTTP como OPTIONS
            URL url = URI.create(endpoint).toURL();
            connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("OPTIONS");
            connection.setConnectTimeout(10_000);

            // Recebe e imprime o código de status HTTP
            int statusCode = connection.getResponseCode();
            System.out.println("Código de Status HTTP: " + statusCode);

            // Lê o cabeçalho "Allow" retornado pelo servidor
            String metodosPermitidos = connection.getHeaderField("Allow");
            System.out.println("Métodos HTTP permitidos (Allow): " + metodosPermitidos);

            // Lê o corpo da resposta caso o servidor envie algo
            if (connection.getInputStream() != null) {
                StringBuilder resposta = new StringBuilder();
                try (BufferedReader in = new BufferedReader(
                        new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8))) {
                    String line;
                    while ((line = in.readLine()) != null) {
                        resposta.append(line);
                    }
                }
                String corpo = resposta.toString();
                System.out.println("Corpo da Resposta: " + (corpo.isEmpty() ? "[Corpo vazio]" : corpo));
            }

        } catch (Exception e) {
            System.err.println("Erro ao executar OPTIONS: " + e.getMessage());
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }
}
