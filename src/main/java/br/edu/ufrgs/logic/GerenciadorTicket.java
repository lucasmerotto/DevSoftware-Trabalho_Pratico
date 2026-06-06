package br.edu.ufrgs.logic;

import br.edu.ufrgs.data.EstacionamentoRepository;
import br.edu.ufrgs.data.HistoricoRepository;
import br.edu.ufrgs.model.Placa;
import br.edu.ufrgs.model.TicketCheckout;
import br.edu.ufrgs.model.Veiculo;
import java.time.LocalDateTime;

public class GerenciadorTicket {

    private EstacionamentoRepository estacionamentoRepo;
    private HistoricoRepository historicoRepo;

    // Recebe as dependências dos repositórios
    public GerenciadorTicket(EstacionamentoRepository estacionamentoRepo, HistoricoRepository historicoRepo) {
        this.estacionamentoRepo = estacionamentoRepo;
        this.historicoRepo = historicoRepo;
    }

    // Cria um ticket de checkout com base no veículo e horário de saída fornecidos
    public TicketCheckout criaTicket(Veiculo veiculo, LocalDateTime horarioSaida) {
        if (veiculo == null) {
            throw new IllegalArgumentException("Veículo nulo");
        }
        return new TicketCheckout(horarioSaida, veiculo);
    }

    // Busca o veículo estacionado por meio da placa e cria o ticket correspondente
    public TicketCheckout criaTicket(Placa placa, LocalDateTime horarioSaida) {
        if (placa == null) {
            throw new IllegalArgumentException("Placa nula");
        }
        Veiculo veiculo = estacionamentoRepo.buscarPorPlaca(placa);
        if (veiculo == null) {
            throw new IllegalArgumentException("Veículo não encontrado no estacionamento");
        }
        return criaTicket(veiculo, horarioSaida);
    }

    // Registra a saída de um veículo utilizando o momento atual como horário de saída.
    public void registrarSaida(Placa placa) {
        registrarSaida(placa, LocalDateTime.now());
    }

    // Registra a saída de um veículo em um horário específico.
    // Realiza o checkout, registra o ticket no histórico e libera a vaga no pátio.
    public void registrarSaida(Placa placa, LocalDateTime horarioSaida) {
        if (placa == null) {
            throw new IllegalArgumentException("Placa nula");
        }

        // Busca o veículo para poder gerar o ticket antes de excluí-lo
        Veiculo veiculo = estacionamentoRepo.buscarPorPlaca(placa);
        if (veiculo == null) {
            throw new IllegalArgumentException("Veículo não encontrado no estacionamento.");
        }

        // Delegação de criação do ticket
        TicketCheckout ticket = criaTicket(veiculo, horarioSaida);

        // Registra o ticket no histórico
        historicoRepo.registrarTicket(ticket);

        // Remove do pátio
        estacionamentoRepo.removerVeiculo(placa);
    }
}
