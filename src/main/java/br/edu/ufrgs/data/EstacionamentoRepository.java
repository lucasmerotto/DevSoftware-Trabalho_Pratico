package br.edu.ufrgs.data;

import br.edu.ufrgs.model.Placa;
import br.edu.ufrgs.model.TipoVeiculo;
import br.edu.ufrgs.model.Veiculo;
import tech.tablesaw.api.Row;
import tech.tablesaw.api.Table;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Repositorio que guarda e gerencia os dados do pátio do estacionamento.
 * 
 * * Responsabilidades:
 * 1) Mantém o registro dos veículos estacionados utilizando Map, garantindo 
 *    uma estrutura thread-safe (aceita multiplos acessos simultaneos);
 * 2) Controla a capacidade máxima permitida de vagas no pátio;
 * 3) Disponibiliza operações de busca, inserção, remoção e validação, acessando 
 *    os dados pela chave-valor do Map
 * 4) Permite a carga massiva de dados lidos de um csv e converte em veículos 
 * 
 * * @author Derick Schereder
 */


public class EstacionamentoRepository {
    private static EstacionamentoRepository instancia;
    private final Map<String, Veiculo> patio;
    private final int CAPACIDADE_MAXIMA;

    private EstacionamentoRepository() {
        this.patio = new ConcurrentHashMap<>();
        this.CAPACIDADE_MAXIMA = 200;   //Define a capacidade limite do pátio.
    }


    /**
     * Recupera ou cria a instância única do repositório do estacionamento.
     * * @return a instância ativa de EstacionamentoRepository
     */
    public static EstacionamentoRepository getInstancia(){
        if(instancia == null)
            instancia = new EstacionamentoRepository();
        return instancia;
    }

    public int getCapacidade(){
        return CAPACIDADE_MAXIMA;
    }

    /**
     * Retorna a contagem atual de veículos presentes no pátio.
     * * @return total de veículos estacionados no momento
     */
    public int getNumeroVeiculos(){
        return patio.size();
    }

    /**
     * Registra uma entrada no mapa do pátio.
     * * Valida se os dados essenciais do veículo foram preenchidos e verifica 
     *   se já não existe outro registro ativo com a mesma identificação.
     * @param veiculo objeto do novo veículo com todos os dados 
     * @throws IllegalArgumentException erro caso a placa já exista no pátio
     */
    public void registrarEntrada(Veiculo veiculo) {

        // Cancela registro se o obj do veiculo ou a placa forem nulos
        if (veiculo == null || veiculo.getPlaca() == null || veiculo.getTextoPlaca() == null)
            return;

        String chavePlaca = veiculo.getTextoPlaca();

        // valida duplicidade antes de inserir no patio
        if (patio.containsKey(chavePlaca))
            throw new IllegalArgumentException("Já existe um veículo com esta placa no pátio");

        // adiciona no patio
        this.patio.put(chavePlaca, veiculo);
    }

    /**
     * Remove o registro de um veículo do pátio atraves da placa.
     * 
     * @param placa objeto contendo o texto da placa
     * @return o objeto do Veiculo que foi removido ou
     *         null (caso não tenha sido encontrado no pátio)
     */
    public Veiculo removerVeiculo(Placa placa) {
        if (placa == null || placa.getTexto() == null)
            return null;
        return this.patio.remove(placa.getTexto());
    }

    /**
     * Busca um veículo do pátio pela placa
     * @param placa objeto com o texto da placa a ser pesquisada
     * @return objeto do Veiculo encontrado ou 
     *          null (caso não exista no pátio)
     */
    public Veiculo buscarPorPlaca(Placa placa) {
        if (placa == null || placa.getTexto() == null)
            return null;

        return this.patio.get(placa.getTexto());
    }

    /**
     * Verifica a existência de um veículo no pátio pela placa.
     * @return true se veículo estiver no pátio
     *         ou false caso contrário
     */
    public boolean existeVeiculo(Placa placa) {
        if (placa == null || placa.getTexto() == null)
            return false;

        return this.patio.containsKey(placa.getTexto());
    }


    // Limpa todos os registros de veículos atualmente alocados no pátio.
    public void limparEstacionamento() {
        this.patio.clear();
    }

    /**
     * Lista todos os veículos atualmente estacionados.
     * * @return lista nova contendo as instâncias de veículos presentes no pátio
     */
    public List<Veiculo> listarVeiculos() {
        return new ArrayList<>(this.patio.values());
    }

    /**
     * Faz importação em lote de dados de veículos a partir de um objeto Table.
     * 
     * @param est objeto Table contendo as linhas de dados a serem processadas
     * @throws IllegalArgumentException erro caso a tabela fornecida seja nula ou esteja vazia
     * @throws RuntimeException erro caso limite de vagas seja violado ou ocorra erro estrutural na conversão
     */
    public void carregarEstacionamento(Table est) {

        // Valida se a tabela recebida não está vazia
        if (est == null || est.isEmpty()) {
            throw new IllegalArgumentException("A tabela de dados não pode ser nula ou vazia.");
        }

        // Cria mapa temporario para realizar a leitura 
        // Evita prejudicar o patio principal em caso de erro
        Map<String, Veiculo> patioTemp = new ConcurrentHashMap<>();

        // Confere se a quantidade importada nao excede limite de vagas
        if (est.rowCount() > CAPACIDADE_MAXIMA)
            throw new RuntimeException("Falha no upload: O arquivo contém " + est.rowCount() +
                    " veículos, mas a capacidade máxima é de " + CAPACIDADE_MAXIMA + " vagas.");

        try { 
            // Lê a Table e vai adicionando veículo por veículo no HashMap temporário 
            for (Row linha : est) {
                String placaStr = linha.getString("placa");
                String tipoStr = linha.getString("tipo");
                String descricao = linha.getString("descricao");
                LocalDateTime momentoEntrada = linha.getDateTime("entrada");

                Placa placa = new Placa(placaStr);
                TipoVeiculo tipo = TipoVeiculo.fromString(tipoStr);

                Veiculo veiculo = new Veiculo(
                        placa,
                        tipo,
                        momentoEntrada,
                        descricao);

                patioTemp.put(placa.getTexto(), veiculo);
            }
            // Se nao ocorreu erro na leitura, atualiza o patio principal
            this.limparEstacionamento();
            this.patio.putAll(patioTemp);

        } catch (Exception e) {
            e.printStackTrace();

            throw new RuntimeException("Falha ao ler dados da tabela: " + e.getMessage());
        }
    }
}



