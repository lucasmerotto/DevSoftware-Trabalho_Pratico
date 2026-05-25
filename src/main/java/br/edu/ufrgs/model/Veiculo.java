package br.edu.ufrgs.model;
import java.time.LocalDateTime;


public class Veiculo {
    private Placa placa;   //deve ser no molde ABC-1234
    private TipoVeiculo tipo;    //Valor ja convertido pra tipoveiculo na hora da criação do objeto
    private LocalDateTime momentoEntrada;
    private String modelo; 
    private String descricao;


    public Veiculo(Placa placa, TipoVeiculo tipo, LocalDateTime momentoEntrada, String modelo, String descricao){
        this.placa = placa;
        this.tipo = tipo;
        this.momentoEntrada = momentoEntrada;
        this.modelo = modelo;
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

    public String getModelo(){
        return modelo;
    }

    public TipoVeiculo getTipoVeiculo(){
        return tipo;
    }

    public String getDescricao(){
        return descricao;
    }

    //pra fazer esses getters preciso das calculadoras e gerenciador de ticket
// getDataSaida(), 
// getHoraSaida(),
// getDuracao(),
// getPreco() 

}
