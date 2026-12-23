package br.com.infnet;

public class PlanoSaudeStub implements PlanoSaude {

    private double percentualFixo;

    public PlanoSaudeStub(double percentualFixo) {
        this.percentualFixo = percentualFixo;
    }

    @Override
    public double getPercentualCobertura() {
        return this.percentualFixo;
    }
}
