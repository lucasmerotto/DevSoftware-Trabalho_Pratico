package controller;

import br.edu.ufrgs.controller.ListarHistoricoServlet;
import br.edu.ufrgs.data.HistoricoRepository;
import tech.tablesaw.api.Table;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import static org.mockito.Mockito.*;

public class ListarHistoricoServletTest {

    private ListarHistoricoServlet servlet;
    private HttpServletRequest requestMock;
    private HttpServletResponse responseMock;
    private HistoricoRepository historicoRepoMock;

    @BeforeEach
    void setUp() {
        servlet = new ListarHistoricoServlet();
        requestMock = mock(HttpServletRequest.class);
        responseMock = mock(HttpServletResponse.class);
        
        // criando um mock para o repositório de histórico
        historicoRepoMock = mock(HistoricoRepository.class);
    }

    @Test
    void testDoGetComSucesso() throws Exception {
        Table tabelaFicticia = Table.create("Historico Teste");

        // definindo que o mock do repositório deve devolver a tabela fictícia
        when(historicoRepoMock.ticketParaTable()).thenReturn(tabelaFicticia);

        when(requestMock.getMethod()).thenReturn("GET");

        // como o método usa um Singleton estático (HistoricoRepository.getInstancia()),
        // é usado o MockedStatic do Mockito (assim que o teste termina, ele limpa o mock para não afetar nos outros testes)
        try (MockedStatic<HistoricoRepository> repoEstatico = mockStatic(HistoricoRepository.class);
             MockedStatic<br.edu.ufrgs.util.TableUtil> tableUtilEstatico = mockStatic(br.edu.ufrgs.util.TableUtil.class)) {
            
            repoEstatico.when(HistoricoRepository::getInstancia).thenReturn(historicoRepoMock);

            // act: executando o método doGet simulado
            servlet.service(requestMock, responseMock);

            // assert: verificando se a TableUtil foi acionada com a tabela certa
            tableUtilEstatico.verify(() -> 
                br.edu.ufrgs.util.TableUtil.exportarParaCsv(tabelaFicticia, responseMock)
            );
        }
    }

    @Test
    void testDoGetDisparaExceptionCaiNoCatch() throws Exception {
        // forçando o repositório a disparar um erro para testar o bloco 'catch'
        when(historicoRepoMock.ticketParaTable()).thenThrow(new RuntimeException("Erro simulado de banco de dados"));

        when(requestMock.getMethod()).thenReturn("GET");

        try (MockedStatic<HistoricoRepository> repoEstatico = mockStatic(HistoricoRepository.class)) {
            repoEstatico.when(HistoricoRepository::getInstancia).thenReturn(historicoRepoMock);

            // act: executando a requisição
            servlet.service(requestMock, responseMock);

            // assert: verificando se o servlet tratou o erro devolvendo o status HTTP 500 (Internal Server Error)
            verify(responseMock).sendError(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR, 
                "Erro ao gerar o arquivo de histórico."
            );
        }
    }

    @Test
    void testDoPostRedirecionaParaDoGet() throws Exception {
        Table tabelaFicticia = Table.create("Historico Teste");
        when(historicoRepoMock.ticketParaTable()).thenReturn(tabelaFicticia);
        
        // configurando o mock do request para dizer explicitamente que é um método "POST"
        when(requestMock.getMethod()).thenReturn("POST");

        try (MockedStatic<HistoricoRepository> repoEstatico = mockStatic(HistoricoRepository.class);
             MockedStatic<br.edu.ufrgs.util.TableUtil> tableUtilEstatico = mockStatic(br.edu.ufrgs.util.TableUtil.class)) {
            
            repoEstatico.when(HistoricoRepository::getInstancia).thenReturn(historicoRepoMock);

            // act: executando o service rodando como POST
            servlet.service(requestMock, responseMock);

            // assert: garantindo que mesmo vindo por POST, ele caiu na lógica do CSV do doGet
            tableUtilEstatico.verify(() -> 
                br.edu.ufrgs.util.TableUtil.exportarParaCsv(tabelaFicticia, responseMock)
            );
        }
    }
}
