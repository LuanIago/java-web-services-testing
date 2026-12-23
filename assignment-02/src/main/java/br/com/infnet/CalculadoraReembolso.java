package br.com.infnet;

public class CalculadoraReembolso {
    private HistoricoConsultas historico;
    private Auditoria auditoria;
    private AutorizadorReembolso autorizador;

    // Criei uma constante para armazenar o teto de reembolso
    private static final double TETO_REEMBOLSO = 150.0;

    public CalculadoraReembolso(HistoricoConsultas historico, Auditoria auditoria, AutorizadorReembolso autorizador) {
        this.historico = historico;
        this.auditoria = auditoria;
        this.autorizador = autorizador;
    }

    // Agora o metodo só recebe o parâmetro consulta
    public double calcular(Consulta consulta) {
        if (!autorizador.isAutorizado(consulta)) {
            throw new ConsultaNaoAutorizadaException("A consulta não foi autorizada pelo plano.");
        }

        historico.salvar(consulta);
        auditoria.registrarConsulta(consulta);

        double valorCalculado = consulta.getValor() * consulta.getPlano().getPercentualCobertura();

        // Retorna o menor valor entre o calculado e o teto.
        // Por exemplo, se der 140, retorna 140, e se der 200, retorna 150.
        return Math.min(valorCalculado, TETO_REEMBOLSO);
    }
}
