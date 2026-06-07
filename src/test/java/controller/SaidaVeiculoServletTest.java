package controller; // Alinhe com o nome da sua pasta de pacotes (ex: controller ou util)

import br.edu.ufrgs.controller.SaidaVeiculoServlet;
import br.edu.ufrgs.data.EstacionamentoRepository;
import br.edu.ufrgs.model.Placa;
import br.edu.ufrgs.model.TipoVeiculo;
import br.edu.ufrgs.model.Veiculo;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

public class SaidaVeiculoServletTest {

    private SaidaVeiculoServlet servlet;
    private HttpServletRequest requestMock;
    private HttpServletResponse responseMock;
    private RequestDispatcher dispatcherMock;
    private EstacionamentoRepository repositorio;

    @BeforeEach
    void setUp() throws Exception {
        servlet = new SaidaVeiculoServlet();
        servlet.init(); 

        requestMock = mock(HttpServletRequest.class);
        responseMock = mock(HttpServletResponse.class);
        dispatcherMock = mock(RequestDispatcher.class);

        when(requestMock.getRequestDispatcher("index.jsp")).thenReturn(dispatcherMock);

        repositorio = EstacionamentoRepository.getInstancia();
        repositorio.listarVeiculos().clear(); 
    }

    // teste com placa válida e horário em branco
    @Test
    void testRegistrarSaidaComSucesso() throws Exception {
        Placa placa = new Placa("IJK-5678");
        Veiculo veiculo = new Veiculo(placa, TipoVeiculo.CARRO, LocalDateTime.now(), "Carro Teste");
        repositorio.registrarEntrada(veiculo); 

        when(requestMock.getParameter("placaSaida")).thenReturn("IJK-5678");
        when(requestMock.getParameter("horaSaida")).thenReturn(""); 
        when(requestMock.getMethod()).thenReturn("POST");

        servlet.service(requestMock, responseMock);

        verify(requestMock).setAttribute(eq("resultado"), argThat(m -> m != null && !((String) m).contains("Erro")));
        verify(dispatcherMock).forward(requestMock, responseMock);
    }

    // teste com hora digitada
    @Test
    void testRegistrarSaidaComHorarioManual() throws Exception {
        Placa placa = new Placa("XYZ-9999");
        java.time.LocalDateTime entradaNoPassado = java.time.LocalDateTime.of(
            java.time.LocalDate.now(), 
            java.time.LocalTime.of(10, 0)
        );
        Veiculo veiculo = new Veiculo(placa, TipoVeiculo.CARRO, entradaNoPassado, "Carro Teste");
        repositorio.registrarEntrada(veiculo); 

        when(requestMock.getParameter("placaSaida")).thenReturn("XYZ-9999");
        // Passa um horário válido para forçar a execução das linhas do bloco else
        when(requestMock.getParameter("horaSaida")).thenReturn("15:30"); 
        when(requestMock.getMethod()).thenReturn("POST");

        servlet.service(requestMock, responseMock);

        verify(requestMock).setAttribute(eq("resultado"), argThat(m -> m != null && !((String) m).contains("Erro")));
        verify(dispatcherMock).forward(requestMock, responseMock);
    }

    // teste placa vazia e excessão
    @Test
    void testRegistrarSaidaComPlacaVaziaDisparaException() throws Exception {
        // Envia parâmetros em branco para forçar o primeiro IF a lançar a exceção
        when(requestMock.getParameter("placaSaida")).thenReturn("");
        when(requestMock.getParameter("horaSaida")).thenReturn("");
        when(requestMock.getMethod()).thenReturn("POST");

        servlet.service(requestMock, responseMock);

        // verifica se caiu no catch capturando a mensagem de erro esperada
        verify(requestMock).setAttribute(eq("resultado"), argThat(m -> m != null && ((String) m).contains("Erro: A placa do veículo é obrigatória.")));
        verify(dispatcherMock).forward(requestMock, responseMock);
    }

    // teste que cobre excessão genérica
    @Test
    void testRegistrarSaidaComHorarioInvalidoDisparaCatchGenerico() throws Exception {
        Placa placa = new Placa("ABC-1234");
        Veiculo veiculo = new Veiculo(placa, TipoVeiculo.CARRO, LocalDateTime.now(), "Carro Teste"); 
        repositorio.registrarEntrada(veiculo);

        when(requestMock.getParameter("placaSaida")).thenReturn("ABC-1234");
        // envia um texto que não é um horário para fazer o LocalTime.parse quebrar
        when(requestMock.getParameter("horaSaida")).thenReturn("texto_invalido_que_quebra_o_parse");
        when(requestMock.getMethod()).thenReturn("POST");

        servlet.service(requestMock, responseMock);

        // verifica se caiu no catch genérico de "Erro inesperado"
        verify(requestMock).setAttribute(eq("resultado"), argThat(m -> m != null && ((String) m).contains("Erro inesperado ao registrar saída:")));
        verify(dispatcherMock).forward(requestMock, responseMock);
    }

    // testa placa com valor null
    @Test
    void testRegistrarSaidaComPlacaNula() throws Exception {
        when(requestMock.getParameter("placaSaida")).thenReturn(null); // Força placaTexto == null
        when(requestMock.getParameter("horaSaida")).thenReturn("");
        when(requestMock.getMethod()).thenReturn("POST");

        servlet.service(requestMock, responseMock);

        verify(requestMock).setAttribute(eq("resultado"), argThat(m -> m != null && ((String) m).contains("Erro: A placa do veículo é obrigatória.")));
    }

    // testa horário com valor null
    @Test
    void testRegistrarSaidaComHorarioNulo() throws Exception {
        Placa placa = new Placa("KLL-1122");
        Veiculo veiculo = new Veiculo(placa, TipoVeiculo.CARRO, LocalDateTime.now(), "Carro Teste"); 
        repositorio.registrarEntrada(veiculo); 

        when(requestMock.getParameter("placaSaida")).thenReturn("KLL-1122");
        when(requestMock.getParameter("horaSaida")).thenReturn(null); // Força horaSaidaTexto == null
        when(requestMock.getMethod()).thenReturn("POST");

        servlet.service(requestMock, responseMock);

        verify(requestMock).setAttribute(eq("resultado"), argThat(m -> m != null && !((String) m).contains("Erro")));
    }
}