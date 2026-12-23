package br.edu.infnet.client;

import br.edu.infnet.util.HttpUtil;
import org.json.simple.JSONObject;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.nio.charset.StandardCharsets;

public class Cliente1CriarMensalistaPost {

    @SuppressWarnings("unchecked")
    public static void main(String[] args) throws Exception {
        HttpURLConnection connection = HttpUtil.obterConexao(
                "http://localhost:7000/mensalistas",
                "POST"
        );

        JSONObject jsonObject = new JSONObject();
        jsonObject.put("matricula", 1001L);
        jsonObject.put("nome", "Luan Marques");
        jsonObject.put("cargo", "Engenheiro de Software");
        jsonObject.put("tipo", "mensalista");
        jsonObject.put("salario", 8231.29);

        try (OutputStream out = connection.getOutputStream()) {
            out.write(jsonObject.toJSONString().getBytes(StandardCharsets.UTF_8));
            out.flush();
        }

        int status = connection.getResponseCode();
        String resposta = HttpUtil.lerDadosConexao(connection);

        System.out.println("Status HTTP: " + status);
        System.out.println("Mensalista Criado: " + resposta);
    }
}
