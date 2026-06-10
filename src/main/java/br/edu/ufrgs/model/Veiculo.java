package br.edu.ufrgs.model;
import java.time.LocalDateTime;
/**
 * Representa um veículo cadastrado no sistema do estacionamento.
 * 
 * Um veículo contem informações que o disinguem dos demais, como placa, tipo do veiculo,
 * momento da entrada e descrição.
 * Essas informações são usadas para identificação do veículo e cálculos internos do 
 * sistema. 
 * A placa e o tipo do veículo já devem ter sido validados anteriormente
 * de acordo com a regra de negócio de cada um.
 * 
 * @author Manuela Dalmonte
 */

public class Veiculo {
    private Placa placa;
    private TipoVeiculo tipo;
    private LocalDateTime momentoEntrada;
    private String descricao;

    /**
     * Cria um novo veículo no sistema.
     * 
     * @param placa placa do veículo já validada
     * @param tipo tipo do veículo já validado
     * @param momentoEntrada momento em que o veículo entrou no estacionamento
     * @param descricao características como cor, model, etc.
     */
    public Veiculo(Placa placa, TipoVeiculo tipo, LocalDateTime momentoEntrada, String descricao){
        this.placa = placa;
        this.tipo = tipo;
        this.momentoEntrada = momentoEntrada;
        this.descricao = descricao;
    }

    public Placa getPlaca(){
        return placa;
    }

    public String getTextoPlaca(){
        return placa.getTexto();
    }

    public LocalDateTime getMomentoEntrada(){
        return momentoEntrada;
    }

    public TipoVeiculo getTipoVeiculo(){
        return tipo;
    }

    public String getDescricao(){
        return descricao;
    }



}
