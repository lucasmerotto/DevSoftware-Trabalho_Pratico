package br.edu.ufrgs.controller;
import br.edu.ufrgs.data.EstacionamentoRepository;
import br.edu.ufrgs.data.HistoricoRepository;
import br.edu.ufrgs.model.Veiculo;
import br.edu.ufrgs.util.CsvUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import tech.tablesaw.api.Table;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/**
 * Servlet responsável por tratar O upload do arquivo CSV contendo o dados de veículos no estacionamento.
 * 
 * Fluxo:
 * 1) Recebe o CSV enviado pelo usuário e o valida
 * 2) Transforma os dados em uma tabela
 * 3) Carrega os veículos da tabela no EstacionamentoRepository
 * 4) Limpa o histórico anterior de movimentações
 * 5) Atualiza as informações no painel principal
 * 6) Retorna o usuário para a página principal
 * 
 * @author Derick Schereder
 */
@MultipartConfig
@WebServlet("/upload-arquivo")
public class UploadArquivoServlet extends HttpServlet {
    private final EstacionamentoRepository estacionamentoRepo = EstacionamentoRepository.getInstancia();
    private final HistoricoRepository historicoRepo = HistoricoRepository.getInstancia();

/**
 * Processa o envio do arquivo CSV contendo os dados do estacionamento.
 * 
 * O CSV enviado é validado e seus dados são transformados em formato tabular,
 * que é utilizado na hora de reconstruir o estado atual do estacionamento.
 * Após o fim do processamento do CSV, são atualizados os dados na tela principal.
 * 
 * @param request requisição HTTP contendo o arquivo enviado
 * @param response resposta HTTP para encaminhar o usuário para a página principal
 * @throws ServletException caso ocorra erro interno no servlet
 * @throws IOException caso ocorra erro de entrada ou saída
 */
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        Part arquivoPart = request.getPart("arquivoCsv");

        if (arquivoPart == null || arquivoPart.getSize() == 0) {
            request.setAttribute("mensagemErro", "Por favor, selecione um arquivo válido.");
            request.getRequestDispatcher("/index.jsp").forward(request, response);
            return;
        }

        try (InputStream fluxoArquivo = arquivoPart.getInputStream()) {

            Table tabelaDados = CsvUtil.ArquivoParaTabela(fluxoArquivo);
            estacionamentoRepo.carregarEstacionamento(tabelaDados);
            historicoRepo.limparHistorico();

            List<Veiculo> veiculosAtualizados = estacionamentoRepo.listarVeiculos();

            int totalOcupados = veiculosAtualizados.size();
            double capacidadeMax = estacionamentoRepo.getCapacidade();
            double percentualOcupacao = (totalOcupados / capacidadeMax) * 100;

            // Injeta os atributos que os cards do JSP precisam para renderizar o painel e os gráficos
            request.setAttribute("lista_veiculos", veiculosAtualizados);
            request.setAttribute("ocupados", totalOcupados);
            request.setAttribute("percentual", percentualOcupacao);


            request.setAttribute("mensagemSucesso", "Estacionamento carregado com sucesso");
        } catch (RuntimeException e) {
            request.setAttribute("mensagemErro", e.getMessage());
        } catch (Exception e) {
            request.setAttribute("mensagemErro", "Erro crítico: " + e.getMessage());
        }

        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }
}