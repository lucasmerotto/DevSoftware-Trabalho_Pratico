import br.edu.ufrgs.data.layer.EstacionamentoRepository;
import br.edu.ufrgs.model.Placa;
import br.edu.ufrgs.model.TipoVeiculo;
import br.edu.ufrgs.model.Veiculo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class EstacionamentoRepositoryTest {

    private EstacionamentoRepository repositorio;
    private Veiculo veiculoTeste;
    private Placa placaTeste;

    @BeforeEach
    void setUp() {
        // limpa o estacionamento antes de cada teste (precisa pq é um singleton e a memoria é uma só)
        // e também já cria umas variáveis comuns para serem utilizadas em todas funções

        repositorio = EstacionamentoRepository.getInstancia();
        repositorio.limparEstacionamento();

        placaTeste = new Placa("ABC-1234");
        veiculoTeste = new Veiculo(
                placaTeste,
                TipoVeiculo.CARRO,
                LocalDateTime.now(),
                "Veiculo de teste"
        );
    }
    // testes triviais de sucesso
    @Test
    void testRegistrarEntradaComSucesso() {
        repositorio.registrarEntrada(veiculoTeste);

        assertEquals(1, repositorio.getNumeroVeiculos());
        assertTrue(repositorio.existeVeiculo(placaTeste));
    }

    @Test
    void testBuscarPorPlacaComSucesso() {
        repositorio.registrarEntrada(veiculoTeste);

        Veiculo encontrado = repositorio.buscarPorPlaca(placaTeste);

        assertNotNull(encontrado);
        assertEquals("ABC-1234", encontrado.getTextoPlaca());
    }

    @Test
    void testRemoverVeiculoComSucesso() {
        repositorio.registrarEntrada(veiculoTeste);

        Veiculo removido = repositorio.removerVeiculo(placaTeste);

        assertNotNull(removido);
        assertEquals(0, repositorio.getNumeroVeiculos());
        assertFalse(repositorio.existeVeiculo(placaTeste));
    }

    // testes de parâmetros null ou que não existem

    @Test
    void testRegistrarEntradaComVeiculoNull() {
        repositorio.registrarEntrada(null);
        assertEquals(0, repositorio.getNumeroVeiculos(), "Não deve registrar um veículo nulo.");
    }

    @Test
    void testRegistrarEntradaComPlacaNull() {
        // Veiculo sem placa
        Veiculo veiculoInvalido = new Veiculo(null, TipoVeiculo.MOTO, LocalDateTime.now(), "Sem placa");

        repositorio.registrarEntrada(veiculoInvalido);

        assertEquals(0, repositorio.getNumeroVeiculos(), "Não deve registrar quando a placa é nula");
    }

    @Test
    void testBuscarPorPlacaInexistente() {
        Placa placaFantasma = new Placa("XYZ-9999");
        Veiculo encontrado = repositorio.buscarPorPlaca(placaFantasma);

        assertNull(encontrado); // Não pode encontrar ninguém
    }

    @Test
    void testBuscarPorPlacaNull() {
        Veiculo encontrado = repositorio.buscarPorPlaca(null);
        assertNull(encontrado); // Não pode encontrar ninguém
    }

    @Test
    void testRemoverVeiculoInexistente() {
        Placa placaFantasma = new Placa("XYZ-9999");
        Veiculo removido = repositorio.removerVeiculo(placaFantasma);

        assertNull(removido); //Porque não removeu nenhum veículo
        assertEquals(0, repositorio.getNumeroVeiculos()); // Patio não muda
    }

    @Test
    void testRemoverVeiculoNull() {
        Veiculo removido = repositorio.removerVeiculo(null);
        assertNull(removido); // Não pode remover ninguém
    }

    @Test
    void testCarregarEstacionamentoComTabelaNull() {
        repositorio.carregarEstacionamento(null);

        assertEquals(0, repositorio.getNumeroVeiculos());
    }


}