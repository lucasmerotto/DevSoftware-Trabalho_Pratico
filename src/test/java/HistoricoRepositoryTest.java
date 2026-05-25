import br.edu.ufrgs.data.HistoricoRepository;
import br.edu.ufrgs.model.*;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;


public class HistoricoRepositoryTest {
    private HistoricoRepository repositorio;
    private TicketCheckout ticketTeste;
    private Veiculo veiculoTeste;
    private Placa placaTeste;


    @BeforeEach
    void setUp(){
        placaTeste = new Placa("ABC-1234")
        veiculoTeste = new Veiculo(placaTeste, "CARRO", null, null)
        ticketTeste = new TicketCheckout(null, 0, 0, null)
    }

    //fazer teste de registrar ticket:
    //testar se o ticket é adicionado na lista
    //testar se tentarem adicionar um ticket null/não ticket

    @Test
    void testRegistrarTicketComSucesso(){
        repositorio.registrarTicket(ticketTeste);
    }

    //fazer teste de ticket para table:
    //testar se gera uma tabela com todas as colunas
    //testar o que acontece se o historico esta vazio e pede pra gerar tabela -> gera tabela vazia?
    //testar o que acontece se tenta gerar tabela com outra coisa

    //fazer teste de limpar historico:
    //testar se fica zerado (sem nenhum ticket)
}
