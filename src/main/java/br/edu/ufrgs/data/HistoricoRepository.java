package br.edu.ufrgs.data;

import br.edu.ufrgs.model.TicketCheckout;
import java.util.List;
import java.util.ArrayList;
import tech.tablesaw.api.Table;
import tech.tablesaw.api.StringColumn;
import tech.tablesaw.api.DateTimeColumn;
import tech.tablesaw.api.LongColumn;
import tech.tablesaw.api.DoubleColumn;

/**
 * Repositorio responsável pelo armazenamento e gerenciamento do histórico 
 * de saídas (checkouts) do estacionamento.
 * 
 * * Responsabilidades:
 * 1) Mantém em memória a lista de todos os tickets gerados após a saída dos veículos;
 * 2) Regitra tickets
 * 3) Permite consulta de quantidade de tickets;
 * 4) Converte dados do histórico em uma Tabela para ser exportada em CSV
 * 
 * * @author Deborah Ferreira
 */

public class HistoricoRepository {
    private static HistoricoRepository instancia;
    private List<TicketCheckout> historico;

    // Construtor privado impede a criação externa
    private HistoricoRepository(){
    
        this.historico = new ArrayList<TicketCheckout>();
    }

    /**
     * Recupera ou cria a instância única do repositório de histórico.
     * @return instância ativa de HistoricoRepository
     */
    public static HistoricoRepository getInstancia() {
        if(instancia == null) {
            instancia = new HistoricoRepository();
        }
        return instancia;
    }

    /**
     * Registra e salva um novo ticket na lista de histórico do sistema.
     * @param novoTicket objeto contendo dados da saída do veículo (placa, horários e valor)
     */
    public void registrarTicket(TicketCheckout novoTicket){
        this.historico.add(novoTicket);
    }

    /**
     * Retorna o total de tickets registrados no histórico até o momento.
     * Facilita os testes
     * @return número inteiro representando o tamanho da lista
     */
    public int getSize(){
        return this.historico.size();
    }

   
    /**
     * Transforma a lista de tickets do histórico em uma Table;
     * Prepara as colunas com suas respectivas tipagens e preenche os dados iterando sobre a lista 
     * de checkouts. Essa conversão facilita o trabalho do servlet que precisarea transformar 
     * os dados em arquivos CSV.
     * * @return objeto Table contendo as colunas de placa, entrada, saída, duração e valor pago
     */
    public Table ticketParaTable(){
        
        // Cria as colunas da tabela que aparecerão no csv
        StringColumn colunaPlaca = StringColumn.create("placa");
        DateTimeColumn colunaHorarioEntrada = DateTimeColumn.create("entrada");
        DateTimeColumn colunaHorarioSaida = DateTimeColumn.create("saida");
        LongColumn colunaDuracaoEmMinutos = LongColumn.create("duracao_minutos");
        DoubleColumn colunaValorPago = DoubleColumn.create("valor_pago");

        // Percorre a lista do histórico preenchendo as colunas com os dados de cada ticket
        for(TicketCheckout ticket : this.historico){
            colunaPlaca.append(ticket.getVeiculo().getPlaca().getTexto());
            colunaHorarioEntrada.append(ticket.getVeiculo().getMomentoEntrada());
            colunaHorarioSaida.append(ticket.getMomentoSaida());
            colunaDuracaoEmMinutos.append(ticket.getDuracaoEmMinutos());
            colunaValorPago.append(ticket.getValorPago());            
        }

        // Cria a tabela e adiciona as colunas a ela
        Table tabela = Table.create
        ("historico_pagamentos", colunaPlaca, colunaHorarioEntrada, colunaHorarioSaida, colunaDuracaoEmMinutos, colunaValorPago);

        return tabela;
    }

    /**
     * Limpa todos os registros salvos na lista de histórico.
     */
    public void limparHistorico(){
        this.historico.clear();
    }
}
