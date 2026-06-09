package data;
import br.edu.ufrgs.data.EstacionamentoRepository;
import br.edu.ufrgs.model.Placa;
import br.edu.ufrgs.model.TipoVeiculo;
import br.edu.ufrgs.model.Veiculo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tech.tablesaw.api.DateTimeColumn;
import tech.tablesaw.api.StringColumn;
import tech.tablesaw.api.Table;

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
        // Act
        repositorio.registrarEntrada(veiculoTeste);

        assertEquals(1, repositorio.getNumeroVeiculos());
        assertTrue(repositorio.existeVeiculo(placaTeste));
    }

    @Test
    void testBuscarPorPlacaComSucesso() {
        repositorio.registrarEntrada(veiculoTeste);
        //Act
        Veiculo encontrado = repositorio.buscarPorPlaca(placaTeste);

        assertNotNull(encontrado);
        assertEquals("ABC-1234", encontrado.getTextoPlaca());
    }

    @Test
    void testRemoverVeiculoComSucesso() {
        repositorio.registrarEntrada(veiculoTeste);
        // Act
        Veiculo removido = repositorio.removerVeiculo(placaTeste);

        assertNotNull(removido);
        assertEquals(0, repositorio.getNumeroVeiculos());
        assertFalse(repositorio.existeVeiculo(placaTeste));
    }

    // testes de parâmetros null ou que não existem

    @Test
    void testRegistrarEntradaComVeiculoNull() {
        // Act
        repositorio.registrarEntrada(null);
        assertEquals(0, repositorio.getNumeroVeiculos(), "Não deve registrar um veículo nulo.");
    }

    @Test
    void testRegistrarEntradaComPlacaNull() {
        // Veiculo sem placa
        Veiculo veiculoInvalido = new Veiculo(null, TipoVeiculo.MOTO, LocalDateTime.now(), "Sem placa");
        // Act
        repositorio.registrarEntrada(veiculoInvalido);

        assertEquals(0, repositorio.getNumeroVeiculos(), "Não deve registrar quando a placa é nula");
    }
    @Test
    void testRegistrarEntradaComPlacaRepetida() {
        // Veiculo sem placa
        Veiculo carroOriginal = new Veiculo(new Placa("ABC-1234"), TipoVeiculo.CARRO, LocalDateTime.now(), "");
        Veiculo carroPlacaRepetida = new Veiculo(new Placa("ABC-1234"), TipoVeiculo.MOTO, LocalDateTime.now(), "");
        // Act
        repositorio.registrarEntrada(carroOriginal);
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> {
            repositorio.registrarEntrada(carroPlacaRepetida);
        });
        assertEquals(1, repositorio.getNumeroVeiculos(), "O tamanho do mapa deve continuar sendo 1.");
    }

    @Test
    void testBuscarPorPlacaInexistente() {
        Placa placaFantasma = new Placa("XYZ-9999");
        //Act
        Veiculo encontrado = repositorio.buscarPorPlaca(placaFantasma);

        assertNull(encontrado); // Não pode encontrar ninguém
    }

    @Test
    void testBuscarPorPlacaNull() {
        // Act
        Veiculo encontrado = repositorio.buscarPorPlaca(null);
        assertNull(encontrado); // Não pode encontrar ninguém
    }

    @Test
    void testRemoverVeiculoInexistente() {
        Placa placaFantasma = new Placa("XYZ-9999");
        // Act
        Veiculo removido = repositorio.removerVeiculo(placaFantasma);

        assertNull(removido); //Porque não removeu nenhum veículo
        assertEquals(0, repositorio.getNumeroVeiculos()); // Patio não muda
    }

    @Test
    void testRemoverVeiculoNull() {
        // Act
        Veiculo removido = repositorio.removerVeiculo(null);
        assertNull(removido); // Não pode remover ninguém
    }


    @Test
    void testCarregarEstacionamentoComSucesso() {
        Table tabelaValida = Table.create("Dados Validos").addColumns(
                StringColumn.create("placa", "ABC-2222", "XYZ-9876"),
                StringColumn.create("tipo", "CARRO", "MOTO"),
                StringColumn.create("descricao", "Fusquinha", "Bicicleta"),
                DateTimeColumn.create("entrada",
                        LocalDateTime.of(2026, 3, 23, 14, 0),
                        LocalDateTime.of(2026, 3, 23, 15, 30))
        );

        // Act
        repositorio.carregarEstacionamento(tabelaValida);

        Placa placaSucesso = new Placa("ABC-2222");
        Veiculo carro = repositorio.buscarPorPlaca(placaSucesso);
        assertEquals(2, repositorio.getNumeroVeiculos(), "O repositório deveria conter exatamente 2 veículos.");
        assertNotNull(carro);
        assertEquals(TipoVeiculo.CARRO, carro.getTipoVeiculo());
        assertEquals("Fusquinha", carro.getDescricao());
    }

    @Test
    void testExcecaoQuandoUltrapassarCapacidadeMaxima() {

        StringColumn placas = StringColumn.create("placa");
        StringColumn tipos = StringColumn.create("tipo");
        StringColumn descricoes = StringColumn.create("descricao");
        DateTimeColumn entradas = DateTimeColumn.create("entrada");

        for (int i = 0; i < repositorio.getCapacidade() + 1; i++) {
            String numeroPlaca = String.format("%04d", i);
            placas.append("AAA-" + numeroPlaca);
            tipos.append("CARRO");
            descricoes.append("Carro " + i);
            entradas.append(LocalDateTime.now());
        }

        Table tabelaEstourada = Table.create("Tabela Cheia").addColumns(placas, tipos, descricoes, entradas);

        RuntimeException excecao = assertThrows(RuntimeException.class, () -> {
            repositorio.carregarEstacionamento(tabelaEstourada);
        });

        // Testar pra ver se o erro que deu foi de fato o erro de capacidade e não outro
        assertTrue(excecao.getMessage().contains("capacidade máxima"),
                "O erro deve ser sobre a capacidade.");

        // Garantir que o estacionamento não mudou
        assertEquals(0, repositorio.getNumeroVeiculos(), "Estacionamento deve continuar vazio pois o upload foi abortado.");
    }

    @Test
    void testLancarExcecaoComTabelaNula() {
         assertThrows(IllegalArgumentException.class, () -> {
            repositorio.carregarEstacionamento(null);
        });
    }
}

