package br.edu.ufrgs.logic;

import br.edu.ufrgs.data.EstacionamentoRepository;
import br.edu.ufrgs.data.HistoricoRepository;
import br.edu.ufrgs.model.Placa;
import br.edu.ufrgs.model.TicketCheckout;
import br.edu.ufrgs.model.Veiculo;
import java.time.LocalDateTime;

/**
 * Gerencia o processo de saída de veículos e a emissão de tickets de cobrança.
 * 
 * * Fluxo:
 * 1) Recebe a solicitação de saída de um veículo
 * 2) Localiza o veículo no repositório do estacionamento
 * 3) Gera o ticket de checkout com tempo de permanecia e preço
 * 4) Salva o ticket no HistoricoRepository
 * 5) Libera a vaga removendo o veículo do pátio
 * 
 * * @author Lucas Merotto
 */
public class GerenciadorTicket {

    private EstacionamentoRepository estacionamentoRepo;
    private HistoricoRepository historicoRepo;

    // Recebe as dependências dos repositórios
    public GerenciadorTicket(EstacionamentoRepository estacionamentoRepo, HistoricoRepository historicoRepo) {
    
        this.estacionamentoRepo = estacionamentoRepo;
        this.historicoRepo = historicoRepo;
    }

    /**
     * Instancia um novo ticket de checkout para um veículo já validado.
     * @param veiculo objeto do veículo que está saindo do estacionamento
     * @param horarioSaida data e hora do registro da saída
     * @return objeto TicketCheckout contendo os dados da cobrança
     * @throws IllegalArgumentException erro caso o objeto veículo seja nulo
     */
    public TicketCheckout criaTicket(Veiculo veiculo, LocalDateTime horarioSaida) {
        if (veiculo == null) {
            throw new IllegalArgumentException("Veículo nulo");
        }
        // Cria e retorna o novo ticket de cobrança
        return new TicketCheckout(horarioSaida, veiculo);
    }

    /**
     * Busca o veículo no pátio pela placa e cria o ticket de checkout.
     * 
     * @param placa objeto contendo o texto da placa
     * @param horarioSaida data e hora do registro da saída
     * @return objeto TicketCheckout do veículo localizado
     * @throws IllegalArgumentException erro caso a placa seja nula ou 
     *                                  o veículo não esteja no pátio
     */
    public TicketCheckout criaTicket(Placa placa, LocalDateTime horarioSaida) {

        //Valida se a palaca não é nula
        if (placa == null) {
            throw new IllegalArgumentException("Placa nula");
        }

        // Verifica se a placa foi encontrada no pátio.
        Veiculo veiculo = estacionamentoRepo.buscarPorPlaca(placa);
        if (veiculo == null) {
            throw new IllegalArgumentException("Veículo não encontrado no estacionamento");
        }

        // Repassa a criação do ticket para o método principal 
        return criaTicket(veiculo, horarioSaida);
    }

    /**
     * Registra a saída de um veículo utilizando o instante atual como horário de saída.
     * @param placa objeto da placa do veículo que está saindo
     */
    public void registrarSaida(Placa placa) {
        // delega o registro completo informando e informa data e horario atual
        registrarSaida(placa, LocalDateTime.now());
    }

    /**
     * Registra a saída de um veículo em um horário específico.
     * @param placa objeto da placa do veículo que está saindo
     * @param horarioSaida data e hora em que a saída ocorreu
     * @throws IllegalArgumentException caso a placa seja nula ou 
     *                                  o veículo não eseja no pátio
     */
    public void registrarSaida(Placa placa, LocalDateTime horarioSaida) {

        if (placa == null) {
            throw new IllegalArgumentException("Placa nula");
        }

        // Busca o veículo para poder gerar o ticket antes de excluí-lo
        Veiculo veiculo = estacionamentoRepo.buscarPorPlaca(placa);
        if (veiculo == null) {
            throw new IllegalArgumentException("Veículo não encontrado no estacionamento.");
        }

        // Delega a criação do ticket
        TicketCheckout ticket = criaTicket(veiculo, horarioSaida);

        // Registra o ticket no histórico
        historicoRepo.registrarTicket(ticket);

        // Remove o veiculo do pátio
        estacionamentoRepo.removerVeiculo(placa);
    }
}
