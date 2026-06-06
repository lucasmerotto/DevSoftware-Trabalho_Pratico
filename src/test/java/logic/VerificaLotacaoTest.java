package logic;

import br.edu.ufrgs.logic.VerificaLotacao;
import br.edu.ufrgs.data.EstacionamentoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


public class VerificaLotacaoTest {

    private EstacionamentoRepository repositorio;
    private VerificaLotacao verificador;

    @BeforeEach
    public void Repositorio() {
        repositorio = mock(EstacionamentoRepository.class);
        verificador = new VerificaLotacao(repositorio);

         when(repositorio.getCapacidade()).thenReturn(200);
    }

    @Test
    public void verificaLotacaoTemVaga() {
       
        when(repositorio.getNumeroVeiculos()).thenReturn(199); 
        assertDoesNotThrow(verificador::validaEntrada);
    }

    @Test
    public void deveLancarExcecaoQuandoEstacionamentoLotado() {
        
        when(repositorio.getNumeroVeiculos()).thenReturn(200);

        // garante que lance a exceção certa 
        IllegalStateException excecao = assertThrows(IllegalStateException.class, verificador::validaEntrada);
        
        assertEquals("Estacionamento Lotado.", excecao.getMessage());
    }
}