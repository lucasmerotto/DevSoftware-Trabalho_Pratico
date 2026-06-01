package logic;

import br.edu.ufrgs.logic.GerenciaEntrada;
import br.edu.ufrgs.data.EstacionamentoRepository;
import br.edu.ufrgs.model.Placa;
import br.edu.ufrgs.model.TipoVeiculo;
import br.edu.ufrgs.model.Veiculo;
import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class GerenciaEntradaTest {

    private EstacionamentoRepository repositorio;
    private GerenciaEntrada gerenciador;

    Placa placa = new Placa ("ABC-1234");
    TipoVeiculo tipo = TipoVeiculo.CARRO;
    LocalDateTime entrada = LocalDateTime.now();
    String descricao = "BYD Dolphin";

    @BeforeEach
    public void Repositorio() {

        repositorio = mock(EstacionamentoRepository.class);
        gerenciador = new GerenciaEntrada(repositorio);

        when(repositorio.getCapacidade()).thenReturn(200);
    }


    @Test
    public void efetivaEntradaTemVaga(){

        when(repositorio.getNumeroVeiculos()).thenReturn(0);

        assertDoesNotThrow(() -> {
            gerenciador.efetivaEntrada(placa, tipo, entrada, descricao);
         });

        // Verifica se veiculo foi salvo só 1 vez
        verify(repositorio, times(1)).registrarEntrada(any(Veiculo.class));
    }


    
    @Test
    public void naoEfetivaEntradaLotado() {
        
        when(repositorio.getNumeroVeiculos()).thenReturn(200);

        IllegalStateException excecao = assertThrows(IllegalStateException.class, () -> {
            gerenciador.efetivaEntrada(placa, tipo, entrada, descricao);
        });

        assertEquals("Estacionamento Lotado.", excecao.getMessage());

        // Verifica se nunca foi salvo 
        verify(repositorio, never()).registrarEntrada(any(Veiculo.class));
    }
}
