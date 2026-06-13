<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="br.edu.ufrgs.model.Veiculo" %> 
<%@ page import="java.util.List" %>

<%--
 * Interface do projeto gerada no Stich e adaptada/integrada por Izadora Candotti
 *
 * * Responsabilidades:
 * 1) Pega e exibe mensagens de feedback (sucesso/erro) vindas dos Servlets
 * 2) Mostra grafico de ocupação do pátio em tempo real
 * 3) Disponibiliza os formulários para registro de entrada e saída 
*  4) Disponibiliza campos de importação de csv com dados de entrada e exportação de csv com histórico de saída
 * 5) Exibe lista dos últimos veículos estacionados 
 --%>

<!DOCTYPE html>
<html class="light" lang="pt-BR">
<head>
    <meta charset="utf-8">
    <meta content="width=device-width, initial-scale=1.0" name="viewport">
    <title>ParkControl - Sistema de Estacionamento</title>
    <script src="https://cdn.tailwindcss.com?plugins=forms,container-queries"></script>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700;800&display=swap" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Material+Symbols+Outlined:wght,FILL@100..700,0..1&display=swap" rel="stylesheet">
    
    <script id="tailwind-config">
        tailwind.config = {
            darkMode: "class",
            theme: {
                extend: {
                    colors: {
                        // Cor principal
                        primary: "#7e22ce", 
                        
                        laranja: {
                            100: "#ffebd6", 
                            500: "#FE8330", 
                            600: "#E6762B", 
                            700: "#CC6926", 
                            800: "#8c4210"  
                        },
                        
                        purple: {
                            600: "#7e22ce", 
                            700: "#5b21b6" 
                        },
                        
                        // Paleta de vermelho (para mensagens de erro)
                        red: {
                            100: "#fee2e2", 
                            200: "#fecaca", 
                            800: "#991b1b"  
                        },
                        
                        // Paleta de verde (para mensagens de sucesso)
                        green: {
                            100: "#dcfce7",
                            200: "#bbf7d0", 
                            800: "#166534" 
                        }
                    } 
                }
            }
        }
    </script>
    <style>
        .material-symbols-outlined {
            font-variation-settings: 'FILL' 0, 'wght' 400, 'GRAD' 0, 'opsz' 24;
            vertical-align: middle;
        }
        body { font-family: 'Inter', sans-serif; }
    </style>
</head>

