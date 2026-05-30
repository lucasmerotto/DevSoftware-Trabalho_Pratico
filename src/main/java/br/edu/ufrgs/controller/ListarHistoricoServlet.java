package br.edu.ufrgs.controller;

import br.edu.ufrgs.data.HistoricoRepository;
import br.edu.ufrgs.util.TableUtil;
import tech.tablesaw.api.Table;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.ServletException;
import java.io.IOException;

@WebServlet("/listarHistorico")
public class ListarHistoricoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            // 1. pega a tabela com todos os TicketCheckouts da memória
            Table tabelaHistorico = HistoricoRepository.getInstancia().ticketParaTable();
            
            // 2. chama a classe utilitária que vai configurar o browser e transmitir o CSV
            TableUtil.exportarParaCsv(tabelaHistorico, response);
            
        } catch (Exception e) {
            System.err.println("Erro no processamento do servlet ListarHistoricoServlet: " + e.getMessage());
            e.printStackTrace();
            
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Erro ao gerar o arquivo de histórico.");
        }
    }

    
    //caso o botão do front-end envie a requisição via POST por engano, 
    //o servlet redireciona automaticamente para a lógica do GET.
     
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}