package br.com.infnet;

public class AuditoriaSpy implements Auditoria {

    // Variável que o spy usa para "lembrar" se foi chamado:
    private boolean metodoRegistrarConsultaFoiChamado = false;
    private Consulta consultaRegistrada = null; // Guarda o objeto para uma verificação futura

    @Override
    public void registrarConsulta(Consulta consulta) {
        this.metodoRegistrarConsultaFoiChamado = true;
        this.consultaRegistrada = consulta;
    }

    // Métodos para o teste investigar o spy
    public boolean isChamado() {
        return metodoRegistrarConsultaFoiChamado;
    }

    public Consulta getConsultaRegistrada() {
        return consultaRegistrada;
    }
}
