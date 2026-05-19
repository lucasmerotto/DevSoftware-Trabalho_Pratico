package br.edu.ufrgs.model;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Veiculo {
    private Placa placa;   //deve ser no molde ABC-1234
    private TipoVeiculo tipo;    //carro ou moto apenas
    private String descricao;
    private LocalDateTime momentoEntrada;

    // troquei pra LocalDateTime ao inves de separar pq no exemplo de csv de entrada que a sora ta nesse formato, qlqr coisa é mt fácil voltar pro q tava
    //private LocalDate data_entrada; // ja entende e calcula com 2026-03-23
    //private LocalTime hora_entrada; // entende e calcula 14:00:00

    public Veiculo(Placa placa, String tipoString, LocalDateTime momentoEntrada, String descricao){
        this.placa = placa;
        this.tipo = TipoVeiculo.fromString(tipoString);
        this.momentoEntrada = momentoEntrada;
        this.descricao = descricao;

    }

    public Placa getPlaca(){
            return placa;
    }

    public String getTextoPlaca() {
        return this.placa.getTexto();
    }

    public LocalDateTime getMomentoEntrada(){
        return momentoEntrada;
    }

    public TipoVeiculo getTipo() {
        return tipo;
    }

    public String getDescricao() {
        return descricao;
    }

    /*
    public LocalDate getDataEntrada(){
        return data_entrada;
    }

    public LocalTime getHoraEntrada(){
        return hora_entrada;
    }
    */

}
