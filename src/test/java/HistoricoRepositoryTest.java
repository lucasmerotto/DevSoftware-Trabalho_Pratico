import br.edu.ufrgs.data.HistoricoRepository;
import br.edu.ufrgs.model.*;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;


public class HistoricoRepositoryTest {
    private HistoricoRepository repositorio;
    private TicketCheckout ticketTeste;
    private Veiculo veiculoTeste;
    private Placa placaTeste;

    @BeforeEach
    void setUp(){
        //arrange

        //deve limpar o historico sempre, pra começar com zero tickets -> deve fazer o teste de limpar antes?
        repositorio = HistoricoRepository.getInstancia();
        repositorio.limparHistorico();

        placaTeste = new Placa("ABC-1234");
        veiculoTeste = new Veiculo(placaTeste, "CARRO", null, "Veiculo de teste");
        ticketTeste = new TicketCheckout(LocalDateTime.now(), 30, 20, veiculoTeste);
    }

    //testar o getSize
    @Test
    void testGetSizeComNenhumTicket(){
        assertEquals(0, repositorio.getSize());
    }

    //fazer teste de registrar ticket:
    //testar se o ticket é adicionado na lista
    @Test
    void testRegistrarTicketComSucesso(){
        //act
        repositorio.registrarTicket(ticketTeste);
        //assert
        assertEquals(1, repositorio.getSize());
    }

    //testar se tentarem adicionar um ticket null/não ticket?


    //fazer teste de limpar historico:
    //testar se fica zerado (sem nenhum ticket)
    @Test
    void testLimparHistoricoComSucesso(){
        //act
        repositorio.registrarTicket(ticketTeste);
        repositorio.limparHistorico();

        //assert
        assertEquals(0, repositorio.getSize());
    }

    //fazer teste de ticket para table:
    //testar se gera uma tabela com todas as colunas
    //testar o que acontece se o historico esta vazio e pede pra gerar tabela -> gera tabela vazia?
    //testar o que acontece se tenta gerar tabela com outra coisa
}
