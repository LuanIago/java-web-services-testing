package br.com.infnet;

public class ConsultaNaoAutorizadaException extends RuntimeException {
    public ConsultaNaoAutorizadaException(String mensagem) {
        super(mensagem);
    }
}
