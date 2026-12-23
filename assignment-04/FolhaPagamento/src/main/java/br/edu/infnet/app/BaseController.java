package br.edu.infnet.app;

import io.javalin.Javalin;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

public class BaseController {
    public BaseController(Javalin server) {
        // Usando GET com o endpoint '/hello'
        server.get("/hello", ctx -> {
            ctx.status(200);
            ctx.result("Hello, Javalin!");
        });

        // Usando GET com o endpoint '/status'
        server.get("/status", ctx -> {
            Map<String, String> resposta = new LinkedHashMap<>();
            resposta.put("status", "ok");
            resposta.put("timestamp", Instant.now().toString());
            ctx.status(200);
            ctx.json(resposta);
        });

        // Usnaod POST com o endpoint '/echo'
        server.post("/echo", ctx -> {
            Map<String, Object> body = ctx.bodyAsClass(Map.class);
            if (body == null || !body.containsKey("mensagem")) {
                ctx.status(400);
                ctx.json(new Mensagem(400, "POST", "A chave 'mensagem' é obrigatória."));
                return;
            }
            Map<String, Object> resposta = new LinkedHashMap<>();
            resposta.put("mensagem", body.get("mensagem"));
            ctx.status(200);
            ctx.json(resposta);
        });

        // Usnado GET com o endpoint '/saudacao/{nome}'
        server.get("/saudacao/{nome}", ctx -> {
            String nome = ctx.pathParam("nome");
            Map<String, String> resposta = new LinkedHashMap<>();
            resposta.put("mensagem", "Olá, " + nome + "!");
            ctx.status(200);
            ctx.json(resposta);
        });
    }
}
