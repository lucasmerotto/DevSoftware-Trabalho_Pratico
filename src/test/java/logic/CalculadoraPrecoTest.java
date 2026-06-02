package logic;

import br.edu.ufrgs.logic.CalculadoraPreco;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraPrecoTest {

    private CalculadoraPreco calculadora;

    @BeforeEach
    public void setup() {
        calculadora = new CalculadoraPreco();
    } // Setup da calculadora

    // Cobrir todos os casos de erro e limites possíveis (primeira hora e demais horas como limite ou dentro do intervalo do cálculo)
    // Argumento do método calculaPreco é em minutos
    @Test
    public void calculaPrecoPrimeiraHoraExata() {
        float preco = calculadora.calculaPreco(60);
        assertEquals(10.0f, preco);
    } // 10 reais porque ainda está no limite da primeira hora

    @Test
    public void calculaPrecoPrimeiraHoraFracionada() {
        float preco = calculadora.calculaPreco(1);
        assertEquals(10.0f, preco);
    }

    @Test
    public void calculaPrecoSegundaHoraExata() {
        float preco = calculadora.calculaPreco(120);
        assertEquals(12.0f, preco);
    } // 12 reais porque ainda está no limite da segunda hora

    @Test
    public void calculaPrecoSegundaHoraFracionada() {
        float preco = calculadora.calculaPreco(61);
        assertEquals(12.0f, preco);
    }

    @Test
    public void calculaPrecoVariosMinutos() {
        assertEquals(14.0f, calculadora.calculaPreco(121));
        assertEquals(14.0f, calculadora.calculaPreco(180)); // Ainda está no limite da terceira hora
    }

    @Test
    public void retornaZeroParaMinutosZeroOuNegativos() {
        assertEquals(0.0f, calculadora.calculaPreco(0));
        assertEquals(0.0f, calculadora.calculaPreco(-15));
    }  // Consistência de entrada
}
