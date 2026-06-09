package controller;

import br.edu.ufrgs.controller.EntradaVeiculoServlet;
import br.edu.ufrgs.data.EstacionamentoRepository;
import br.edu.ufrgs.model.Placa;
import br.edu.ufrgs.model.TipoVeiculo;
import br.edu.ufrgs.model.Veiculo;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import java.util.List;

//placa texto, tipo veiculo texto, descricao; 
//input --> request
//resposta --> response
//troca de pagina --> dispatcher

import java.time.LocalDateTime;

public class EntradaVeiculoServletTest {
    
    private EntradaVeiculoServlet servlet;
    private HttpServletRequest requestMock;
    private HttpServletResponse responseMock;
    private RequestDispatcher dispatcherMock;
    private EstacionamentoRepository repositorio;

    @BeforeEach
    void setUp() throws Exception{

        servlet = new EntradaVeiculoServlet();
        servlet.init();

        requestMock = mock(HttpServletRequest.class);
        responseMock = mock(HttpServletResponse.class);
        dispatcherMock = mock(RequestDispatcher.class);

        when(requestMock.getRequestDispatcher("index.jsp")).thenReturn(dispatcherMock);

        repositorio = EstacionamentoRepository.getInstancia();
        repositorio.limparEstacionamento();
    }

    @Test

    void EntradaValida() throws Exception{
        
        String placaTexto = "ABC-1234";
        String tipoVeiculoTexto = "Carro";
        String descricao = "Corolla Prata";
        String horaEntradaTexto = "13:30";
        String dataEntradaTexto = "2026-07-01";


        when(requestMock.getParameter("placa")).thenReturn(placaTexto);
        when(requestMock.getParameter("tipo")).thenReturn(tipoVeiculoTexto);
        when(requestMock.getParameter("descricao")).thenReturn(descricao);
        when(requestMock.getParameter("dataEntrada")).thenReturn(dataEntradaTexto);
        when(requestMock.getParameter("horaEntrada")).thenReturn(horaEntradaTexto);
        when(requestMock.getMethod()).thenReturn("POST");

        servlet.service(requestMock, responseMock);

        //verificando a mensagem & o se o forward foi chamado
        verify(requestMock).setAttribute("resultado", "Entrada registrada com sucesso para o veículo de placa ABC-1234!");
        verify(dispatcherMock).forward(requestMock, responseMock);

        //assegurando que so um veiculo entrou
        assertEquals(1, repositorio.listarVeiculos().size()); 
    }

    @Test
    void PlacaVazia() throws Exception{

        String placaTexto = "";
        String tipoVeiculoTexto = "Moto";
        String descricao = "Falcon Preta";
        String horaEntradaTexto = "15:30";
        String dataEntradaTexto = "2026-07-05";

        when(requestMock.getParameter("placa")).thenReturn(placaTexto);
        when(requestMock.getParameter("tipo")).thenReturn(tipoVeiculoTexto);
        when(requestMock.getParameter("descricao")).thenReturn(descricao);
        when(requestMock.getParameter("dataEntrada")).thenReturn(dataEntradaTexto);
        when(requestMock.getParameter("horaEntrada")).thenReturn(horaEntradaTexto);
        when(requestMock.getMethod()).thenReturn("POST");

        servlet.service(requestMock, responseMock);

        verify(requestMock).setAttribute(eq("resultado"), argThat(obj -> obj.toString().contains("Erro")));
        assertEquals(0, repositorio.listarVeiculos().size()); 

    }

    @Test
    void VeiculoVazio() throws Exception{
        String placaTexto = "IUQ-7821";
        String tipoVeiculoTexto = "";
        String descricao = "Corolla Prata";
        String horaEntradaTexto = "23:30";
        String dataEntradaTexto = "2025-07-01";

        when(requestMock.getParameter("placa")).thenReturn(placaTexto);
        when(requestMock.getParameter("tipo")).thenReturn(tipoVeiculoTexto);
        when(requestMock.getParameter("descricao")).thenReturn(descricao);
        when(requestMock.getParameter("dataEntrada")).thenReturn(dataEntradaTexto);
        when(requestMock.getParameter("horaEntrada")).thenReturn(horaEntradaTexto);
        when(requestMock.getMethod()).thenReturn("POST");

        servlet.service(requestMock, responseMock);

        verify(requestMock).setAttribute(eq("resultado"), argThat(obj -> obj.toString().contains("Erro")));
        assertEquals(0, repositorio.listarVeiculos().size()); 

    }

    @Test
    void TipoInvalido() throws Exception{
        String placaTexto = "IAQ-7321";
        String tipoVeiculoTexto = "Bicicleta";
        String descricao = "Rosa Pink";
        String horaEntradaTexto = "16:30";
        String dataEntradaTexto = "2026-02-01";

        when(requestMock.getParameter("placa")).thenReturn(placaTexto);
        when(requestMock.getParameter("tipo")).thenReturn(tipoVeiculoTexto);
        when(requestMock.getParameter("descricao")).thenReturn(descricao);
        when(requestMock.getParameter("dataEntrada")).thenReturn(dataEntradaTexto);
        when(requestMock.getParameter("horaEntrada")).thenReturn(horaEntradaTexto);
        when(requestMock.getMethod()).thenReturn("POST");

        servlet.service(requestMock, responseMock);

        verify(requestMock).setAttribute(eq("resultado"), argThat(obj -> obj.toString().contains("Erro")));
        assertEquals(0, repositorio.listarVeiculos().size());

    }

