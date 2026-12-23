package br.edu.infnet.domain;

public class Funcionario {
    protected String id;
    protected long matricula;
    protected String nome;
    protected String cargo;
    protected String tipo;

    public Funcionario() {
    }

    public Funcionario(long matricula, String nome, String cargo, String tipo) {
        this.matricula = matricula;
        this.nome = nome;
        this.cargo = cargo;
        this.tipo = tipo;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public long getMatricula() {
        return matricula;
    }

    public void setMatricula(long matricula) {
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "Funcionario{" +
                "matricula=" + matricula +
                ", nome='" + nome + '\'' +
                ", cargo='" + cargo + '\'' +
                ", tipo='" + tipo + '\'' +
                '}';
    }
}
