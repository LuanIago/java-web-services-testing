package br.com.infnet;

import java.util.List;

public interface HistoricoConsultas {
    void salvar(Consulta consulta);

    List<Consulta> buscarTodas();
}
