package br.edu.ufrgs.model;
import java.time.LocalDate;
import java.time.LocalTime;

public class Veiculo {
    private Placa placa;   //deve ser no molde ABC-1234
    private String tipo;    //carro ou moto apenas
    private LocalDate data_entrada; // ja entende e calcula com 2026-03-23
    private LocalTime hora_entrada; // entende e calcula 14:00:00
    private String modelo; 


    public Veiculo(Placa placa, String tipo, LocalDate data_entrada, LocalTime hora_entrada, String modelo){
        this.placa = placa;
        this.tipo = tipo;
        this.data_entrada = data_entrada;
        this.hora_entrada = hora_entrada;
        this.modelo = modelo;

        

    }

    public Placa getPlaca(){
            return placa;
    }

    public LocalDate getDataEntrada(){
        return data_entrada;
    }

    public LocalTime getHoraEntrada(){
        return hora_entrada;
    }



// getDataSaida(), 
// getHoraSaida(),
// getDuracao(),
// getPreco() 

}
