package br.edu.ufrgs.model;

import br.edu.ufrgs.logic.CalculadoraPreco;
import br.edu.ufrgs.logic.CalculadoraTempo;
import java.time.LocalDateTime;


public class TicketCheckout {
    private LocalDateTime momentoSaida;
    private long duracaoEmMinutos; //calculado pela CalculadoraTempo
    private double valorPago; //calculado pela CalculadoraPreco
    private Veiculo veiculo;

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