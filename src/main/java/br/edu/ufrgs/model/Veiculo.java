package br.edu.ufrgs.model;
import java.time.LocalDate;
import java.time.LocalTime;

public class Veiculo {
    private Placa placa;   //deve ser no molde ABC-1234
    private TipoVeiculo tipo;    //carro ou moto apenas
    private LocalDate data_entrada; // ja entende e calcula com 2026-03-23
    private LocalTime hora_entrada; // entende e calcula 14:00:00
    private String modelo; 


    public Veiculo(Placa placa, String tipoString, LocalDate data_entrada, LocalTime hora_entrada, String modelo){
        this.placa = placa;
        //aqui, ao mesmo tempo que cria o objeto Veiculo, ja verifica se a string de tipo equivale a um dos tipos de veículos possíveis, lançando excessão caso não
        this.tipo = TipoVeiculo.fromString(tipoString);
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
