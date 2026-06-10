package br.edu.ufrgs.data;

import br.edu.ufrgs.model.Placa;
import br.edu.ufrgs.model.TipoVeiculo;
import br.edu.ufrgs.model.Veiculo;
import tech.tablesaw.api.Row;
import tech.tablesaw.api.Table;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class EstacionamentoRepository {
    private static EstacionamentoRepository instancia;
    private final Map<String, Veiculo> patio;
    private final int CAPACIDADE_MAXIMA;

    private EstacionamentoRepository() {
        this.patio = new ConcurrentHashMap<>();
        this.CAPACIDADE_MAXIMA = 200;
    }
    public static EstacionamentoRepository getInstancia(){
        if(instancia == null)
            instancia = new EstacionamentoRepository();
        return instancia;
    }

    public int getCapacidade(){
        return CAPACIDADE_MAXIMA;
    }

    public int getNumeroVeiculos(){
        return patio.size();
    }

    public void registrarEntrada(Veiculo veiculo) {
        if (veiculo == null || veiculo.getPlaca() == null || veiculo.getTextoPlaca() == null)
            return;
        String chavePlaca = veiculo.getTextoPlaca();
        if (patio.containsKey(chavePlaca))
            throw new IllegalArgumentException("Já existe um veículo com esta placa no pátio");
        this.patio.put(chavePlaca, veiculo);
    }

    public Veiculo removerVeiculo(Placa placa) {
        if (placa == null || placa.getTexto() == null)
            return null;
        return this.patio.remove(placa.getTexto());
    }


    public Veiculo buscarPorPlaca(Placa placa) {
        if (placa == null || placa.getTexto() == null)
            return null;
        return this.patio.get(placa.getTexto());
    }

    public boolean existeVeiculo(Placa placa) {
        if (placa == null || placa.getTexto() == null)
            return false;

        return this.patio.containsKey(placa.getTexto());
    }

    public void limparEstacionamento() {
        this.patio.clear();
    }

    public List<Veiculo> listarVeiculos() {
        return new ArrayList<>(this.patio.values());
    }

    public void carregarEstacionamento(Table est) {
        if (est == null || est.isEmpty()) {
            throw new IllegalArgumentException("A tabela de dados não pode ser nula ou vazia.");
        }
        Map<String, Veiculo> patioTemp = new ConcurrentHashMap<>();

        if (est.rowCount() > CAPACIDADE_MAXIMA)
            throw new RuntimeException("Falha no upload: O arquivo contém " + est.rowCount() +
                    " veículos, mas a capacidade máxima é de " + CAPACIDADE_MAXIMA + " vagas.");

        try {
            // lê a Table e vai adicionando veículo por veículo em um HashMap temporário (caso dê erro não estraga o HashMap certo)
            for (Row linha : est) {
                String placaStr = linha.getString("placa");
                String tipoStr = linha.getString("tipo");
                String descricao = linha.getString("descricao");
                LocalDateTime momentoEntrada = linha.getDateTime("entrada");

                Placa placa = new Placa(placaStr);
                TipoVeiculo tipo = TipoVeiculo.fromString(tipoStr);

                Veiculo veiculo = new Veiculo(
                        placa,
                        tipo,
                        momentoEntrada,
                        descricao);

                patioTemp.put(placa.getTexto(), veiculo);
            }
            // se a leitura funcionou, troca o estacionamento antigo pelo novo
            this.limparEstacionamento();
            this.patio.putAll(patioTemp);

        } catch (Exception e) {
            e.printStackTrace();

            throw new RuntimeException("Falha ao ler dados da tabela: " + e.getMessage());
        }
    }
}



