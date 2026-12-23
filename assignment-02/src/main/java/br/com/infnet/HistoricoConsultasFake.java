package br.com.infnet;

import java.util.ArrayList;
import java.util.List;

public class HistoricoConsultasFake implements HistoricoConsultas {
    // A lista abaixo seria o 'banco de dados' em memória
    private List<Consulta> bancoDeDados = new ArrayList<>();

    @Override
    public void salvar(Consulta consulta) {
        bancoDeDados.add(consulta);
    }

    @Override
    public List<Consulta> buscarTodas() {
        return bancoDeDados;
    }
}
