package br.edu.ufrgs.util;

import jakarta.servlet.http.HttpServletResponse;
import tech.tablesaw.api.Table;
import java.io.IOException;

public class TableUtil {

    //recebe uma Table e a envia diretamente como um arquivo CSV para o navegador do usuário.

    public static void exportarParaCsv(Table tabela, HttpServletResponse response) {
        // 1. configura os cabeçalhos HTTP para o navegador entender que é um download de arquivo
        response.setContentType("text/csv");
        response.setCharacterEncoding("UTF-8");
        response.setHeader("Content-Disposition", "attachment; filename=\"historico_estacionamento.csv\"");

        // 2. utilitário do Tablesaw escreve os dados diretamente no Stream de saída da resposta
        try {
            tabela.write().csv(response.getOutputStream());
        } catch (IOException e) {
            System.err.println("Erro ao exportar a tabela para o navegador: " + e.getMessage());
            e.printStackTrace();
        }
    }
}