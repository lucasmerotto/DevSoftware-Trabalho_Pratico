package util;

import br.edu.ufrgs.util.CsvUtil;
import org.junit.jupiter.api.Test;
import tech.tablesaw.api.Table;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

class CsvUtilTest {

    @Test
    void deveConverterInputStreamParaTabelaComSucesso() throws IOException {
        // Preparação de um Csv válido
        String csvFalso = "placa,tipo,descricao,entrada\n" +
                "ABC-1234,CARRO,Fusca Azul,2026-03-23T14:00:00\n" +
                "XYZ-9876,MOTO,Honda CG,2026-03-23T15:30:00";

        InputStream streamCsv = new ByteArrayInputStream(csvFalso.getBytes(StandardCharsets.UTF_8));

        // ACT
        Table tabela = CsvUtil.ArquivoParaTabela(streamCsv);


        // Verificação
        assertNotNull(tabela, "A tabela retornada não deveria ser nula.");
        assertEquals(2, tabela.rowCount(), "A tabela deveria conter 2 linhas de dados.");

        assertTrue(tabela.columnNames().contains("placa"), "A coluna 'placa' deve existir.");
        assertTrue(tabela.columnNames().contains("tipo"), "A coluna 'tipo' deve existir.");

        assertEquals("ABC-1234", tabela.stringColumn("placa").get(0));
        assertEquals("XYZ-9876", tabela.stringColumn("placa").get(1));
    }

    @Test
    void deveLancarExcecaoQuandoInputStreamForNulo() {

        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> {
            CsvUtil.ArquivoParaTabela(null);
        });

        // Verifica se o erro é por causa da entrada nula
        assertTrue(excecao.getMessage().contains("não pode ser nulo"));
    }

    @Test
    void deveLidaraComCsvVazio() throws IOException {
        // Simula um CSV que só tem o cabeçalho
        String csvVazio = "placa,tipo,descricao,entrada\n";
        InputStream streamCsv = new ByteArrayInputStream(csvVazio.getBytes(StandardCharsets.UTF_8));

        // Act
        Table tabela = CsvUtil.ArquivoParaTabela(streamCsv);

        // Verifica se a tabela existe mas está vazia
        assertNotNull(tabela);
        assertEquals(0, tabela.rowCount(), "A tabela deveria estar vazia.");
    }
}