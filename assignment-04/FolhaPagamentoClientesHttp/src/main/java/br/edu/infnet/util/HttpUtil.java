package br.edu.infnet.util;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class HttpUtil {

    public static HttpURLConnection obterConexao(String path, String metodo) throws Exception {
        if (path == null || path.isBlank() || metodo == null || metodo.isBlank()) {
            return null;
        }
        URL url = new URL(path);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setConnectTimeout(10_000);
        connection.setRequestMethod(metodo);
        connection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
        connection.setRequestProperty("Accept", "application/json");

        if ("POST".equalsIgnoreCase(metodo) || "PUT".equalsIgnoreCase(metodo)) {
            connection.setDoOutput(true);
        }
        return connection;
    }

    public static String lerDadosConexao(HttpURLConnection connection) throws Exception {
        if (connection == null) {
            return null;
        }
        InputStream stream = (connection.getResponseCode() >= 400)
                ? connection.getErrorStream()
                : connection.getInputStream();

        if (stream == null) {
            return "";
        }

        BufferedReader in = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8));
        String line;
        StringBuilder texto = new StringBuilder();
        while ((line = in.readLine()) != null) {
            texto.append(line).append("\n");
        }
        in.close();
        return texto.toString().trim();
    }
}
