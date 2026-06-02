package br.edu.ufrgs.logic;

import java.time.Duration;
import java.time.LocalDateTime;

// Objetivo da classe: calcular tempo de permanência de um veículo: (hora de saída - hora de entrada) em minutos
public class CalculadoraTempo {
    public int calculaMinutosPermanencia(LocalDateTime horarioEntrada, LocalDateTime horarioSaida) {
        if (horarioEntrada == null || horarioSaida == null) {
            throw new IllegalArgumentException("Horários de entrada e saída não podem ser nulos.");
        } // Consistência de entrada como tipo válido
        
        if (horarioSaida.isBefore(horarioEntrada)) {
            throw new IllegalArgumentException("O horário de saída não pode ser anterior ao horário de entrada.");
        } // Consistência temporal das entradas

        // Calcula a permanência em segunos dada por Duration.between e converte para minutos usando toMinutes(), com retorno em long
        long diferencaMinutos = Duration.between(horarioEntrada, horarioSaida).toMinutes();

        // Converte de long para int
        return Math.toIntExact(diferencaMinutos);
    }
}