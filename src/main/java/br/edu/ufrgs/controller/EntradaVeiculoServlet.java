package br.edu.ufrgs.controller;

import br.edu.ufrgs.data.EstacionamentoRepository;
import br.edu.ufrgs.model.Placa;
import br.edu.ufrgs.model.TipoVeiculo;
import br.edu.ufrgs.model.Veiculo;
import br.edu.ufrgs.logic.GerenciaEntrada;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

//servlet responsavel por registrar entrada de veiculos no estacionamento por meio do seguinte fluxo:
//1 - Recebe os dados do form de entrada
//2 - Valida os parametros recebidos e os converte
//3 - Delega a lógica de negócio pra GerenciaEntrada
//4 - Atualiza os dados no painel principal
//5 - Retorna o usuário pra pagina principal

@WebServlet("/entrada-veiculo")
public class EntradaVeiculoServlet extends HttpServlet{
    
    private GerenciaEntrada gerenciaEntrada;

    @Override
    public void init() throws ServletException{
        EstacionamentoRepository estacionamentoRepo = EstacionamentoRepository.getInstancia();

        this.gerenciaEntrada = new GerenciaEntrada(estacionamentoRepo);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException{
        try{
                //pega as entradas do form
                String placaTexto = request.getParameter("placa");
                String tipoVeiculoTexto = request.getParameter("tipo");
                String descricao = request.getParameter("descricao");
                String dataTexto = request.getParameter("dataEntrada");
                String horaTexto = request.getParameter("horaEntrada");

                //transforma no padrão do projeto
                Placa placa = new Placa(placaTexto.trim().toUpperCase());
                TipoVeiculo tipoVeiculo = TipoVeiculo.fromString(tipoVeiculoTexto);
                LocalDateTime momentoEntrada = LocalDateTime.parse(dataTexto + "T" + horaTexto);

                //aciona o gerenciaEntrada para efetivar a entrada do veiculo
                gerenciaEntrada.efetivaEntrada(placa, tipoVeiculo, momentoEntrada, descricao);

                //retorna a mensagem de sucesso caso de certo
                request.setAttribute("resultado", "Entrada registrada com sucesso para o veículo de placa " + placa.getTexto() + "!");

        } catch(IllegalArgumentException e){

            //erro de validação de negocio
            request.setAttribute("resultado", "Erro: " + e.getMessage());

        } catch (Exception e){

            //erros inesperados do sistema
            request.setAttribute("resultado", "Erro inesperado ao registrar entrada: " + e.getMessage());

        }


        List<Veiculo> veiculosAtualizados = EstacionamentoRepository.getInstancia().listarVeiculos();

        int ocupados = veiculosAtualizados.size();
        double capacidadeMax = EstacionamentoRepository.getInstancia().getCapacidade();
        double percentualOcupados = (ocupados / capacidadeMax) * 100;

        request.setAttribute("ocupados", ocupados);
        request.setAttribute("lista_veiculos", veiculosAtualizados);
        request.setAttribute("percentual", percentualOcupados);

        // redireciona de volta para a página principal
        request.getRequestDispatcher("index.jsp").forward(request, response);

    }
}
