package br.edu.infnet;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class Exercicio05 {
    public static void main(String[] args) {
        String endpoint = "https://apichallenges.com/sim/entities";
        String jsonInput = "{\"name\": \"aluno\"}";
        HttpURLConnection connection = null;

        try {
            // Configura a URL e abre a conexão
            URL url = URI.create(endpoint).toURL();
            connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("POST");
            connection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            connection.setRequestProperty("Accept", "application/json");
            connection.setConnectTimeout(10_000);

            // Habilita o envio de corpo na requisição
            connection.setDoOutput(true);

            // Envia o JSON usando DataOutputStream
            try (DataOutputStream out = new DataOutputStream(connection.getOutputStream())) {
                byte[] dados = jsonInput.getBytes(StandardCharsets.UTF_8);
                out.write(dados);
                out.flush();
            }

            // Captura e imprime o status HTTP
            int statusCode = connection.getResponseCode();
            System.out.println("Código de Status HTTP: " + statusCode);

            // Lê o corpo da resposta com BufferedReader
            StringBuilder resposta = new StringBuilder();
            try (BufferedReader in = new BufferedReader(
                    new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = in.readLine()) != null) {
                    resposta.append(line);
                }
            }

            String corpoResposta = resposta.toString();
            System.out.println("Resposta do Servidor: " + corpoResposta);

            // Identifica e extrai o ID gerado no JSON
            String idGerado = extrairId(corpoResposta);
            System.out.println("ID gerado identificado: " + idGerado);

        } catch (Exception e) {
            System.err.println("Erro ao executar requisição POST: " + e.getMessage());
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }

    // Metodo auxiliar para extrair o valor numérico logo após o "id":
    private static String extrairId(String json) {
        String chave = "\"id\":";
        int inicio = json.indexOf(chave);
        if (inicio == -1) return "Não encontrado";

        inicio += chave.length();
        int fim = json.indexOf(",", inicio);
        if (fim == -1) fim = json.indexOf("}", inicio);

        return json.substring(inicio, fim).trim();
    }
}
