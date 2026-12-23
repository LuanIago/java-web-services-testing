package br.edu.infnet;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class Exercicio01 {
    public static void main(String[] args) {
        String endpoint = "https://apichallenges.com/sim/entities";
        HttpURLConnection connection = null;

        try {
            // Configura a URL e abre a conexão
            URL url = URI.create(endpoint).toURL();
            connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setRequestProperty("Accept", "application/json");
            connection.setConnectTimeout(10_000);

            // Obtém e imprime o código de status HTTP
            int statusCode = connection.getResponseCode();
            System.out.println("Código de Status HTTP: " + statusCode);

            // Lê o corpo da resposta usando BufferedReader
            StringBuilder resposta = new StringBuilder();
            try (BufferedReader in = new BufferedReader(
                    new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = in.readLine()) != null) {
                    resposta.append(line).append("\n");
                }
            }

            // Imprime o JSON retornado pelo servidor
            System.out.println("\nResposta do Servidor:");
            String jsonBruto = resposta.toString();

            int inicioArray = jsonBruto.indexOf("[") + 1;
            int fimArray = jsonBruto.lastIndexOf("]");
            String conteudoArray = jsonBruto.substring(inicioArray, fimArray);
            String[] entidades = conteudoArray.split("\\},\\{");

            for (String ent : entidades) {
                String linhaFormatada = ent;
                if (!linhaFormatada.startsWith("{")) linhaFormatada = "{" + linhaFormatada;
                if (!linhaFormatada.endsWith("}")) linhaFormatada = linhaFormatada + "}";

                System.out.println(linhaFormatada);
            }

        } catch (Exception e) {
            System.err.println("Erro ao executar requisição: " + e.getMessage());
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }
}
