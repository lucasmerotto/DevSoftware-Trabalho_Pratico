package br.edu.ufrgs.util;

import tech.tablesaw.api.Table;

import java.io.InputStream;

public class CsvUtil {

    public static Table ArquivoParaTabela(InputStream csv) {
        return Table.read().csv(csv);
    }

}
