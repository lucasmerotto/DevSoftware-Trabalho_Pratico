package br.edu.ufrgs.model;
import java.time.LocalDateTime;


public class Veiculo {
    private Placa placa;   //deve ser no molde ABC-1234
    private TipoVeiculo tipo;    //Valor ja convertido pra tipoveiculo na hora da criação do objeto
    private LocalDateTime momentoEntrada;
    private String descricao;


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
