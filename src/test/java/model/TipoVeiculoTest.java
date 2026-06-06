package model;

import br.edu.ufrgs.model.Placa;
import br.edu.ufrgs.model.TipoVeiculo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TipoVeiculoTest {
 
    @Test
    
    public void testCarroValido(){

        TipoVeiculo resultado = TipoVeiculo.fromString("CarrO");

        assertEquals(TipoVeiculo.CARRO, resultado);

    }
    
    @Test
    
    public void testMotoValida(){

        TipoVeiculo resultado = TipoVeiculo.fromString("Moto");

        assertEquals(TipoVeiculo.MOTO, resultado);

    }

    @Test

    public void testVeiculoNulo(){

        NullPointerException erroValidacao = assertThrows(NullPointerException.class, () ->
            TipoVeiculo.fromString(null)
        );

    }

    @Test

    public void testVeiculoInvalido(){

        IllegalArgumentException erroValidacao = assertThrows(IllegalArgumentException.class, () ->
            TipoVeiculo.fromString("bicicleta")
        );

        assertEquals("Tipo de veículo inválido", erroValidacao.getMessage());

    }


}
