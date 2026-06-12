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
/**
 * Servlet responsavel por exportar o histórico do estacionamento
 * em formato CSV.
 * 
 * Fluxo de execução:
 * 1) Pega a tabela com todos os TicketCheckouts da memória
 * 2) Chama a classe utilitária que vai configurar o browser e transmitir o CSV
 *  
 * @author Deborah Ferreira
 */
@WebServlet("/listarHistorico")
public class ListarHistoricoServlet extends HttpServlet {

/**
 * Processa a solicitação de exportação do histórico.
 * 
 * Recupera os registros no HistoricoRepository, gera uma tabela e retorna um CSV.
 * 
 * @param request Requisição HTTP recebida
 * @param response Resposta HTTP pra transmitir o arquivo CSV
 * @throws ServletException caso ocorra erro no servlet
 * @throws IOException caso ocorra erro de entrada ou saída 
 */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            Table tabelaHistorico = HistoricoRepository.getInstancia().ticketParaTable();
            
            TableUtil.exportarParaCsv(tabelaHistorico, response);
            
        } catch (Exception e) {
            System.err.println("Erro no processamento do servlet ListarHistoricoServlet: " + e.getMessage());
            e.printStackTrace();
            
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Erro ao gerar o arquivo de histórico.");
        }
    }

    
/**
 * Redireciona requisições POST para a mesma lógica das requisições GET.
 * 
 * Isso garante que, mesmo que o botão do front-end envie a requisição via POST
 * por engano, o servlet consiga redirecionar automaticamente para a lógica do GET.
 * 
 * @param request requisição HTTP recebida
 * @param response resposta HTTP enviada ao cliente
 * @throws ServletException caso ocorra erro no servlet
 * @throws IOException caso ocorra erro de entrada ou saida
 */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}