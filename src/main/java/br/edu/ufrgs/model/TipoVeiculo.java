package br.edu.ufrgs.model;

public enum TipoVeiculo {
    CARRO,
    MOTO;

    static public TipoVeiculo fromString(String veiculo){
        
        if(veiculo.equalsIgnoreCase("carro")){
            return CARRO;
        }
        else if(veiculo.equalsIgnoreCase("moto")){
            return MOTO;
        }
        else throw new IllegalArgumentException("Tipo de veículo inválido");
        
    }
}
