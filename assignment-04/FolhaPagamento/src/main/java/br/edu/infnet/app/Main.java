package br.edu.infnet.app;

import io.javalin.Javalin;

public class Main {
    public static Javalin criarAplicacao() {
        Javalin server = Javalin.create();
        new BaseController(server);
        new MensalistaController(server);
        return server;
    }

    public static void main(String[] args) {
        Javalin server = criarAplicacao();
        server.start(7000);
    }
}
