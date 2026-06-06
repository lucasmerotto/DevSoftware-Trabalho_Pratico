package br.edu.ufrgs.util;

import tech.tablesaw.api.Table;

import java.io.IOException;
import java.io.InputStream;

public class CsvUtil {

    public static Table ArquivoParaTabela(InputStream csv) throws IOException {
        if(csv == null)
            throw new IllegalArgumentException("O arquivo de entrada não pode ser nulo");
        return Table.read().csv(csv);
    }

}
