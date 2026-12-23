package br.edu.infnet.app;

public class Mensagem {
    private int codigo;
    private String operacao;
    private String mensagem;

    public Mensagem() {
    }

    public Mensagem(int codigo, String operacao, String mensagem) {
        this.codigo = codigo;
        this.operacao = operacao;
        this.mensagem = mensagem;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getOperacao() {
        return operacao;
    }

    public void setOperacao(String operacao) {
        this.operacao = operacao;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }
}
