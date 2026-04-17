package br.edu.ufrgs.model;

public enum TipoVeiculo {
    CARRO, MOTO;

    public static TipoVeiculo fromString(String tipo) {
        if(tipo != null) {
            //para cada tipo de veículo neste enum
            for(TipoVeiculo t : TipoVeiculo.values()) {
                //se for igual ao tipo de veículo inserido
                if(tipo.equalsIgnoreCase(t.name())) {
                    //retorna qual tipo de veículo ele é
                    return t;
                }
            }
        }

        //lançando excessão para se o tipo inserido não for um dos dois possíveis
        throw new IllegalArgumentException("Nenhum TipoVeiculo encontrado para: " + tipo);
    }
}
