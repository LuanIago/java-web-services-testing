package br.edu.infnet.domain;

public class Mensalista extends Funcionario {
    protected double salario;

    public Mensalista() {
        this.tipo = "mensalista";
    }

    public Mensalista(long matricula, String nome, String cargo, String tipo, double salario) {
        super(matricula, nome, cargo, tipo);
        this.salario = salario;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
}
