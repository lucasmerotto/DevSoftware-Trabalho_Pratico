package br.edu.ufrgs.controller;

import br.edu.ufrgs.data.EstacionamentoRepository;
import br.edu.ufrgs.data.HistoricoRepository;
import br.edu.ufrgs.logic.GerenciadorTicket;
import br.edu.ufrgs.model.Placa;
import br.edu.ufrgs.model.Veiculo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@WebServlet("/saida-veiculo") 
public class SaidaVeiculoServlet extends HttpServlet {

    private GerenciadorTicket gerenciadorTicket;

    @Override
    public void init() throws ServletException {
        // inicializa as dependências pegando as instâncias dos repositórios Singletons
        EstacionamentoRepository estacionamentoRepo = EstacionamentoRepository.getInstancia();
        HistoricoRepository historicoRepo = HistoricoRepository.getInstancia();
        
        // instancia a classe da logic
        this.gerenciadorTicket = new GerenciadorTicket(estacionamentoRepo, historicoRepo);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // pega o que foi enviado do formulario
        String placaTexto = request.getParameter("placaSaida");
        String horaSaidaTexto = request.getParameter("horaSaida");

        try {
            // valida se a placa foi enviada
            if (placaTexto == null || placaTexto.trim().isEmpty()) {
                throw new IllegalArgumentException("A placa do veículo é obrigatória.");
            }

            Placa placa = new Placa(placaTexto.trim().toUpperCase());

            // trata horario de saída
            LocalDateTime horarioSaidaFinal;

            if (horaSaidaTexto == null || horaSaidaTexto.trim().isEmpty()) {
                // se não preencheu a hora no formulário, usa o exato momento atual
                horarioSaidaFinal = LocalDateTime.now();
            } else {
                // se preencheu, combina a data de hoje com o horário digitado pelo usuário
                LocalTime horaDigitada = LocalTime.parse(horaSaidaTexto);
                horarioSaidaFinal = LocalDateTime.of(LocalDate.now(), horaDigitada);
            }

            gerenciadorTicket.registrarSaida(placa, horarioSaidaFinal);

            // se deu certo, envia mensagem
            request.setAttribute("resultado", "Saída confirmada com sucesso para o veículo de placa " + placaTexto.toUpperCase() + "!");

        } catch (IllegalArgumentException e) {
            // erros de validação de negócio (ex: veículo não encontrado no pátio)
            request.setAttribute("resultado", "Erro: " + e.getMessage());
        } catch (Exception e) {
            // qualquer outro erro inesperado do sistema (ex: falha de parse de data)
            request.setAttribute("resultado", "Erro inesperado ao registrar saída: " + e.getMessage());
        }

        // atualiza os dados do pátio na tela
        List<Veiculo> veiculosAtualizados = EstacionamentoRepository.getInstancia().listarVeiculos();
        
        int totalOcupados = veiculosAtualizados.size();
        double capacidadeMax = EstacionamentoRepository.getInstancia().getCapacidade();
        double percentualOcupacao = (totalOcupados / capacidadeMax) * 100;

        // Injeta os atributos que os cards do JSP precisam para renderizar o painel e os gráficos
        request.setAttribute("lista_veiculos", veiculosAtualizados); 
        request.setAttribute("ocupados", totalOcupados);
        request.setAttribute("percentual", percentualOcupacao);

        // redireciona de volta para a página principal mantendo os atributos do escopo da requisição
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
}