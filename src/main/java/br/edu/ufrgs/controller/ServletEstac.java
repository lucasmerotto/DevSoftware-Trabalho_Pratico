package br.edu.ufrgs.controller;

import br.edu.ufrgs.model.Veiculo;  // Importação do Model
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@MultipartConfig
@WebServlet("/processa")
public class ServletEstac extends HttpServlet {

    private static List<Veiculo> lista_estacionados = new ArrayList<>();
    private static List<Veiculo> lista_completos = new ArrayList<>();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String modo = request.getParameter("modo");

        try {

            if("entrada".equals(modo)){ //usuario clicou em registrar entrada

                //puxa dados de input do jsp
                String placa = request.getParameter("placa");
                String tipo = request.getParameter("tipo");
                String datastr= request.getParameter("dataEntrada"); 
                String horastr = request.getParameter("horaEntrada"); 
                LocalDate data = LocalDate.parse(datastr);

                //fazer validacoes, criar o new veiculo e adicionar na lista_estacionados
            }

            else if("saida".equals(modo)){ //usuario clicou em registrar saida
                String placa_busca = request.getParameter("placaSaida");
                String hora_saida_str = request.getParameter("horaSaida");

                LocalTime hora_saida; //o input era opcional, se usuario nao colocou nada, pega hora atual
                if (hora_saida_str == null || hora_saida_str.isEmpty()) hora_saida = LocalTime.now();
                else hora_saida = LocalTime.parse(hora_saida_str);

                //ver se a placa digitada existe no estacionamento e validar horario 
                //excluir placa da lista_estacionados e add na lista_completos
                // calcular preço (nao sei se aqui)
            }

            else if("importacao".equals(modo)){ //usuario importou arquivo
                Part entradas_csv = request.getPart("arquivoCsv"); 
                // Usar Scanner para ler arquivo
                //fazer validacoes...
            }
            } catch (Exception e) {
                request.setAttribute("resultado", "Erro: " + e.getMessage());
        }

        int ocupados = lista_estacionados.size(); 
        double percentual = (ocupados * 100.0) / 200.0; //200 = total de vagas disponiveis

        // jsp pega esses dados para exibir
        request.setAttribute("ocupados", ocupados);
        request.setAttribute("percentual", percentual);
        request.setAttribute("lista_veiculos", lista_estacionados);

        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
            
        
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
            
        String modo = request.getParameter("modo");

        if ("exportacao".equals(modo)){
            //cria ou atualiza arquivo csv de saida

            response.setContentType("text/csv");
            response.setHeader("Content-Disposition", "attachment; filename=historico_pagamentos.csv");
            response.setCharacterEncoding("UTF-8");

            try (PrintWriter out = response.getWriter()) {
            
                out.println("Placa,Entrada,Saida,Minutos Duracao,Valor Pago");

                for (Veiculo v : lista_completos) {     //Descomentar qnd criar os getters na classe veiculo!!!
                    // out.printf("%s,%sT%s,%sT%s,%d,%.2f%n", 
                        // v.getPlaca(), 
                        // v.getDataEntrada(), 
                        // v.getHoraEntrada(),
                        // v.getDataSaida(), 
                        // v.getHoraSaida(),
                        // v.getDuracao(),
                        // v.getPreco() ); 
                }
                out.flush();
            }
            return;
        }
        //para nao correr risco de reinicializar vazia a interface
        request.setAttribute("ocupados", lista_estacionados.size());
        request.setAttribute("percentual", (lista_estacionados.size() * 100.0) / 200.0);
        request.setAttribute("lista_veiculos", lista_estacionados);

        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

}