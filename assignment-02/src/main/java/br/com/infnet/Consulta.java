package br.com.infnet;

public class Consulta {
    private Paciente paciente;
    private PlanoSaude plano;
    private double valor;

    public Consulta(Paciente paciente, PlanoSaude plano, double valor) {
        this.paciente = paciente;
        this.plano = plano;
        this.valor = valor;
    }

    public double getValor() {
        return valor;
    }

    public PlanoSaude getPlano() {
        return plano;
    }
}
