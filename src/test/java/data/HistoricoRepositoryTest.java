package data;

import br.edu.ufrgs.data.HistoricoRepository;
import br.edu.ufrgs.model.*;

import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDateTime;

import tech.tablesaw.api.Table;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;


public class HistoricoRepositoryTest {
    private HistoricoRepository repositorio;
    private TicketCheckout ticketTeste;
    private Veiculo veiculoTeste;
    private Placa placaTeste;
    LocalDateTime agora = LocalDateTime.now().withNano(0); //estava dando erro nos testes, pois o tablesaw guarda até .000, não mais do que isso 

    @BeforeEach
    void setUp(){
        //arrange

        //deve limpar o historico sempre, pra começar com zero tickets -> deve fazer o teste de limpar antes?
        repositorio = HistoricoRepository.getInstancia();
        repositorio.limparHistorico();

        placaTeste = new Placa("ABC-1234");
        veiculoTeste = new Veiculo(placaTeste, TipoVeiculo.CARRO, agora.minusMinutes(30), "Veiculo de teste");
        ticketTeste = new TicketCheckout(agora, veiculoTeste);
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
    @Test
    void testTicketParaTableComSucesso(){
        //arrange
        repositorio.registrarTicket(ticketTeste);

        //act
        Table tabela = repositorio.ticketParaTable();

        //assert
        //gerou tabela não nula?
        assertNotNull(tabela, "Não deveria gerar tabela nula");

        //gerou tabela com 5 colunas?
        assertEquals(5, tabela.columnCount(), "A tabela deveria ter 5 colunas");

        //gerou tabela com 1 linha?
        assertEquals(1, tabela.rowCount(), "A tabela deveria ter uma linha");

        //os valores de cada coluna da primeira linha estão certos?
        //valor da coluna "placa" na linha 0
        String placaNaTabela = tabela.stringColumn("placa").get(0);
        assertEquals("ABC-1234", placaNaTabela, "A placa na tabela deveria ser ABC-1234.");

        //valor da coluna "entrada" na linha 0
        LocalDateTime entradaNaTabela = tabela.dateTimeColumn("entrada").get(0);
        assertEquals(agora.minusMinutes(30), entradaNaTabela, "A entrada deveria ser o momento de entrada");
    
        //valor da coluna "saida" na linha 0
        LocalDateTime saidaNaTabela = tabela.dateTimeColumn("saida").get(0);
        assertEquals(agora, saidaNaTabela);

        //duração em minutos na linha 0
        long duracaoNaTabela = tabela.longColumn("duracao_minutos").get(0);
        assertEquals(30, duracaoNaTabela, "A duração na tabela deveria ser de 30 minutos.");

        //valor da coluna "valor_pago" na linha 0
        double valorNaTabela = tabela.doubleColumn("valor_pago").get(0);
        assertEquals(10.0, valorNaTabela, 0.001, "O valor pago na tabela deveria ser 10.0.");
    }
}
