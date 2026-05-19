import org.junit.jupiter.api.Test;
import tech.tablesaw.api.StringColumn;
import tech.tablesaw.api.Table;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class TestTablesaw {
    @Test
    public void teste_tablesaw_e_junit() {
        // cria uma coluna Placas já com uma placa dentro e cria uma tabela com essa coluna
        StringColumn coluna = StringColumn.create("Placas").append("ABC-1234");
        Table tabela = Table.create("Pátio de Teste").addColumns(coluna);

        // testa se deu tudo certo
        assertNotNull(tabela, " tabela não deveria ser nula");
        assertEquals(1, tabela.rowCount(), " tabela deveria ter 1 linha ");

        System.out.println("Se isso foi printado, funcionou");
    }
}