    @Test
    void DescricaoVazia() throws Exception{
        String placaTexto = "JAH-8673";
        String tipoVeiculoTexto = "Moto";
        String descricao = "";
        String horaEntradaTexto = "17:30";
        String dataEntradaTexto = "2026-01-01";

        when(requestMock.getParameter("placa")).thenReturn(placaTexto);
        when(requestMock.getParameter("tipo")).thenReturn(tipoVeiculoTexto);
        when(requestMock.getParameter("descricao")).thenReturn(descricao);
        when(requestMock.getParameter("dataEntrada")).thenReturn(dataEntradaTexto);
        when(requestMock.getParameter("horaEntrada")).thenReturn(horaEntradaTexto);

        when(requestMock.getMethod()).thenReturn("POST");
        servlet.service(requestMock, responseMock);

        //verificando a mensagem & o se o forward foi chamado
        verify(requestMock).setAttribute("resultado", "Entrada registrada com sucesso para o veículo de placa JAH-8673!");
        verify(dispatcherMock).forward(requestMock, responseMock);

        //assegurando que so um veiculo entrou
        assertEquals(1, repositorio.listarVeiculos().size()); 
    }

    @Test
    void EstacionamentoCheio() throws Exception {
        int capacidade = repositorio.getCapacidade();
        String placaTexto = "JAA-8673";
        String tipoVeiculoTexto = "Carro";
        String descricao = "Gol Branco";
        String horaEntradaTexto = "17:30";
        String dataEntradaTexto = "2026-01-01";

        // preenche até a capacidade máxima
        for (int i = 0; i < capacidade; i++) {
            repositorio.registrarEntrada(new Veiculo(
                new Placa(String.format("AAA-%04d", i)),
                TipoVeiculo.fromString("Carro"),
                LocalDateTime.now(),
                "Veículo" + i
            ));
        }
        assertEquals(capacidade, repositorio.listarVeiculos().size());

        // tenta inserir além da capacidade
        when(requestMock.getParameter("placa")).thenReturn(placaTexto);
        when(requestMock.getParameter("tipo")).thenReturn(tipoVeiculoTexto);
        when(requestMock.getParameter("descricao")).thenReturn(descricao);
        when(requestMock.getParameter("dataEntrada")).thenReturn(dataEntradaTexto);
        when(requestMock.getParameter("horaEntrada")).thenReturn(horaEntradaTexto);
        when(requestMock.getMethod()).thenReturn("POST");

        servlet.service(requestMock, responseMock);

        verify(requestMock).setAttribute(eq("resultado"), argThat(obj -> obj.toString().contains("Erro")));
        assertEquals(capacidade, repositorio.listarVeiculos().size());
    }

    @Test
    void PlacaDuplicada() throws Exception{

        String placaTexto = "ABC-1234";
        String tipoVeiculoTexto = "Carro";
        String descricao = "Corolla Prata";
        String horaEntradaTexto = "11:30";
        String dataEntradaTexto = "2016-07-01";


        when(requestMock.getParameter("placa")).thenReturn(placaTexto);
        when(requestMock.getParameter("tipo")).thenReturn(tipoVeiculoTexto);
        when(requestMock.getParameter("descricao")).thenReturn(descricao);
        when(requestMock.getParameter("dataEntrada")).thenReturn(dataEntradaTexto);
        when(requestMock.getParameter("horaEntrada")).thenReturn(horaEntradaTexto);
        when(requestMock.getMethod()).thenReturn("POST");
        
        //adiciona a primeira vez --> é pra dar certo
        servlet.service(requestMock, responseMock);
        assertEquals(1, repositorio.listarVeiculos().size());

        //adiciona a segunda vez --> é pra dar erro
        servlet.service(requestMock, responseMock);
    
        verify(requestMock).setAttribute(eq("resultado"), argThat(obj -> obj.toString().contains("Erro")));
        assertEquals(1, repositorio.listarVeiculos().size());

    }

    @Test
    void TesteAtributosOcupacao() throws Exception{
        String placaTexto = "JJH-2135";
        String tipoVeiculoTexto = "Carro";
        String descricao = "HB20 Rosa";
        String horaEntradaTexto = "13:50";
        String dataEntradaTexto = "2026-07-11";

        when(requestMock.getParameter("placa")).thenReturn(placaTexto);
        when(requestMock.getParameter("tipo")).thenReturn(tipoVeiculoTexto);
        when(requestMock.getParameter("descricao")).thenReturn(descricao);
        when(requestMock.getParameter("dataEntrada")).thenReturn(dataEntradaTexto);
        when(requestMock.getParameter("horaEntrada")).thenReturn(horaEntradaTexto);
        when(requestMock.getMethod()).thenReturn("POST");

        servlet.service(requestMock, responseMock);

        verify(requestMock).setAttribute("ocupados", 1);
        verify(requestMock).setAttribute(eq("lista_veiculos"), argThat(obj -> {
            List<?> lista = (List<?>) obj;
            return lista.size() == 1;
        }));
        double percentualEsperado = (1.0/repositorio.getCapacidade()) * 100;
        verify(requestMock).setAttribute("percentual", percentualEsperado);

    }
 

}
