package br.edu.ufrgs.data;

import java.util.List;
import java.util.ArrayList;
import br.edu.ufrgs.model.TicketCheckout;
import java.io.FileWriter;
import java.io.IOException;

public class HistoricoRepository {
    private static HistoricoRepository instancia;
    private List<TicketCheckout> historico;
    private String ARQUIVO_HISTORICO;

    private HistoricoRepository(){
        // construtor privado impede a criação externa
        this.historico = new ArrayList<TicketCheckout>();
        this.limparHistorico();
    }

    public static HistoricoRepository getInstancia() {
        if(instancia == null) {
            instancia = new HistoricoRepository();
        }
        return instancia;
    }

    public void registrarTicket(TicketCheckout novoTicket){
        this.historico.add(novoTicket);
    }

    public void limparHistorico(){
        // resetar o arquivo ARQUIVO_HISTORICO: começa limpando a lista, e depois vai pro arquivo
        this.historico.clear();

        try(FileWriter writer = new FileWriter(ARQUIVO_HISTORICO, false)){
            System.out.println("Arquivo de histórico esvaziado com sucesso");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
