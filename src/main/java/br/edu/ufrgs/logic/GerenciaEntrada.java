package br.edu.ufrgs.logic;

import java.time.LocalDateTime;

import br.edu.ufrgs.data.EstacionamentoRepository;
import br.edu.ufrgs.model.Veiculo;
import br.edu.ufrgs.model.Placa;
import br.edu.ufrgs.model.TipoVeiculo;


public class GerenciaEntrada {
    private EstacionamentoRepository estacionamentoRepo;
    private VerificaLotacao verificador;

    public GerenciaEntrada(EstacionamentoRepository estacionamentoRepo){
        this.estacionamentoRepo = estacionamentoRepo;
        this.verificador = new VerificaLotacao(estacionamentoRepo);
    }
    

    public void efetivaEntrada(Placa placa, TipoVeiculo tipo, LocalDateTime momentoEntrada, String descricao){
            verificador.validaEntrada();

            Veiculo novoVeiculo = new Veiculo(placa, tipo, momentoEntrada, descricao);
            this.estacionamentoRepo.registrarEntrada(novoVeiculo);
    }
}
