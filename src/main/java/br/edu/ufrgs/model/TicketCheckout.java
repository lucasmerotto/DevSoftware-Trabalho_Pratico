package br.edu.ufrgs.model;
import java.time.LocalDateTime;


public class TicketCheckout {
    private LocalDateTime momentoSaida;
    private long duracaoEmMinutos; //calculado pela CalculadoraTempo
    private double valorPago; //calculado pela CalculadoraPreco
    private Veiculo veiculo;

    public TicketCheckout(LocalDateTime momentoSaida, long duracaoEmMinutos, double valorPago, Veiculo veiculo){
        this.momentoSaida = momentoSaida;
        this.duracaoEmMinutos = duracaoEmMinutos;
        this.valorPago = valorPago;
        this.veiculo = veiculo;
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
