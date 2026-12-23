package br.com.infnet;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;

public class CalculadoraReembolsoTest {
    // Teste da etapa 1:
    @Test
    public void calcularValorASerReembolsado() {
        HistoricoConsultasFake historicoFake = new HistoricoConsultasFake();
        AuditoriaSpy auditoriaSpy = new AuditoriaSpy();
        AutorizadorReembolso autorizadorMock = Mockito.mock(AutorizadorReembolso.class);
        Mockito.when(autorizadorMock.isAutorizado(any(Consulta.class))).thenReturn(true);
        CalculadoraReembolso reembolso = new CalculadoraReembolso(historicoFake, auditoriaSpy, autorizadorMock);

        Consulta consulta = criarConsultaPadrao(200.0, 0.70);
        double valor = reembolso.calcular(consulta);

        // Substituí o assertEquals direto pelo novo helper
        assertValoresComMargemDeErro(140.0, valor);
    }

    // Teste da etapa 2:
    @Test
    public void deveRetornarZeroQuandoCoberturaForZero() {
        HistoricoConsultasFake historicoFake = new HistoricoConsultasFake();
        AuditoriaSpy auditoriaSpy = new AuditoriaSpy();
        AutorizadorReembolso autorizadorMock = Mockito.mock(AutorizadorReembolso.class);
        Mockito.when(autorizadorMock.isAutorizado(any(Consulta.class))).thenReturn(true);
        CalculadoraReembolso reembolso = new CalculadoraReembolso(historicoFake, auditoriaSpy, autorizadorMock);

        Consulta consulta = criarConsultaPadrao(200.0, 0.0);
        double valor = reembolso.calcular(consulta); // 0% de cobertura

        // Substituí o assertEquals direto pelo novo helper
        assertValoresComMargemDeErro(0.0, valor);
    }

    @Test
    public void deveRetornarValorIntegralQuandoCoberturaForCemPorcento() {
        HistoricoConsultasFake historicoFake = new HistoricoConsultasFake();
        AuditoriaSpy auditoriaSpy = new AuditoriaSpy();
        AutorizadorReembolso autorizadorMock = Mockito.mock(AutorizadorReembolso.class);
        Mockito.when(autorizadorMock.isAutorizado(any(Consulta.class))).thenReturn(true);
        CalculadoraReembolso reembolso = new CalculadoraReembolso(historicoFake, auditoriaSpy, autorizadorMock);

        Consulta consulta = criarConsultaPadrao(130.0, 1.0);
        double valor = reembolso.calcular(consulta);

        // Substituí o assertEquals direto pelo novo helper
        assertValoresComMargemDeErro(130.0, valor);
    }

    @Test
    public void deveRetornarZeroQuandoValorConsultaForZero() {
        HistoricoConsultasFake historicoFake = new HistoricoConsultasFake();
        AuditoriaSpy auditoriaSpy = new AuditoriaSpy();
        AutorizadorReembolso autorizadorMock = Mockito.mock(AutorizadorReembolso.class);
        Mockito.when(autorizadorMock.isAutorizado(any(Consulta.class))).thenReturn(true);
        CalculadoraReembolso reembolso = new CalculadoraReembolso(historicoFake, auditoriaSpy, autorizadorMock);

        Consulta consulta = criarConsultaPadrao(0.0, 0.70);
        double valor = reembolso.calcular(consulta);

        // Substituí o assertEquals direto pelo novo helper
        assertValoresComMargemDeErro(0.0, valor);
    }

    // Teste da etapa 5:
    @Test
    public void deveSalvarConsultaNoHistoricoAposCalcularReembolso() {
        // Arrange (Preparação)
        HistoricoConsultasFake historicoFake = new HistoricoConsultasFake();
        AuditoriaSpy auditoriaSpy = new AuditoriaSpy();
        AutorizadorReembolso autorizadorMock = Mockito.mock(AutorizadorReembolso.class);
        Mockito.when(autorizadorMock.isAutorizado(any(Consulta.class))).thenReturn(true);
        CalculadoraReembolso reembolso = new CalculadoraReembolso(historicoFake, auditoriaSpy, autorizadorMock);

        // Outra aplicação do helper:
        Consulta consulta = criarConsultaPadrao(200.0, 0.70);

        // Act (Ação)
        reembolso.calcular(consulta);

        // Assert (Verificação)
        List<Consulta> consultasSalvas = historicoFake.buscarTodas();
        assertEquals(1, consultasSalvas.size(), "O histórico deve conter exatamente 1 consulta salva.");
        assertEquals(200.0, consultasSalvas.get(0).getValor(), "O valor da consulta salva deve bater com o calculado.");
    }