<body class="bg-slate-50 text-slate-900 min-h-screen flex flex-col">

    <header class="bg-white dark:bg-slate-900 sticky top-0 z-50 flex items-center justify-between px-6 h-16 w-full max-w-none mx-auto border-b border-slate-200 dark:border-slate-800 shadow-sm font-['Inter'] antialiased">
        <div class="flex items-center gap-8">
            <div class="text-xl font-bold tracking-tight text-primary">ParkControl</div>
            <nav class="hidden md:flex items-center gap-6 h-full"></nav>
        </div>
        <div class="flex items-center gap-4">
            <button class="p-2 rounded-full transition-colors duration-200 hover:bg-slate-50 dark:hover:bg-slate-800 cursor-pointer active:opacity-80 text-slate-600 dark:text-slate-400">
                <span class="material-symbols-outlined">help_outline</span>
            </button>
            <button class="p-2 rounded-full transition-colors duration-200 hover:bg-slate-50 dark:hover:bg-slate-800 cursor-pointer active:opacity-80 text-slate-600 dark:text-slate-400">
                <span class="material-symbols-outlined">account_circle</span>
            </button>
        </div>
    </header>

    <main class="flex-grow p-6 lg:p-8 max-w-7xl mx-auto w-full">

        <% 
            String resultado = (String) request.getAttribute("resultado");
            if (resultado != null && !resultado.isEmpty()) { 
                boolean isErro = resultado.toLowerCase().contains("erro");
                String bgClass = isErro ? "bg-red-100 text-red-800 border-red-200" : "bg-green-100 text-green-800 border-green-200";
                String icon = isErro ? "error" : "check_circle";
        %>
            <div class="mb-6 p-4 rounded-xl border <%= bgClass %> flex items-center gap-3 shadow-sm animate-pulse">
                <span class="material-symbols-outlined"><%= icon %></span>
                <span class="font-medium text-sm"><%= resultado %></span>
            </div>
        <% } %>

        <div class="grid grid-cols-1 lg:grid-cols-12 gap-8 items-stretch">
            
            <div class="lg:col-span-5 flex flex-col gap-8 h-full">

                <%
                    Object pAttr = request.getAttribute("percentual");
                    Object oAttr = request.getAttribute("ocupados");

                    int cVal = br.edu.ufrgs.data.EstacionamentoRepository.getInstancia().getCapacidade();

                    double pVal = (pAttr != null) ? Double.parseDouble(pAttr.toString()) : 0.0;
                    int oVal = (oAttr != null) ? Integer.parseInt(oAttr.toString()) : 0;

                    double circleOffset = 471.2 - (471.2 * (pVal / 100.0));
                %>

                <section class="bg-white rounded-xl shadow-sm border border-slate-200 flex flex-col items-center justify-center relative overflow-hidden p-4">
                    <div class="absolute top-0 left-0 w-1 h-full bg-laranja-500"></div>
                    <h2 class="text-slate-500 font-semibold text-xs uppercase tracking-wider mb-2 self-start">Ocupação Atual</h2>
                    
                    <div class="relative flex items-center justify-center w-56 h-56">
                        <svg class="w-full h-full transform -rotate-90" viewBox="0 0 160 160">
                            <circle class="text-slate-100" cx="80" cy="80" fill="transparent" r="75" stroke="currentColor" stroke-width="8"></circle>
                            <circle class="text-laranja-500" cx="80" cy="80" fill="transparent" r="75" 
                                    stroke="currentColor" 
                                    stroke-width="8"
                                    stroke-dasharray="471.2" 
                                    stroke-dashoffset="<%= circleOffset %>">
                            </circle>
                        </svg>
                        
                        <div class="absolute inset-0 flex flex-col items-center justify-center">
                            <span class="text-4xl font-extrabold text-slate-800">
                                <%= (int)pVal %>%
                            </span>
                            <span class="text-slate-500 text-xs font-medium">
                                <%= oVal %> / <%=cVal%> Vagas
                            </span>
                        </div>
                    </div>
                </section>

                <section class="bg-white p-6 rounded-xl border border-slate-200 shadow-sm flex flex-col justify-center">
                    <div class="flex items-center gap-3 mb-3">
                        <span class="material-symbols-outlined text-primary">upload_file</span>
                        <h3 class="font-bold text-slate-800 text-2xl">Importar Dados</h3>
                    </div>
                    <p class="text-xs text-slate-500 mb-4 text-pretty">
                        Importe registros de veículos que já estão estacionados (.csv).
                    </p>
                    <% if (request.getAttribute("mensagemErro") != null) { %>
                        <div class="mt-4 p-3 bg-red-100 text-red-700 text-sm rounded-lg border border-red-200">
                            <%= request.getAttribute("mensagemErro") %>
                        </div>
                    <% } %>

                    <% if (request.getAttribute("mensagemSucesso") != null) { %>
                        <div class="mt-4 p-3 bg-green-100 text-green-700 text-sm rounded-lg border border-green-200">
                            <%= request.getAttribute("mensagemSucesso") %>
                        </div>
                    <% } %>
                    <form action="upload-arquivo" method="post" enctype="multipart/form-data" class="flex flex-col">
                            <input type="hidden" name="modo" value="importar">
                            <label class="border-2 border-dashed border-slate-300 rounded-lg p-4 flex flex-col items-center justify-center gap-2 bg-slate-50 hover:bg-slate-100 transition-colors cursor-pointer group">
                                <span class="material-symbols-outlined text-slate-400 group-hover:text-laranja-500 transition-colors text-2xl">cloud_upload</span>
                                <span class="text-[10px] font-medium text-slate-600 text-center">Selecionar arquivo CSV</span>
                                <input type="file" name="arquivoCsv" accept=".csv" class="hidden" onchange="this.form.submit()">
                            </label>
                        </form>
                </section>

                <section class="bg-white rounded-xl border border-slate-200 shadow-sm overflow-hidden flex flex-col">
                    <div class="p-4 border-b border-slate-200 flex items-center justify-between">
                        <h3 class="font-bold text-sm text-slate-800 flex items-center gap-2">
                            <span class="material-symbols-outlined text-primary text-xl">history</span>
                            Últimas Entradas
                        </h3>
                    </div>
                    <div class="max-h-[400px] overflow-y-auto">
                            <table class="w-full text-left">
                            <thead class="bg-slate-50 text-[10px] font-bold text-slate-500 uppercase tracking-wider">
                                <tr>
                                    <th class="px-6 py-3">Placa</th>
                                    <th class="px-6 py-3">Status</th>
                                </tr>
                            </thead>
                            <tbody class="divide-y divide-slate-200">
                                <% 
                                    List<Veiculo> lista = (List<Veiculo>) request.getAttribute("lista_veiculos"); 
                                    if (lista != null && !lista.isEmpty()) {
                                        for (Veiculo v : lista) {
                                %>
                                <tr class="hover:bg-slate-50 transition-colors">
                                    <td class="px-6 py-3">
                                        <span class="bg-slate-100 text-slate-800 px-2 py-0.5 rounded font-mono text-xs border border-slate-200">
                                            <%= v.getTextoPlaca() %> </span>
                                    </td>
                                    <td class="px-6 py-3">
                                        <span class="inline-flex items-center gap-1 px-2 py-0.5 rounded-full text-[10px] font-medium bg-laranja-100 text-laranja-800">
                                            <span class="w-1.5 h-1.5 rounded-full bg-laranja-500"></span> 
                                            No Pátio </span>
                                    </td>
                                </tr>
                                <% 
                                        } 
                                    } else { 
                                %>
                                <tr>
                                    <td colspan="2" class="px-6 py-8 text-center text-slate-400 text-xs italic">
                                        Nenhum veículo no pátio no momento.
                                    </td>
                                </tr>
                                <% } %>
                            </tbody>
                        </table>
                    </div>
                </section>
            </div> 

            <div class="lg:col-span-7 flex flex-col gap-8 h-full">

                <section class="bg-white p-8 rounded-xl shadow-sm border border-slate-200">
                    <div class="flex items-center justify-between mb-8">
                        <div class="flex items-center gap-3">
                            <span class="material-symbols-outlined text-primary text-2xl" style="font-variation-settings: 'FILL' 1, 'wght' 700;">add_circle</span>
                            <h2 class="text-2xl font-bold text-slate-800">Registrar Veículo</h2>
                        </div>
                    </div>

                    <form action="entrada-veiculo" method="post" class="space-y-8">
                        <input type="hidden" name="modo" value="entrada"> 
                        <div class="grid grid-cols-1 md:grid-cols-2 gap-x-8 gap-y-8">

                            <div class="space-y-3">
                                <label class="text-sm font-bold text-slate-600">Placa do Veículo</label>
                                <div class="relative">
                                    <input name="placa" class="w-full bg-slate-50 border border-slate-200 rounded-xl p-4 text-2xl font-bold tracking-widest text-slate-800 focus:ring-2 focus:ring-laranja-500 outline-none transition-all uppercase" placeholder="ABC-1234" type="text" required>
                                    <span class="material-symbols-outlined absolute right-4 top-1/2 -translate-y-1/2 text-slate-400">award_star</span>
                                </div>
                            </div>

                            <div class="space-y-3">
                                <label class="text-sm font-bold text-slate-600">Tipo de Veículo</label>
                                <input type="hidden" name="tipo" id="tipoVeiculo" value="Carro">
                                <div class="flex gap-4 bg-slate-50 p-1.5 rounded-xl h-[68px] border border-slate-200">
                                    <button id="btnCarro" onclick="selecionarTipo('Carro')" class="flex-1 flex items-center justify-center gap-2 bg-white rounded-lg shadow-sm border border-laranja-200 text-laranja-600 font-bold transition-all animate-none" type="button">
                                        <span class="material-symbols-outlined" style="font-variation-settings: 'FILL' 1;">directions_car</span>
                                        Carro
                                    </button>
                                    <button id="btnMoto" onclick="selecionarTipo('Moto')" class="flex-1 flex items-center justify-center gap-2 text-slate-600 font-bold transition-all" type="button">
                                        <span class="material-symbols-outlined" style="font-variation-settings: 'FILL' 1;">motorcycle</span>
                                        Moto
                                    </button>
                                </div>
                            </div>

                            <div class="space-y-3">
                                <label class="text-sm font-bold text-slate-600">Data de Entrada</label>
                                <div class="relative">
                                    <input name="dataEntrada" class="w-full bg-slate-50 border border-slate-200 rounded-xl p-4 text-lg font-semibold text-slate-800 focus:ring-2 focus:ring-laranja-500 outline-none transition-all" type="date" required>
                                </div>
                            </div>

                            <div class="space-y-3">
                                <label class="text-sm font-bold text-slate-600">Hora de Entrada</label>
                                <div class="relative">
                                    <input name="horaEntrada" class="w-full bg-slate-50 border border-slate-200 rounded-xl p-4 text-lg font-semibold text-slate-800 focus:ring-2 focus:ring-laranja-500 outline-none transition-all" type="time" required>
                                </div>
                            </div>
                            <div class="space-y-3 md:col-span-2">
                                                <label class="text-sm font-bold text-slate-600">Descrição do Veículo</label>
                                                <div class="relative">
                                                    <input name="descricao" class="w-full bg-slate-50 border border-slate-200 rounded-xl p-4 text-lg font-semibold text-slate-800 focus:ring-2 focus:ring-laranja-500 outline-none transition-all" placeholder="Descrição do veículo" type="text" required>
                                                    <span class="material-symbols-outlined absolute right-4 top-1/2 -translate-y-1/2 text-slate-400">edit_note</span>
                                                </div>
                                            </div>
                        </div>

                        <div class="flex gap-4 pt-4">
                            <button class="flex-[3] bg-purple-600 hover:bg-purple-700 text-white py-4 rounded-xl font-bold text-lg flex items-center justify-center gap-3 shadow-md transition-all active:scale-[0.98]" type="submit">
                                <span class="material-symbols-outlined" style="font-variation-settings: 'FILL' 0, 'wght' 600;">check_circle</span>
                                Confirmar Entrada
                            </button>
                            <button class="flex-1 bg-white border border-slate-300 text-slate-700 py-4 rounded-xl font-bold text-lg hover:bg-slate-50 transition-all" type="reset">
                                Limpar
                            </button>
                        </div>
                    </form>
                </section>

                <script>
                function selecionarTipo(tipo) {
                    document.getElementById('tipoVeiculo').value = tipo;
                    const btnCarro = document.getElementById('btnCarro');
                    const btnMoto = document.getElementById('btnMoto');
                    
                    if(tipo === 'Carro') {
                        btnCarro.className = "flex-1 flex items-center justify-center gap-2 bg-white rounded-lg shadow-sm border border-laranja-200 text-laranja-600 font-bold transition-all";
                        btnMoto.className = "flex-1 flex items-center justify-center gap-2 text-slate-600 font-bold transition-all";
                    } else {
                        btnMoto.className = "flex-1 flex items-center justify-center gap-2 bg-white rounded-lg shadow-sm border border-laranja-200 text-laranja-600 font-bold transition-all";
                        btnCarro.className = "flex-1 flex items-center justify-center gap-2 text-slate-600 font-bold transition-all";
                    }
                }
                </script>

                <section class="bg-white p-8 rounded-xl shadow-sm border border-slate-200">
                    <div class="flex items-center gap-3 mb-8">
                        <span class="material-symbols-outlined text-laranja-600 text-2xl" style="font-variation-settings: 'FILL' 1, 'wght' 700;">logout</span>
                        <h2 class="text-2xl font-bold text-slate-800">Registrar Saída</h2>
                    </div>

                    <form action="saida-veiculo" method="post" class="space-y-6">
                        <div class="grid grid-cols-1 md:grid-cols-2 gap-8">
         
                            <div class="space-y-3">
                                <label class="text-sm font-bold text-slate-600">Placa do Veículo</label>
                                <div class="relative">
                                    <input name="placaSaida" class="w-full bg-slate-50 border border-slate-200 rounded-xl p-4 text-xl font-bold tracking-widest text-slate-800 focus:ring-2 focus:ring-laranja-500 outline-none transition-all uppercase" placeholder="ABC-1234" type="text" required>
                                    <span class="material-symbols-outlined absolute right-4 top-1/2 -translate-y-1/2 text-slate-400">search</span>
                                </div>
                            </div>

                            <div class="space-y-3">
                                <label class="text-sm font-bold text-slate-600">Horário de Saída <span class="font-normal text-xs opacity-70">(Opcional)</span></label>
                                <div class="relative">
                                    <input name="horaSaida" class="w-full bg-slate-50 border border-slate-200 rounded-xl p-4 text-lg font-semibold text-slate-800 focus:ring-2 focus:ring-laranja-500 outline-none transition-all" type="time">
                                    <span class="material-symbols-outlined absolute right-4 top-1/2 -translate-y-1/2 text-slate-400">schedule</span>
                                </div>
                            </div>
                        </div>

                        <button class="w-full bg-laranja-600 hover:bg-laranja-700 text-white py-4 rounded-xl font-bold text-lg flex items-center justify-center gap-3 shadow-md transition-all active:scale-[0.98]" type="submit">
                            <span class="material-symbols-outlined" style="font-variation-settings: 'FILL' 0, 'wght' 600;">output</span>
                            Confirmar Saída
                        </button>
                    </form>
                </section>

                <section class="bg-white p-6 rounded-xl border border-slate-200 shadow-sm">
                    <div class="flex flex-col md:flex-row items-center justify-between gap-4">
                        <div class="flex items-center gap-3">
                            <span class="material-symbols-outlined text-purple-600 text-2xl" style="font-variation-settings: 'FILL' 1;">receipt_long</span>
                            <div>
                                <h3 class="font-bold text-slate-800 text-2xl leading-tight">Histórico de Checkouts</h3>
                                <p class="text-xs text-slate-500">Gere ou atualize o CSV com os registros finalizados do dia.</p>
                            </div>
                        </div>
                        
                        <form action="listarHistorico" method="get">
                            <button type="submit" class="bg-purple-600 hover:bg-purple-700 text-white px-6 py-3 rounded-xl font-bold flex items-center gap-2 transition-colors shadow-md whitespace-nowrap">
                                <span class="material-symbols-outlined text-sm">download</span>
                                Exportar Histórico
                            </button>
                        </form>
                    </div>
                </section>
            </div>
        </div>

        <footer class="bg-white w-full py-8 px-6 mt-auto flex flex-col md:flex-row items-center justify-between gap-4 border-t border-slate-200 font-['Inter'] text-sm">
            <div class="flex items-center gap-2 font-bold text-slate-900 tracking-wide">
                <span class="material-symbols-outlined text-primary" style="font-variation-settings: 'FILL' 1;">local_parking</span>
                ParkControl
            </div>
            <div class="text-slate-500 text-xs md:text-sm text-center md:text-right">
                © 2026 Trabalho Final • Desenvolvimento de Software
            </div>
        </footer>
    </main>
</body>
</html>