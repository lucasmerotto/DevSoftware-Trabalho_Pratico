package br.edu.ufrgs.model;

/**
 * Representa os tipos de veículos aceitos pelo estacionamento.
 * 
 * @author Manuela Dalmonte
 */
public enum TipoVeiculo {
    CARRO,
    MOTO;

    /**
     * Verifica se a string de entrada corresponde a algum tipo válido.
     * 
     * @param tipoVeiculoTexto texto do tipo de veículo a ser validado
     * @return CARRO caso a string corresponda a um carro e MOTO caso a string corresponda a uma moto
     */
    static public TipoVeiculo fromString(String tipoVeiculoTexto){
        
        if(tipoVeiculoTexto.equalsIgnoreCase("carro")){
            return CARRO;
        }
        else if(tipoVeiculoTexto.equalsIgnoreCase("moto")){
            return MOTO;
        }
        else throw new IllegalArgumentException("Tipo de veículo inválido");
        
    }
}
