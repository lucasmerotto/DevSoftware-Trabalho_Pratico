package br.edu.ufrgs.logic;

import br.edu.ufrgs.data.layer.EstacionamentoRepository;

public class VerificaLotacao {
    private EstacionamentoRepository estacionamentoRepo;

    public VerificaLotacao(EstacionamentoRepository estacionamentoRepo){
        this.estacionamentoRepo = estacionamentoRepo;
    }


    private boolean hasVaga(){
        if (estacionamentoRepo.getNumeroVeiculos() < estacionamentoRepo.getCapacidade()) return True;
        return False;
    }

    public void validaEntrada(){
        if (!hasVaga()) 
            throw new IllegalStateException("Estacionamento Lotado.");
    }

}
