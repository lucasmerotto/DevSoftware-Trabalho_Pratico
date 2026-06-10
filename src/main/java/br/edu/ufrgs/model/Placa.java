package br.edu.ufrgs.model;

/**
 * Representa placa de um veículo.
 * 
 * Uma placa possui um texto, que deve estar no formato ABC-1234.
 * Essa classe contém regras de validação de placas definidas
 * e utilizadas pelo sistema de estacionamento.
 * 
 * @author Manuela Dalmonte
 */

public class Placa{
    private String texto;

    /**
     * Cria uma nova placa com o texto informado.
     * 
     * @param texto texto da placa em string
     */
    public Placa(String texto){
        validarPlaca(texto);
        this.texto = texto;
    }

    /**
     * Valida se a placa está no formato certo e não é nula.
     * 
     * @param texto texto da placa a ser validado
     * @throws IllegalArgumentException caso seja nula ou não siga o formato ABC-1234
     */
    private void validarPlaca(String texto){ 
        if(texto == null || !texto.matches("[A-Z]{3}-[0-9]{4}"))
            throw new IllegalArgumentException("Placa inválida.");
    }

    public String getTexto(){
        return texto;
    }

}

