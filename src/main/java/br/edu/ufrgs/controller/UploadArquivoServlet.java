package br.edu.ufrgs.controller;
import br.edu.ufrgs.data.layer.EstacionamentoRepository;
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


@MultipartConfig
@WebServlet("/upload-arquivo")
public class UploadArquivoServlet extends HttpServlet {
    private final EstacionamentoRepository estacionamentoRepo = EstacionamentoRepository.getInstancia();
    //private final HistoricoRepository historicoRepo = HistoricoRepository.getInstancia();
    // eu não tenho o HistoricoRepository enquando faço isso, descomentar quando houver um merge

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        Part arquivoPart = request.getPart("arquivoCsv");

        if (arquivoPart == null || arquivoPart.getSize() == 0) {
            request.setAttribute("mensagemErro", "Por favor, selecione um arquivo válido.");
            request.getRequestDispatcher("/upload.jsp").forward(request, response);
            return;
        }

        try (InputStream fluxoArquivo = arquivoPart.getInputStream()) {

            Table tabelaDados = CsvUtil.ArquivoParaTabela(fluxoArquivo);
            this.estacionamentoRepo.carregarEstacionamento(tabelaDados);
            // Descomentar quando tiver o historico
            //this.historicoRepo.limparHistorico();

            request.setAttribute("mensagemSucesso", "Estacionamento carregado com sucesso");
        } catch (RuntimeException e) {
            request.setAttribute("mensagemErro", e.getMessage());
        } catch (Exception e) {
            request.setAttribute("mensagemErro", "Erro crítico: " + e.getMessage());
        }

        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }
}