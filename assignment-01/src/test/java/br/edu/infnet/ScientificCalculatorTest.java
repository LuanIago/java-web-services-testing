package br.edu.infnet;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ScientificCalculatorTest {
    ScientificCalculator calculadora;

    // Configuração do ambiente (setup):
    @BeforeEach
    public void prepararCalculadora() {
        calculadora = new ScientificCalculator();
    }

    // Operações básicas (caminho feliz):
    @Test
    public void add_TwoNumbers_ReturnsCorrectSum() {
        Assertions.assertEquals(26, calculadora.add(20, 6));
    }

    @Test
    public void subtract_TwoNumbers_ReturnsCorrectDifference() {
        // Fase 1 e 2: Setup (via BeforeEach) e Execution - Executa o método e armazena o retorno
        double testSubtract = calculadora.subtract(50, 20);

        // Fase 3: Assertion - Compara o retorno da 'Execution' com o valor esperado
        Assertions.assertEquals(30, testSubtract);

        // Fase 4: Teardown - Limpeza de recursos
        // Não é obrigatório para objetos simples no Java, mas simulei anulando a referência do objeto 'calculadora'
        calculadora = null;
    }


    // Funções avançadas (caminho feliz)
    @Test
    public void squareRoot_PositiveNumber_ReturnsSquareRoot() {
        Assertions.assertEquals(5.0, calculadora.squareRoot(25));
    }

    @Test
    public void sin_ValidDegrees_ReturnsCorrectSine() {
        Assertions.assertEquals(0.5, calculadora.sin(30), 0.0001);
    }

    @Test
    public void log_PositiveNumber_ReturnsCorrectLogarithm() {
        Assertions.assertEquals(0, calculadora.log(1), 0.0001);
    }


    // Cenários de exceção (corner cases)
    @Test
    public void squareRoot_NegativeNumber_ThrowsIllegalArgumentException() {
        Assertions.assertThrows(IllegalArgumentException.class, () ->
                calculadora.squareRoot(-5.0));
    }

    @Test
    public void divide_ByZero_ThrowsIllegalArgumentException() {
        Assertions.assertThrows(IllegalArgumentException.class, () ->
                calculadora.divide(20, 0));
    }
}
