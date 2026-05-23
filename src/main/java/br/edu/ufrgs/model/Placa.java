package br.edu.ufrgs.model;


public class Placa{
    private String texto;

    public Placa(String texto){
        validarPlaca(texto);
        this.texto = texto;
    }

    private void validarPlaca(String texto){ 
        //valida se a placa está no formato certo e não é nula
        if(texto == null || !texto.matches("[A-Z]{3}-[0-9]{4}"))
            throw new IllegalArgumentException("Placa inválida.");
    }

    public String getTexto(){
        //retorna a string da placa
        return texto;
    }

}

