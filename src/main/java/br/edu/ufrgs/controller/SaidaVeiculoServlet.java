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
/**
 * Servlet responsável por registrar a saída de um veículo do estacionamento.
 * 
 * Fluxo:
 * 1) Pega os dados enviados pelo formulário
 * 2) Valida e trata os dados da placa e horário de saída
 * 3) Delega o processamento da saída para o gerenciadorTicket
 * 4) Atualiza os dados exibidos no painel principal
 * 5) Retorna o usuário para a página principal
 * 
 * @author Deborah Ferreira 
 */
@WebServlet("/saida-veiculo") 
public class SaidaVeiculoServlet extends HttpServlet {

    private GerenciadorTicket gerenciadorTicket;

/**
 * Inicializa o servlet e cria as dependências necessárias para o processamento das saídas.
 * 
 * @throws ServletException caso ocorra algum erro na inicialização do servlet
 */
    @Override
    public void init() throws ServletException {
        // inicializa as dependências pegando as instâncias dos repositórios Singletons
        EstacionamentoRepository estacionamentoRepo = EstacionamentoRepository.getInstancia();
        HistoricoRepository historicoRepo = HistoricoRepository.getInstancia();
        
        // instancia a classe da logic
        this.gerenciadorTicket = new GerenciadorTicket(estacionamentoRepo, historicoRepo);
    }

/**
 * Processa a solicitação de saída do veículo.
 * 
 * Recebe os dados enviados pelo form, valida e trata a placa e o horário de saída,
 * registra a saída por meio do gerenciadorTicket e atualiza as informações
 * no painel principal.
 * 
 * Caso o horário não seja informado, usa o momento atual como horário da saída.
 * 
 * @param request requisição HTTP com os dados do formulário
 * @param response resposta HTTP para encaminhar o usuário para a página principal
 * @throws ServletException caso ocorra erro no servlet
 * @throws IOException caso ocorra erro de entrada ou saída
 */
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