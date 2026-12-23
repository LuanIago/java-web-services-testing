package br.edu.infnet.client;

import br.edu.infnet.util.HttpUtil;

import java.net.HttpURLConnection;

public class Cliente4StatusGet {

    public static void main(String[] args) throws Exception {
        HttpURLConnection connection = HttpUtil.obterConexao(
                "http://localhost:7000/status",
                "GET"
        );

        int status = connection.getResponseCode();
        String resposta = HttpUtil.lerDadosConexao(connection);

        System.out.println("Status HTTP: " + status);
        System.out.println("Status do Servidor: " + resposta);
    }
}
