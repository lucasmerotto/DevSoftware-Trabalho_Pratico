package model;

import br.edu.ufrgs.model.Placa;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PlacaTest {
    
    @Test

    public void testPlacaValida(){
        
        assertDoesNotThrow(() -> 
            new Placa("ABC-1234")
        );

    }


    @Test
    
    public void testPlacaInvalida(){

        IllegalArgumentException erroValidacao = assertThrows(IllegalArgumentException.class, () ->
            new Placa("ABCD-12")
        );

        assertEquals("Placa inválida.", erroValidacao.getMessage());

    }

    @Test

    public void testPlacaNula(){
        
        IllegalArgumentException erroValidacao = assertThrows(IllegalArgumentException.class, () ->
            new Placa(null)
        );

        assertEquals("Placa inválida.", erroValidacao.getMessage());
        
    }

}
