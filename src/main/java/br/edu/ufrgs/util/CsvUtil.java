package br.edu.ufrgs.util;

import tech.tablesaw.api.Table;
import java.io.IOException;
import java.io.InputStream;

/**
 * Classe utilitária responsável pela manipulação e conversão de arquivos e fluxos de dados CSV.
 * 
 * * Fluxo:
 * 1) Recebe dados de leitura (InputStream) de um arquivo CSV
 * 2) Valida a consistência do arquivo de entrada
 * 3) Delega a leitura para a biblioteca externa (Tablesaw)
 * 4) Retorna os dados estruturados em formato tabular para o sistema
 */
public class CsvUtil {

    public static Table ArquivoParaTabela(InputStream csv) throws IOException {
        if(csv == null)
            throw new IllegalArgumentException("O arquivo de entrada não pode ser nulo");

        // Aciona a biblioteca Tablesaw para realizar o parse estrutural do CSV e retorna a tabela montada
        return Table.read().csv(csv);
    }

}
