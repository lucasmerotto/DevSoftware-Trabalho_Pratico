package br.edu.ufrgs.logic;

import java.time.Duration;
import java.time.LocalDateTime;

/**
 * Classe responsavel por calcular o tempo total de permanência no estacionamento.
 * 
 * * Fluxo:
 * 1) Recebe os registros de data e hora de entrada e saída
 * 2) Realiza consistência de entrada
 * 3) Calcula a diferença e encontra o tempo total em minutos
 * 
 * * @author Lucas Merotto 
 */


public class CalculadoraTempo {
    /**
     * Calcula a permanência no estacionamento.
     * @param horarioEntrada objeto contendo data e a hora do momento em que o veículo entrou no pátio
     * @param horarioSaida objeto contendo a data e a hora do momento em que a saída foi solicitada
     * @return tempo total em minutos (número inteiro)
     * @throws IllegalArgumentException erro caso algum dos horários recebidos seja nulo ou 
     *                                  se o horário de saída for anterior à entrada
     */

    public int calculaMinutosPermanencia(LocalDateTime horarioEntrada, LocalDateTime horarioSaida) {

        // Valida se os parametros de horario não são nulos
        if (horarioEntrada == null || horarioSaida == null) {
            throw new IllegalArgumentException("Horários de entrada e saída não podem ser nulos.");
        } 
        
        // Verifica se a saida não ocorreu antes da entrada (consistência temporal)
        if (horarioSaida.isBefore(horarioEntrada)) {
            throw new IllegalArgumentException("O horário de saída não pode ser anterior ao horário de entrada.");
        } 

        // Calcula a permanência em segunos dada por Duration.between e 
        // converte para minutos usando toMinutes(), com retorno em long
        long diferencaMinutos = Duration.between(horarioEntrada, horarioSaida).toMinutes();

        // Converte de long para int
        return Math.toIntExact(diferencaMinutos);
    }
}