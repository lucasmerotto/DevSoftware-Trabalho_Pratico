package controller;

import br.edu.ufrgs.controller.UploadArquivoServlet;
import br.edu.ufrgs.data.EstacionamentoRepository;
import br.edu.ufrgs.model.Placa;
import br.edu.ufrgs.model.TipoVeiculo;
import br.edu.ufrgs.model.Veiculo;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

public class UploadArquivoServletTest {
    private UploadArquivoServlet servlet;
    private EstacionamentoRepository repo = EstacionamentoRepository.getInstancia();

    private HttpServletRequest requestMock;
    private HttpServletResponse responseMock;
    private RequestDispatcher dispatcherMock;

    @BeforeEach
    void setUp() {
        servlet = new UploadArquivoServlet();
        // Mocks
        requestMock = mock(HttpServletRequest.class);
        responseMock = mock(HttpServletResponse.class);
        dispatcherMock = mock(RequestDispatcher.class);
        // Para não atrapalhar outros testes
        EstacionamentoRepository.getInstancia().limparEstacionamento();
    }

    @Test
    void deveProcessarUploadComSucesso() throws Exception {

        // Preparação de um Csv falso para mandar para a requisição
        String csvFalso = "placa,tipo,descricao,entrada\n" +
                "ABC-1234,CARRO,Fusca Azul,2026-03-23T14:00:00";
        InputStream streamDoArquivo = new ByteArrayInputStream(csvFalso.getBytes(StandardCharsets.UTF_8));
        Part arquivoMock = mock(Part.class);
        when(requestMock.getPart("arquivoCsv")).thenReturn(arquivoMock);
        when(arquivoMock.getInputStream()).thenReturn(streamDoArquivo);
        when(requestMock.getRequestDispatcher("/index.jsp")).thenReturn(dispatcherMock);
        // Ajuste no arquivo falso pra ele passar da validação do Servlet
        when(arquivoMock.getSubmittedFileName()).thenReturn("dados_estacionamento.csv");
        when(arquivoMock.getSize()).thenReturn(1024L); // Para fingir que tem algo dentro

        // Act
        servlet.doPost(requestMock, responseMock);

        // Verifica se o Servlet mandou a mensagem de sucesso e os dados foram carregados no estacionamento
        verify(requestMock).setAttribute(eq("mensagemSucesso"), anyString());
        verify(dispatcherMock).forward(requestMock, responseMock);

        assertEquals(1, repo.getNumeroVeiculos(), "O repositório deve ter exatamente 1 veículo.");
        Veiculo veiculoSalvo = repo.buscarPorPlaca(new Placa("ABC-1234"));
        assertNotNull(veiculoSalvo, "O veículo com a placa ABC-1234 deveria ter sido salvo.");
        assertEquals("Fusca Azul", veiculoSalvo.getDescricao());
        assertEquals(TipoVeiculo.CARRO, veiculoSalvo.getTipoVeiculo());
    }

    @Test
    void deveTratarErroQuandoNenhumArquivoForEnviado() throws Exception {
        // Prepara um Mock de um arquivo nulo
        when(requestMock.getPart("arquivoCsv")).thenReturn(null);
        when(requestMock.getRequestDispatcher("/index.jsp")).thenReturn(dispatcherMock);

        // Act
        servlet.doPost(requestMock, responseMock);

        // Verifica se mandou uma mensagem de erro e que o estacionamento continua vazio
        verify(requestMock).setAttribute(eq("mensagemErro"), anyString());
        verify(dispatcherMock).forward(requestMock, responseMock);
        assertEquals(0, repo.getNumeroVeiculos(), "O estacionamento deve estar vazio.");
    }
}
