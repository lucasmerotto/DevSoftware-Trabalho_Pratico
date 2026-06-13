package br.edu.ufrgs.logic;
import br.edu.ufrgs.data.EstacionamentoRepository;

/**
 * Responsável por verificar a disponibilidade de vagas no pátio.
 * 
 * * Fluxo:
 * 1) Verificar a lotação atual do estacionamento
 * 2) Compara o número de veículos estacionados com a capacidade máxima permitida
 * 3) Libera o fluxo de entrada ou bloqueia a operação
 * 
 * * @author Izadora Candotti
 */
public class VerificaLotacao {
    private EstacionamentoRepository estacionamentoRepo;

    //Recebe dependência do repositorio do estacionamento
    public VerificaLotacao(EstacionamentoRepository estacionamentoRepo){
        this.estacionamentoRepo = estacionamentoRepo;
    }

    /**
     * Verifica se ainda há espaço livre no estacionamento.
     * @return true se o número de veículos atuais for menor que a capacidade máxima
     *          ou false caso contrário
     */
    private boolean hasVaga(){
        if (estacionamentoRepo.getNumeroVeiculos() < estacionamentoRepo.getCapacidade()) return true;
        return false;
    }

    /**
     * Libera ou bloqueia a entrada de um novo veículo 
     * * @throws IllegalStateException erro caso a capacidade máxima do pátio já tenha sido atingida
     */
    public void validaEntrada(){
        // Interrompe o fluxo da aplicação caso o estacionamento esteja lotado
        if (!hasVaga()) 
            throw new IllegalStateException("Estacionamento Lotado.");
    }

}
