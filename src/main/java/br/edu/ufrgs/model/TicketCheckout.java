package br.edu.ufrgs.model;

import br.edu.ufrgs.logic.CalculadoraPreco;
import br.edu.ufrgs.logic.CalculadoraTempo;
import java.time.LocalDateTime;

/**
 * Representa um ticket gerado na hora da saída do veículo.
 * 
 * Um ticket checkout registra as informações de encerramento de 
 * permanencia de um veículo, incluíndo o momento da saída, o tempo
 * em minutos de permanência, o valor pago e qual veículo saiu.
 * 
 * A duração de estadia e valor pago são calculados pelas regras de negócio
 * do sistema.
 * 
 * @author Manuela Dalmonte 
 */

public class TicketCheckout {
    private LocalDateTime momentoSaida;
    private long duracaoEmMinutos; //calculado pela CalculadoraTempo
    private double valorPago; //calculado pela CalculadoraPreco
    private Veiculo veiculo;

    /**
     * Cria um novo ticket de saída de veículo.
     * 
     * Calcula o automaticamente o tempo de duração e o preço pago pelo veículo.
     * 
     * @param momentoSaida  momento em que o veículo saiu do estacionamento
     * @param veiculo veículo associado ao ticket de saída
     */

    public TicketCheckout(LocalDateTime momentoSaida, Veiculo veiculo){
        this.momentoSaida = momentoSaida;
        this.veiculo = veiculo;
        
        CalculadoraTempo calculadoraTempo = new CalculadoraTempo();
        this.duracaoEmMinutos = calculadoraTempo.calculaMinutosPermanencia(veiculo.getMomentoEntrada(), momentoSaida);
        
        CalculadoraPreco calculadoraPreco = new CalculadoraPreco();
        this.valorPago = calculadoraPreco.calculaPreco((int) this.duracaoEmMinutos);
    }


    public Veiculo getVeiculo(){
        return veiculo;
    }

    public LocalDateTime getMomentoSaida(){
        return momentoSaida;
    }

    public long getDuracaoEmMinutos(){
        return duracaoEmMinutos;
    }
    
    public double getValorPago(){
        return valorPago;
    }
}