package logic;

import br.edu.ufrgs.logic.CalculadoraTempo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraTempoTest {

    private CalculadoraTempo calculadora;

    @BeforeEach
    public void setup() {
        calculadora = new CalculadoraTempo();
    }

    @Test
    public void calculaTempoCorretamente() {
        LocalDateTime entrada = LocalDateTime.of(2026, 6, 2, 10, 0);
        LocalDateTime saida = LocalDateTime.of(2026, 6, 2, 11, 15);

        int minutos = calculadora.calculaMinutosPermanencia(entrada, saida);
        assertEquals(75, minutos);
    } // 11:15 - 10:00 = 1 hora e 15 minutos = 75 minutos

    @Test
    public void calculaTempoZeroMinutos() {
        LocalDateTime entrada = LocalDateTime.of(2026, 6, 2, 10, 0);

        int minutos = calculadora.calculaMinutosPermanencia(entrada, entrada);
        assertEquals(0, minutos);
    } // 10:00 - 10:00 = 0 minutos

    @Test
    public void lancaExcecaoEntradaNula() {
        LocalDateTime saida = LocalDateTime.of(2026, 6, 2, 11, 15);
        assertThrows(IllegalArgumentException.class, () -> {
            calculadora.calculaMinutosPermanencia(null, saida);
        });
    } // Consistência de entrada

    @Test
    public void lancaExcecaoSaidaNula() {
        LocalDateTime entrada = LocalDateTime.of(2026, 6, 2, 10, 0);
        assertThrows(IllegalArgumentException.class, () -> {
            calculadora.calculaMinutosPermanencia(entrada, null);
        });
    } // Consistência de entrada

    @Test
    public void lancaExcecaoSaidaAntesDaEntrada() {
        LocalDateTime entrada = LocalDateTime.of(2026, 6, 2, 10, 0);
        LocalDateTime saida = LocalDateTime.of(2026, 6, 2, 9, 30);

        assertThrows(IllegalArgumentException.class, () -> {
            calculadora.calculaMinutosPermanencia(entrada, saida);
        });
    } // Tempo de permanência inválido (seria negativo)
}
