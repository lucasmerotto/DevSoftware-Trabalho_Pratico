package br.edu.ufrgs.logic;

import br.edu.ufrgs.data.EstacionamentoRepository;

public class VerificaLotacao {
    private EstacionamentoRepository estacionamentoRepo;

    public VerificaLotacao(EstacionamentoRepository estacionamentoRepo){
        this.estacionamentoRepo = estacionamentoRepo;
    }


    private boolean hasVaga(){
        if (estacionamentoRepo.getNumeroVeiculos() < estacionamentoRepo.getCapacidade()) return true;
        return false;
    }

    public void validaEntrada(){
        if (!hasVaga()) 
            throw new IllegalStateException("Estacionamento Lotado.");
    }

}