    // Teste da etapa 7:
    @Test
    public void deveChamarServicoDeAuditoriaAoCalcularReembolso() {
        // Arrange
        HistoricoConsultasFake historico = new HistoricoConsultasFake();
        AuditoriaSpy auditoriaSpy = new AuditoriaSpy();
        AutorizadorReembolso autorizadorMock = Mockito.mock(AutorizadorReembolso.class);
        Mockito.when(autorizadorMock.isAutorizado(any(Consulta.class))).thenReturn(true);
        CalculadoraReembolso reembolso = new CalculadoraReembolso(historico, auditoriaSpy, autorizadorMock);

        // Outra aplicação do helper:
        Consulta consulta = criarConsultaPadrao(200.0, 0.70);

        // Act
        reembolso.calcular(consulta);

        // Assert: 'Interroguei' o spy para ver se ele viu a ação
        assertTrue(auditoriaSpy.isChamado(), "A auditoria deveria ter sido chamada ao calcular o reembolso.");
        assertEquals(200.0, auditoriaSpy.getConsultaRegistrada().getValor());
    }

    // Testa da etapa 8:
    @Test
    public void deveLancarExcecaoQuandoConsultaNaoForAutorizada() {
        // Arrange
        HistoricoConsultasFake historico = new HistoricoConsultasFake();
        AuditoriaSpy auditoriaSpy = new AuditoriaSpy();
        AutorizadorReembolso autorizadorMock = Mockito.mock(AutorizadorReembolso.class);
        Mockito.when(autorizadorMock.isAutorizado(any(Consulta.class))).thenReturn(false);
        CalculadoraReembolso reembolso = new CalculadoraReembolso(historico, auditoriaSpy, autorizadorMock);

        // Outra aplicação do helper:
        Consulta consulta = criarConsultaPadrao(200.0, 0.70);

        // Assert & Act simultâneos:
        // Garanti que a ação de calcular vai lançar a exceção esperada
        assertThrows(ConsultaNaoAutorizadaException.class, () -> {
            reembolso.calcular(consulta);
        }, "Deveria barrar o cálculo de consultas não autorizadas.");
    }

    // Teste da etapa 11:
    @Test
    public void deveLimitarReembolsoAoTetoDeCentoECinquentaReais() {
        HistoricoConsultasFake historico = new HistoricoConsultasFake();
        AuditoriaSpy auditoriaSpy = new AuditoriaSpy();
        AutorizadorReembolso autorizadorMock = Mockito.mock(AutorizadorReembolso.class);
        Mockito.when(autorizadorMock.isAutorizado(any(Consulta.class))).thenReturn(true);
        CalculadoraReembolso reembolso = new CalculadoraReembolso(historico, auditoriaSpy, autorizadorMock);

        // Simulei uma consulta que daria R$ 200 de reembolso:
        Consulta consulta = criarConsultaPadrao(200.0, 1.0);

        double valor = reembolso.calcular(consulta);

        // Usei o helper da etapa 10 para garantir que o valor devolvido barrado seja exatamente R$ 150,00
        assertValoresComMargemDeErro(150.0, valor);
    }

    // Teste da etapa 12
    @Test
    public void deveProcessarConsultaCompletaIntegrandoTodosOsComponentes() {
        // Arrange: prepara a infraestrutura de teste
        HistoricoConsultasFake historico = new HistoricoConsultasFake();   // FAKE
        AuditoriaSpy auditoria = new AuditoriaSpy();                       // SPY
        AutorizadorReembolso autorizadorMock = Mockito.mock(AutorizadorReembolso.class); // MOCK

        // Programei o Mock para autorizar a consulta
        Mockito.when(autorizadorMock.isAutorizado(any(Consulta.class))).thenReturn(true);

        // Injetei todas as dependências isoladas na classe de produção
        CalculadoraReembolso reembolso = new CalculadoraReembolso(historico, auditoria, autorizadorMock);

        // Uso do HELPER (junção do DUMMY de br.com.infnet.Paciente e o STUB de Plano de Saúde)
        // Valor de R$ 120.0 com 80% de cobertura. O resultado esperado é de R$ 96.00.
        Consulta consulta = criarConsultaPadrao(120.0, 0.80);

        // Act: A ação central
        double valorReembolsado = reembolso.calcular(consulta);

        // Assert: a auditoria de todo o sistema

        // Validando a matemática
        assertValoresComMargemDeErro(96.0, valorReembolsado);

        // Validando o Fake
        assertEquals(1, historico.buscarTodas().size(), "A consulta deve ter sido salva no histórico fake.");

        // Validando o Spy
        assertTrue(auditoria.isChamado(), "A auditoria deve ser notificada do cálculo.");
        assertEquals(120.0, auditoria.getConsultaRegistrada().getValor());

        // Validando o Mock
        Mockito.verify(autorizadorMock, Mockito.times(1)).isAutorizado(consulta);
    }

    // Metodo Helper da etapa 9
    private Consulta criarConsultaPadrao(double valor, double percentualCobertura) {
        Paciente dummyPaciente = new Paciente();
        PlanoSaude planoStub = new PlanoSaudeStub(percentualCobertura);
        return new Consulta(dummyPaciente, planoStub, valor);
    }

    // Metodo Helper da etapa 10
    // Compara dois valores decimais aceitando uma margem de diferença de 0.01 (1 centavo)
    private void assertValoresComMargemDeErro(double esperado, double calculado) {
        assertEquals(esperado, calculado, 0.01,
                "Os valores financeiros devem ser iguais considerando a margem de 1 centavo.");
    }
}
