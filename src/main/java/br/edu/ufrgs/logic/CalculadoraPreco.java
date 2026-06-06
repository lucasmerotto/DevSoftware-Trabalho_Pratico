package br.edu.ufrgs.logic;

// Objetivo da classe: calcular o preço de um veículo que saiu do estacionamento com base no tempo em minutos
public class CalculadoraPreco {
    
    // Constantes em float já que se trata de um preço em reais
    private static final float VALOR_HORA_INICIAL = 10.0f;
    private static final float VALOR_HORA_EXTRA = 2.0f;

    public float calculaPreco(int minutos) {
        if (minutos <= 0) {
            return 0.0f;
        } // Consistência de entrada

        // Número de horas que o carro permaneceu arrendondando para cima
        int horas = (minutos + 59) / 60;

        // Subtrai um para não cobrar a primeira hora duas vezes
        return VALOR_HORA_INICIAL + (horas - 1) * VALOR_HORA_EXTRA;
    }
}