package br.edu.ufrgs.logic;

/**
 * Classe responsável por calcular o valor a ser cobrado pela permanência no estacionamento.
 * 
 * * Fluxo:
 * 1) Define as taxas fixas de cobrança (hora inicial e hora extra)
 * 2) Recebe o tempo total de permanência do veículo em minutos
 * 3) Valida a consistência da entrada
 * 4) Converte os minutos para frações de hora
 * 5) Aplica a regra de negócio matemática e retorna o preço final
 * 
 * * @author Lucas Merotto
 */

public class CalculadoraPreco {
    
    // Define as constantes financeiras de precificação em reais (float)
    private static final float VALOR_HORA_INICIAL = 10.0f;
    private static final float VALOR_HORA_EXTRA = 2.0f;

    /**
     * Calcula o preço final com base na quantidade de minutos permanecidos.
     * 
     * Regras de negócio: 
     * 1) Se o tempo recebido for menor ou igual a zero, o valor cobrado é isento (0.0f).
     * 2) A cobrança é feita por hora cheia, ou seja, minuto excedente já contabiliza 
     * uma nova hora (ex: 61 minutos = 2 horas). 
     * 3) A primeira hora possui uma taxa base, e as demais têm uma taxa adicional menor.
     * 
     * @param minutos tempo total que veículo ficou no pátio (medido em minutos inteiros)
     * @return valor financeiro final (float) a ser cobrado do cliente no momento da saída
     */
    public float calculaPreco(int minutos) {

        // Valida se o tempo de entrada é nulo ou negativo 
        if (minutos <= 0) {
            return 0.0f;
        } 

        // Converte de minutos para horas arrendondando para cima
        int horas = (minutos + 59) / 60;

        // Calcula valor final (taxa fixa da 1a hora + taxa das horas excedentes)
        // Subtrai 1 para não cobrar a primeira hora duas vezes
        return VALOR_HORA_INICIAL + (horas - 1) * VALOR_HORA_EXTRA;
    }
}