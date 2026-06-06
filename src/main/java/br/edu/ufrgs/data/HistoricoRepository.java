package br.edu.ufrgs.data;

import br.edu.ufrgs.model.TicketCheckout;
import java.util.List;
import java.util.ArrayList;
import tech.tablesaw.api.Table;
import tech.tablesaw.api.StringColumn;
import tech.tablesaw.api.DateTimeColumn;
import tech.tablesaw.api.LongColumn;
import tech.tablesaw.api.DoubleColumn;


public class HistoricoRepository {
    private static HistoricoRepository instancia;
    private List<TicketCheckout> historico;

    private HistoricoRepository(){
        // construtor privado impede a criação externa
        this.historico = new ArrayList<TicketCheckout>();
    }

    public static HistoricoRepository getInstancia() {
        if(instancia == null) {
            instancia = new HistoricoRepository();
        }
        return instancia;
    }

    //adiciona tickets de veiculos que foram retirados do estacionamento para o historico
    public void registrarTicket(TicketCheckout novoTicket){
        this.historico.add(novoTicket);
    }

    //conta quantos tickets tem na lista
    //facilitador para os testes
    public int getSize(){
        return this.historico.size();
    }

    //transforma lista de tickets (historico) para uma table, a ser utilizada pelo
    //servlet que transformará a table em csv e enviará pro webapp
    public Table ticketParaTable(){
        
        //cria as colunas da table - que devem aparecer no csv
        StringColumn colunaPlaca = StringColumn.create("placa");
        DateTimeColumn colunaHorarioEntrada = DateTimeColumn.create("entrada");
        DateTimeColumn colunaHorarioSaida = DateTimeColumn.create("saida");
        LongColumn colunaDuracaoEmMinutos = LongColumn.create("duracao_minutos");
        DoubleColumn colunaValorPago = DoubleColumn.create("valor_pago");

        //percorre a lista de TicketCheckouts e preenche as colunas
        for(TicketCheckout ticket : this.historico){
            colunaPlaca.append(ticket.getVeiculo().getPlaca().getTexto());
            colunaHorarioEntrada.append(ticket.getVeiculo().getMomentoEntrada());
            colunaHorarioSaida.append(ticket.getMomentoSaida());
            colunaDuracaoEmMinutos.append(ticket.getDuracaoEmMinutos());
            colunaValorPago.append(ticket.getValorPago());            
        }

        //cria a tabela e adiciona as colunas a ela
        Table tabela = Table.create("historico_pagamentos", colunaPlaca, colunaHorarioEntrada, colunaHorarioSaida, colunaDuracaoEmMinutos, colunaValorPago);

        return tabela;
    }

    public void limparHistorico(){
        this.historico.clear();
    }
}
