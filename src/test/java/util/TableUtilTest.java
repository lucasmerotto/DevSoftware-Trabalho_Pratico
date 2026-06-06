package util;

import br.edu.ufrgs.util.TableUtil;
import tech.tablesaw.api.StringColumn;
import tech.tablesaw.api.Table;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.ServletOutputStream;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class TableUtilTest {

    private Table tabelaTeste;
    private HttpServletResponse responseMock;
    private ByteArrayOutputStream outputStreamSimulado;

    @BeforeEach
    void setUp() throws IOException {
        tabelaTeste = Table.create("Tabela Teste");
        StringColumn coluna = StringColumn.create("coluna1");
        coluna.append("dados_teste");
        tabelaTeste.addColumns(coluna);

        responseMock = mock(HttpServletResponse.class);
        outputStreamSimulado = new ByteArrayOutputStream();

        // criando uma classe anônima direto aqui dentro para o arquivo ficar limpo
        ServletOutputStream servletOutputAnonimo = new ServletOutputStream() {
            @Override
            public void write(int b) throws IOException {
                outputStreamSimulado.write(b);
            }
            @Override
            public boolean isReady() { return true; }
            @Override
            public void setWriteListener(jakarta.servlet.WriteListener writeListener) {}
        };

        when(responseMock.getOutputStream()).thenReturn(servletOutputAnonimo);
    }

    @Test
    void testExportarParaCsvComSucesso() throws IOException {
        TableUtil.exportarParaCsv(tabelaTeste, responseMock);

        verify(responseMock).setContentType("text/csv");
        verify(responseMock).setCharacterEncoding("UTF-8");
        verify(responseMock).setHeader("Content-Disposition", "attachment; filename=\"historico_estacionamento.csv\"");

        String csvGerado = outputStreamSimulado.toString();
        assertNotNull(csvGerado);
        assertTrue(csvGerado.contains("coluna1"));
        assertTrue(csvGerado.contains("dados_teste"));
    }

    @Test
    void testExportarParaCsvQuandoOcorreErroDeEscrita() throws IOException {
        // força o mock do servlet a disparar uma exceção de disco para testar o bloco 'catch'
        when(responseMock.getOutputStream()).thenThrow(new IOException("Erro simulado de conexao"));

        // executa o método. Ele não vai travar o teste porque o catch original engole o erro.
        TableUtil.exportarParaCsv(tabelaTeste, responseMock);

        // verifica se pelo menos as configurações iniciais de cabeçalho foram feitas
        verify(responseMock).setContentType("text/csv");
    }

    @Test
    void testConstrutorInstanciacao() {
        // teste para cobrir o construtor padrão invisível
        TableUtil util = new TableUtil();
        assertNotNull(util);
    }
}