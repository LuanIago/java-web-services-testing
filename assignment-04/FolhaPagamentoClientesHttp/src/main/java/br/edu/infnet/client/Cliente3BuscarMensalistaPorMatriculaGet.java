package br.edu.infnet.client;

import br.edu.infnet.util.HttpUtil;

import java.net.HttpURLConnection;

public class Cliente3BuscarMensalistaPorMatriculaGet {

    public static void main(String[] args) throws Exception {
        long matricula = 1001L;
        HttpURLConnection connection = HttpUtil.obterConexao(
                "http://localhost:7000/mensalistas/" + matricula,
                "GET"
        );

        int status = connection.getResponseCode();
        String resposta = HttpUtil.lerDadosConexao(connection);

        System.out.println("Status HTTP: " + status);
        System.out.println("Mensalista Encontrado: " + resposta);
    }
}
