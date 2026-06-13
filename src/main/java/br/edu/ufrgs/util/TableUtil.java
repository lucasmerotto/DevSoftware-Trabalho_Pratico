package br.edu.ufrgs.util;

import jakarta.servlet.http.HttpServletResponse;
import tech.tablesaw.api.Table;
import java.io.IOException;

public class TableUtil {

 /**
 * Classe utilitária responsável pela exportação de dados tabulares enviando como um
 *  .csv direto para o navegador do usuário.
 * 
 * * Fluxo:
 * 1) Recebe os dados em estrutura tabular
 * 2) Prepara a resposta HTTP configurando os cabeçalhos (headers) 
 * 3) Converte e escreve os dados tabulares diretamente no fluxo de saída (OutputStream) 
 * 4) Trata e exibe eventuais quebras de conexão ou falhas de leitura/escrita
 */

    public static void exportarParaCsv(Table tabela, HttpServletResponse response) {

        // Configura os cabeçalhos HTTP para o navegador entender que é um download de arquivo
        response.setContentType("text/csv");
        response.setCharacterEncoding("UTF-8");
        response.setHeader("Content-Disposition", "attachment; filename=\"historico_estacionamento.csv\"");

        
        try {
            // Escreve os dados diretamente no Stream de saída da resposta
            tabela.write().csv(response.getOutputStream());
        } catch (IOException e) {
            System.err.println("Erro ao exportar a tabela para o navegador: " + e.getMessage());
            e.printStackTrace();
        }
    }
}