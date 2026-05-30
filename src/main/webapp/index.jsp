<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="br.edu.ufrgs.model.Veiculo" %> 
<%@ page import="java.util.List" %>

<!-- Front gerado com o Stitch -->
<!-- Botoes para integrar com o servlet-->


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
                    "colors": {
                        "primary": "#1978e5",
                        // ... adicionar cores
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

<body class="bg-background text-on-background min-h-screen flex flex-col">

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

        <!--mensagem de erro ou de sucesso-->
        <% 
            String resultado = (String) request.getAttribute("resultado");
            if (resultado != null && !resultado.isEmpty()) { 
                // Verifica se a mensagem é um erro para mudar a cor para vermelho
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

<!-- Ocupacao Card -->
<%
    // Preparacao (transforma null em zero para aparecer no circulo)
    Object pAttr = request.getAttribute("percentual");
    Object oAttr = request.getAttribute("ocupados");

    double pVal = (pAttr != null) ? Double.parseDouble(pAttr.toString()) : 0.0;
    int oVal = (oAttr != null) ? Integer.parseInt(oAttr.toString()) : 0;

    // Cálculo do preenchimento do círculo
    double circleOffset = 471.2 - (471.2 * (pVal / 100.0));
%>

<section class="bg-surface-container-lowest rounded-xl shadow-sm border border-outline-variant flex flex-col items-center justify-center relative overflow-hidden flex-1 p-4">
    <div class="absolute top-0 left-0 w-1 h-full bg-primary"></div>
    <h2 class="text-on-surface-variant font-semibold text-xs uppercase tracking-wider mb-2 self-start">Ocupação Atual</h2>
    
    <div class="relative flex items-center justify-center w-56 h-56">
        <svg class="w-full h-full transform -rotate-90" viewBox="0 0 160 160">
            <circle class="text-surface-container-high" cx="80" cy="80" fill="transparent" r="75" stroke="currentColor" stroke-width="8"></circle>
            <circle class="text-primary-container" cx="80" cy="80" fill="transparent" r="75" 
                    stroke="currentColor" 
                    stroke-width="8"
                    stroke-dasharray="471.2" 
                    stroke-dashoffset="<%= circleOffset %>">
            </circle>
        </svg>
        
        <div class="absolute inset-0 flex flex-col items-center justify-center">
            <span class="text-4xl font-extrabold text-on-surface">
                <%= (int)pVal %>%
            </span>
            <span class="text-on-surface-variant text-xs font-medium">
                <%= oVal %> / 200 Vagas
            </span>
        </div>
    </div>
</section>


<!-- Importacao Card -->
<section class="bg-surface-container-lowest p-6 rounded-xl border border-outline-variant shadow-sm flex-1 flex flex-col justify-center">
    <div class="flex items-center gap-3 mb-3">
        <span class="material-symbols-outlined text-primary">upload_file</span>
        <h3 class="font-bold text-on-surface text-2xl">Importar Dados</h3>
    </div>
    <p class="text-xs text-on-surface-variant mb-4 text-pretty">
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
    <form action="upload-arquivo" method="post" enctype="multipart/form-data" class="flex flex-col flex-grow">       <!--para receber o arquivo-->
        <input type="hidden" name="modo" value="importar"> <label class="border-2 border-dashed border-outline-variant rounded-lg p-4 flex flex-col items-center justify-center gap-2 bg-surface-bright hover:bg-surface-container transition-colors cursor-pointer group flex-grow">
            <span class="material-symbols-outlined text-outline group-hover:text-primary transition-colors text-2xl">cloud_upload</span>
            <span class="text-[10px] font-medium text-on-surface-variant text-center">Selecionar arquivo CSV</span>
            
            <input type="file" name="arquivoCsv" accept=".csv" class="hidden" onchange="this.form.submit()">    <!--abre janela para escolher arqv-->
        </label>
    </form>
</section>

<!-- Ultimas Entradas Card -->
<section class="bg-surface-container-lowest rounded-xl border border-outline-variant shadow-sm overflow-hidden flex-1 flex flex-col">
    <div class="p-4 border-b border-outline-variant flex items-center justify-between">
        <h3 class="font-bold text-sm text-on-surface flex items-center gap-2">
            <span class="material-symbols-outlined text-primary text-xl">history</span>
            Últimas Entradas
        </h3>
    </div>
    <div class="overflow-x-auto flex-grow">
        <table class="w-full text-left">
            <thead class="bg-surface-container-low text-[10px] font-bold text-on-surface-variant uppercase tracking-wider">
                <tr>
                    <th class="px-6 py-3">Placa</th>
                    <th class="px-6 py-3">Status</th>
                </tr>
            </thead>
            <tbody class="divide-y divide-outline-variant">
                <% 
                    // pega a lista que o Servlet enviou
                    List<Veiculo> lista = (List<Veiculo>) request.getAttribute("lista_veiculos"); 
                    
                    if (lista != null && !lista.isEmpty()) {
                        for (Veiculo v : lista) {
                %>
                <tr class="hover:bg-surface-bright transition-colors">
                    <td class="px-6 py-3">
                        <span class="bg-surface-container text-on-surface px-2 py-0.5 rounded font-mono text-xs border border-outline-variant">
                            <%= v.getPlaca() %> </span>
                    </td>
                    <td class="px-6 py-3">
                        <span class="inline-flex items-center gap-1 px-2 py-0.5 rounded-full text-[10px] font-medium bg-green-100 text-green-800">
                            <span class="w-1.5 h-1.5 rounded-full bg-green-500"></span> 
                            No Pátio </span>
                    </td>
                </tr>
                <% 
                        } 
                    } else { 
                %>
                <!-- se a lista esteja vazia-->
                <tr>
                    <td colspan="2" class="px-6 py-8 text-center text-on-surface-variant text-xs italic">
                        Nenhum veículo no pátio no momento.
                    </td>
                </tr>
                <% } %>
            </tbody>
        </table>
    </div>
</section>

</div> <div class="lg:col-span-7 flex flex-col gap-8 h-full">

<!-- Registrar Veículo Card -->

<section class="bg-surface-container-lowest p-8 rounded-xl shadow-sm border border-outline-variant">
    <div class="flex items-center justify-between mb-8">
        <div class="flex items-center gap-3">
            <span class="material-symbols-outlined text-primary-container text-2xl" style="font-variation-settings: 'FILL' 1, 'wght' 700;">add_circle</span>
            <h2 class="text-2xl font-bold text-on-surface">Registrar Veículo</h2>
        </div>
    </div>

    <form action="processa" method="post" class="space-y-8">        <!--formulario de entrada-->
        <input type="hidden" name="modo" value="entrada"> <div class="grid grid-cols-1 md:grid-cols-2 gap-x-8 gap-y-8">

            <div class="space-y-3">
                <label class="text-sm font-bold text-on-surface-variant">Placa do Veículo</label>
                <div class="relative">
                    <input name="placa" class="w-full bg-surface-container-low border-none rounded-xl p-4 text-2xl font-bold tracking-widest text-on-surface focus:ring-2 focus:ring-primary outline-none transition-all uppercase" placeholder="ABC-1234" type="text" required>
                    <span class="material-symbols-outlined absolute right-4 top-1/2 -translate-y-1/2 text-on-surface-variant">award_star</span>
                </div>
            </div>

            <div class="space-y-3">
                <label class="text-sm font-bold text-on-surface-variant">Tipo de Veículo</label>
                <input type="hidden" name="tipo" id="tipoVeiculo" value="Carro">
                <div class="flex gap-4 bg-surface-container-low p-1.5 rounded-xl h-[68px]">
                    <button id="btnCarro" onclick="selecionarTipo('Carro')" class="flex-1 flex items-center justify-center gap-2 bg-white rounded-lg shadow-sm border border-primary-container text-primary font-bold transition-all" type="button">
                        <span class="material-symbols-outlined" style="font-variation-settings: 'FILL' 1;">directions_car</span>
                        Carro
                    </button>
                    <button id="btnMoto" onclick="selecionarTipo('Moto')" class="flex-1 flex items-center justify-center gap-2 text-on-surface-variant font-bold transition-all" type="button">
                        <span class="material-symbols-outlined" style="font-variation-settings: 'FILL' 1;">motorcycle</span>
                        Moto
                    </button>
                </div>
            </div>

            <div class="space-y-3">
                <label class="text-sm font-bold text-on-surface-variant">Data de Entrada</label>
                <div class="relative">
                    <input name="dataEntrada" class="w-full bg-surface-container-low border-none rounded-xl p-4 text-lg font-semibold text-on-surface focus:ring-2 focus:ring-primary outline-none transition-all" type="date" required>
                </div>
            </div>

            <div class="space-y-3">
                <label class="text-sm font-bold text-on-surface-variant">Hora de Entrada</label>
                <div class="relative">
                    <input name="horaEntrada" class="w-full bg-surface-container-low border-none rounded-xl p-4 text-lg font-semibold text-on-surface focus:ring-2 focus:ring-primary outline-none transition-all" type="time" required>
                </div>
            </div>
        </div>

        <div class="flex gap-4 pt-4">
            <button class="flex-[3] bg-primary-container text-white py-4 rounded-xl font-bold text-lg flex items-center justify-center gap-3 shadow-lg hover:shadow-xl hover:bg-primary transition-all active:scale-[0.98]" type="submit">
                <span class="material-symbols-outlined" style="font-variation-settings: 'FILL' 0, 'wght' 600;">check_circle</span>
                Confirmar Entrada
            </button>
            <button class="flex-1 bg-white border border-outline-variant text-on-surface-variant py-4 rounded-xl font-bold text-lg hover:bg-surface-container-low transition-all" type="reset">
                Limpar
            </button>
        </div>
    </form>
</section>

<script>
function selecionarTipo(tipo) {
    // atualiza valor do input hidden pro java ler
    document.getElementById('tipoVeiculo').value = tipo;

    const btnCarro = document.getElementById('btnCarro');
    const btnMoto = document.getElementById('btnMoto');
    
    if(tipo === 'Carro') {
        btnCarro.classList.add('bg-white', 'text-primary', 'border-primary-container', 'shadow-sm');
        btnMoto.classList.remove('bg-white', 'text-primary', 'border-primary-container', 'shadow-sm');
        btnMoto.classList.add('text-on-surface-variant');
    } else {
        btnMoto.classList.add('bg-white', 'text-primary', 'border-primary-container', 'shadow-sm');
        btnCarro.classList.remove('bg-white', 'text-primary', 'border-primary-container', 'shadow-sm');
        btnCarro.classList.add('text-on-surface-variant');
    }
}
</script>

<!-- Registrar Saída Card -->
<section class="bg-surface-container-lowest p-8 rounded-xl shadow-sm border border-outline-variant">
    <div class="flex items-center gap-3 mb-8">
        <span class="material-symbols-outlined text-secondary text-2xl" style="font-variation-settings: 'FILL' 1, 'wght' 700;">logout</span>
        <h2 class="text-2xl font-bold text-on-surface">Registrar Saída</h2>
    </div>

    <form action="processa" method="post" class="space-y-6">        <!--formulario de saida-->
        <input type="hidden" name="modo" value="saida"> <div class="grid grid-cols-1 md:grid-cols-2 gap-8">
         
            <div class="space-y-3">
                <label class="text-sm font-bold text-on-surface-variant">Placa do Veículo</label>
                <div class="relative">
                    <input name="placaSaida" class="w-full bg-surface-container-low border-none rounded-xl p-4 text-xl font-bold tracking-widest text-on-surface focus:ring-2 focus:ring-secondary outline-none transition-all uppercase" placeholder="ABC-1234" type="text" required>
                    <span class="material-symbols-outlined absolute right-4 top-1/2 -translate-y-1/2 text-on-surface-variant">search</span>
                </div>
            </div>

            <div class="space-y-3">
                <label class="text-sm font-bold text-on-surface-variant">Horário de Saída <span class="font-normal text-xs opacity-70">(Opcional)</span></label>
                <div class="relative">
                    <input name="horaSaida" class="w-full bg-surface-container-low border-none rounded-xl p-4 text-lg font-semibold text-on-surface focus:ring-2 focus:ring-secondary outline-none transition-all" type="time">
                    <span class="material-symbols-outlined absolute right-4 top-1/2 -translate-y-1/2 text-on-surface-variant">schedule</span>
                </div>
            </div>
        </div>

        <button class="w-full bg-secondary text-white py-4 rounded-xl font-bold text-lg flex items-center justify-center gap-3 shadow-lg hover:shadow-xl transition-all active:scale-[0.98]" type="submit">
            <span class="material-symbols-outlined" style="font-variation-settings: 'FILL' 0, 'wght' 600;">output</span>
            Confirmar Saída
        </button>
    </form>
</section>

<!-- Exportar Histórico Card -->
<section class="bg-surface-container-lowest p-6 rounded-xl border border-outline-variant shadow-sm">
    <div class="flex flex-col md:flex-row items-center justify-between gap-4">
        <div class="flex items-center gap-3">
            <span class="material-symbols-outlined text-tertiary text-2xl" style="font-variation-settings: 'FILL' 1;">receipt_long</span>
            <div>
                <h3 class="font-bold text-on-surface text-2xl leading-tight">Histórico de Checkouts</h3>
                <p class="text-xs text-on-surface-variant">Gere ou atualize o CSV com os registros finalizados do dia.</p>
            </div>
        </div>
        
        <form action="processa" method="get">
            <input type="hidden" name="modo" value="exportar"> <button type="submit" class="bg-tertiary-container text-white px-6 py-3 rounded-xl font-bold flex items-center gap-2 hover:bg-tertiary transition-colors shadow-sm whitespace-nowrap">
                <span class="material-symbols-outlined text-sm">download</span>
                Exportar Histórico
            </button>
        </form>
    </div>
</section>

    </div>
</div>

<!-- Rodape -->
<footer class="bg-slate-50 dark:bg-slate-950 w-full py-8 px-6 mt-auto flex flex-col md:flex-row items-center justify-between gap-4 border-t border-slate-200 dark:border-slate-800 font-['Inter'] text-sm">
    
    <div class="flex items-center gap-2 font-bold text-slate-900 dark:text-slate-100 tracking-wide">
        <span class="material-symbols-outlined text-primary" style="font-variation-settings: 'FILL' 1;">local_parking</span>
        ParkControl
    </div>
    
    <div class="text-slate-500 dark:text-slate-400 text-xs md:text-sm text-center md:text-right">
        © 2026 Trabalho Final • Desenvolvimento de Software
    </div>

</footer>
</body>
</html>





