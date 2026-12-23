package br.edu.infnet;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class Exercicio04 {
    public static void main(String[] args) {
        HttpURLConnection connection = null;

        try {
            // Parâmetros fictícios
            String baseUrl = "https://apichallenges.com/sim/entities";
            String categoria = URLEncoder.encode("teste", StandardCharsets.UTF_8);
            String limite = URLEncoder.encode("5", StandardCharsets.UTF_8);

            // Para montar a URL final
            String urlFinal = baseUrl + "?categoria=" + categoria + "&limite=" + limite;

            // Imprime a URL final montada
            System.out.println("URL Final Montada: " + urlFinal);

            // Abre a conexão
            URL url = URI.create(urlFinal).toURL();
            connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setRequestProperty("Accept", "application/json");
            connection.setConnectTimeout(10_000);

            // Imprime o código de status HTTP
            int statusCode = connection.getResponseCode();
            System.out.println("Código de Status HTTP: " + statusCode);

            // Lê e imprime o corpo da resposta
            StringBuilder resposta = new StringBuilder();
            try (BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = in.readLine()) != null) {
                    resposta.append(line);
                }
            }

            System.out.println("\nResposta do Servidor: ");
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
