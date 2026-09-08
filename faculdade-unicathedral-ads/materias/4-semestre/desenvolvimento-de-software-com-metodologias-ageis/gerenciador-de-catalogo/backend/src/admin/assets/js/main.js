function alternarFormulario() {
    var tipo = document.getElementById("tipo_cadastro").value;

    // Formulários
    var divSerie = document.getElementById("secao_serie");
    var divPersonagem = document.getElementById("secao_personagem");

    // Tabelas de gerenciamento
    var tabelaSerie = document.getElementById("tabela_serie");
    var tabelaPersonagem = document.getElementById("tabela_personagem");
    var tabelaComentarios = document.getElementById("tabela_comentarios");
    var tabelaCurtidas = document.getElementById("tabela_curtidas");

    // Ativa displays baseados na seleção
    divSerie.style.display = tipo === "serie" ? "block" : "none";
    document.getElementById("submit_button_wrapper").style.display = (tipo === "serie" || tipo === "personagem") ? "block" : "none";
    
    tabelaSerie.style.display = tipo === "serie" ? "block" : "none";
    
    divPersonagem.style.display = tipo === "personagem" ? "block" : "none";
    tabelaPersonagem.style.display = tipo === "personagem" ? "block" : "none";
    
    if(tabelaComentarios) tabelaComentarios.style.display = tipo === "comentarios" ? "block" : "none";
    if(tabelaCurtidas) tabelaCurtidas.style.display = tipo === "curtidas" ? "block" : "none";

    // Campos obrigatórios (Required) da Série
    var tituloSerie = document.getElementById("titulo_serie");
    var anoSelect = document.getElementById("ano_lancamento");

    // Campos obrigatórios (Required) do Personagem
    var nomePersonagem = document.getElementById("nome_personagem");
    var serieIdSeries = document.getElementById("series_idseries");

    if (tipo === "serie") {
        if (tituloSerie) tituloSerie.required = true;
        if (anoSelect) anoSelect.required = true;
        if (nomePersonagem) nomePersonagem.required = false;
        if (serieIdSeries) serieIdSeries.required = false;

    } else if (tipo === "personagem") {
        if (tituloSerie) tituloSerie.required = false;
        if (anoSelect) anoSelect.required = false;
        if (nomePersonagem) nomePersonagem.required = true;
        if (serieIdSeries) serieIdSeries.required = true;
    } else {
        if (tituloSerie) tituloSerie.required = false;
        if (anoSelect) anoSelect.required = false;
        if (nomePersonagem) nomePersonagem.required = false;
        if (serieIdSeries) serieIdSeries.required = false;
    }
}
