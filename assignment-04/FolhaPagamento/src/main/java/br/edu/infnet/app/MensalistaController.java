package br.edu.infnet.app;

import br.edu.infnet.domain.Mensalista;
import br.edu.infnet.services.MensalistaService;
import io.javalin.Javalin;

import java.util.List;
import java.util.Optional;

public class MensalistaController {
    private final MensalistaService service;

    public MensalistaController(Javalin server) {
        this.service = new MensalistaService();

        // Usando GET com o endpoint '/mensalistas' para listar todos os mensalistas
        server.get("/mensalistas", ctx -> {
            List<Mensalista> mensalistas = service.listarTodos();
            ctx.status(200);
            ctx.json(mensalistas);
        });

        // Usando GET com o endppoint '/mensalistas/{matricula}' para realizar a busca por matrícula
        server.get("/mensalistas/{matricula}", ctx -> {
            String param = ctx.pathParam("matricula");
            try {
                long matricula = Long.parseLong(param);
                Optional<Mensalista> mensalista = service.buscarPorMatricula(matricula);
                if (mensalista.isPresent()) {
                    ctx.status(200);
                    ctx.json(mensalista.get());
                } else {
                    ctx.status(404);
                    ctx.json(new Mensagem(404, "GET", "Mensalista não encontrado."));
                }
            } catch (NumberFormatException e) {
                ctx.status(400);
                ctx.json(new Mensagem(400, "GET", "Matrícula deve ser numérica."));
            } catch (IllegalArgumentException e) {
                ctx.status(400);
                ctx.json(new Mensagem(400, "GET", e.getMessage()));
            }
        });

        // Usando POST com o endppoint '/mensalistas' para a criação de um novo mensalista
        server.post("/mensalistas", ctx -> {
            try {
                Mensalista mensalista = ctx.bodyAsClass(Mensalista.class);
                Mensalista criado = service.cadastrar(mensalista);
                ctx.status(201);
                ctx.json(criado);
            } catch (IllegalArgumentException e) {
                ctx.status(400);
                ctx.json(new Mensagem(400, "POST", e.getMessage()));
            } catch (Exception e) {
                ctx.status(400);
                ctx.json(new Mensagem(400, "POST", "JSON inválido na requisição."));
            }
        });
    }
}
