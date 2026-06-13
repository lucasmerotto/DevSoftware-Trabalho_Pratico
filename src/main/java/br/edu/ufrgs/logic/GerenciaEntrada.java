package br.edu.ufrgs.logic;
import java.time.LocalDateTime;
import br.edu.ufrgs.data.EstacionamentoRepository;
import br.edu.ufrgs.model.Veiculo;
import br.edu.ufrgs.model.Placa;
import br.edu.ufrgs.model.TipoVeiculo;

/**
 * Responsável pelo processo de entrada e registro de novos veículos no estacionamento.
 * 
 * * Fluxo:
 * 1) Recebe a solicitação de entrada com os dados do veículo
 * 2) Aciona o verificador de lotação para garantir que há vagas disponíveis
 * 3) Registra o veículo no EstacionamentoRepository
 * 
 * * @author Izadora Candotti
 */

public class GerenciaEntrada {

    private EstacionamentoRepository estacionamentoRepo;
    private VerificaLotacao verificador;

    //Recebe dependência do repositorio do estacionamento
    public GerenciaEntrada(EstacionamentoRepository estacionamentoRepo){

        this.estacionamentoRepo = estacionamentoRepo;
        this.verificador = new VerificaLotacao(estacionamentoRepo);

        }
    
    /**
     * Efetiva a entrada de um novo veículo no estacionamento após validar a disponibilidade de vagas.
     * @param placa objeto contendo o texto da placa
     * @param tipo categoria do veículo (carro ou moto)
     * @param momentoEntrada data e hora em que o veículo acessou o pátio
     * @param descricao modelo do veículo
     * @throws IllegalStateException caso o estacionamento esteja lotado (exceção propagada pelo verificador)
     */
    public void efetivaEntrada(Placa placa, TipoVeiculo tipo, LocalDateTime momentoEntrada, String descricao){

        // verifica se o pátio tem vagas disponiveis
        // Caso o pátio esteja cheio, o metodo lança uma excecao que aborta a execucao instantaneamente
        verificador.validaEntrada();

        // Monta objeto final do veículo com todas as informações recebidas
        Veiculo novoVeiculo = new Veiculo(placa, tipo, momentoEntrada, descricao);

        // Insere o veículo efetivamente na base de dados em memória do estacionamento
        this.estacionamentoRepo.registrarEntrada(novoVeiculo);

        }

    } 