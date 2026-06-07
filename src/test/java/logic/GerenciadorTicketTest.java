package logic;

import br.edu.ufrgs.data.EstacionamentoRepository;
import br.edu.ufrgs.data.HistoricoRepository;
import br.edu.ufrgs.logic.GerenciadorTicket;
import br.edu.ufrgs.model.Placa;
import br.edu.ufrgs.model.TicketCheckout;
import br.edu.ufrgs.model.TipoVeiculo;
import br.edu.ufrgs.model.Veiculo;
import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class GerenciadorTicketTest {

    private EstacionamentoRepository estacionamentoRepo;
    private HistoricoRepository historicoRepo;
    private GerenciadorTicket gerenciador;

    private Placa placa = new Placa("ABC-1234");
    private TipoVeiculo tipo = TipoVeiculo.CARRO;
    private LocalDateTime entrada = LocalDateTime.of(2026, 6, 5, 10, 0);
    private LocalDateTime saida = LocalDateTime.of(2026, 6, 5, 11, 0);
    private String descricao = "BYD Dolphin";
    private Veiculo veiculo = new Veiculo(placa, tipo, entrada, descricao);

    @BeforeEach
    public void setup() {
        estacionamentoRepo = mock(EstacionamentoRepository.class);
        historicoRepo = mock(HistoricoRepository.class);
        gerenciador = new GerenciadorTicket(estacionamentoRepo, historicoRepo);
    }

    @Test
    public void criaTicketComSucessoAPartirDoVeiculo() {
        TicketCheckout ticket = gerenciador.criaTicket(veiculo, saida);

        assertNotNull(ticket);
        assertEquals(veiculo, ticket.getVeiculo());
        assertEquals(saida, ticket.getMomentoSaida());
    }

    @Test
    public void deveLancarExcecaoCriandoTicketComVeiculoNulo() {
        // Garante que lance a exceção com a mensagem correta
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> {
            gerenciador.criaTicket((Veiculo) null, saida);
        });
        assertEquals("Veículo nulo", excecao.getMessage());
    }

    @Test
    public void criaTicketComSucessoBuscandoPorPlaca() {
        when(estacionamentoRepo.buscarPorPlaca(placa)).thenReturn(veiculo);

        TicketCheckout ticket = gerenciador.criaTicket(placa, saida);

        assertNotNull(ticket);
        assertEquals(veiculo, ticket.getVeiculo());
        assertEquals(saida, ticket.getMomentoSaida());
        verify(estacionamentoRepo, times(1)).buscarPorPlaca(placa);
    }

    @Test
    public void deveLancarExcecaoCriandoTicketComPlacaNula() {
        // Garante que lance a exceção com a mensagem correta
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> {
            gerenciador.criaTicket((Placa) null, saida);
        });
        assertEquals("Placa nula", excecao.getMessage());
    }

    @Test
    public void deveLancarExcecaoCriandoTicketSeVeiculoNaoEncontrado() {
        when(estacionamentoRepo.buscarPorPlaca(placa)).thenReturn(null);

        // Garante que lance a exceção com a mensagem correta
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> {
            gerenciador.criaTicket(placa, saida);
        });
        assertEquals("Veículo não encontrado no estacionamento", excecao.getMessage());
    }

    @Test
    public void registraSaidaComSucesso() {
        when(estacionamentoRepo.buscarPorPlaca(placa)).thenReturn(veiculo);

        assertDoesNotThrow(() -> {
            gerenciador.registrarSaida(placa, saida);
        });

        // Verifica se o ticket foi inserido no histórico
        verify(historicoRepo, times(1)).registrarTicket(any(TicketCheckout.class));
        
        // Verifica se o veículo foi removido do estacionamento
        verify(estacionamentoRepo, times(1)).removerVeiculo(placa);
    }

    @Test
    public void deveLancarExcecaoRegistrandoSaidaComPlacaNula() {
        // Garante que lance a exceção com a mensagem correta
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> {
            gerenciador.registrarSaida(null, saida);
        });
        assertEquals("Placa nula", excecao.getMessage());
    }

    @Test
    public void deveLancarExcecaoRegistrandoSaidaSeVeiculoNaoEncontrado() {
        when(estacionamentoRepo.buscarPorPlaca(placa)).thenReturn(null);

        // Garante que lance a exceção com a mensagem correta
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> {
            gerenciador.registrarSaida(placa, saida);
        });
        assertEquals("Veículo não encontrado no estacionamento.", excecao.getMessage());

        // Garante que nenhuma alteração foi persistida se o carro não existia
        verify(historicoRepo, never()).registrarTicket(any(TicketCheckout.class));
        verify(estacionamentoRepo, never()).removerVeiculo(any(Placa.class));
    }
}
