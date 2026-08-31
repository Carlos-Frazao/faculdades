function alternarFormulario() {
    var tipo = document.getElementById("tipo_cadastro").value;

    // Formulários
    var divSerie = document.getElementById("secao_serie");
    var divPersonagem = document.getElementById("secao_personagem");

    // Tabelas de gerenciamento
    var tabelaSerie = document.getElementById("tabela_serie");
    var tabelaPersonagem = document.getElementById("tabela_personagem");

    // Campos obrigatórios (Required) da Série
    var tituloSerie = document.getElementById("titulo_serie");
    var anoSelect = document.getElementById("ano_lancamento");

    // Campos obrigatórios (Required) do Personagem
    var nomePersonagem = document.getElementById("nome_personagem");
    var serieIdSeries = document.getElementById("series_idseries");

    if (tipo === "serie") {
        // Mostra Série
        divSerie.style.display = "block";
        tabelaSerie.style.display = "block";

        // Esconde Personagem
        divPersonagem.style.display = "none";
        tabelaPersonagem.style.display = "none";

        // Ativa requireds de série
        if (tituloSerie) tituloSerie.required = true;
        if (anoSelect) anoSelect.required = true;

        // Desativa requireds de personagem
        if (nomePersonagem) nomePersonagem.required = false;
        if (serieIdSeries) serieIdSeries.required = false;

    } else if (tipo === "personagem") {
        // Oculta Série
        divSerie.style.display = "none";
        tabelaSerie.style.display = "none";

        // Mostra Personagem
        divPersonagem.style.display = "block";
        tabelaPersonagem.style.display = "block";

        // Desativa requireds de série
        if (tituloSerie) tituloSerie.required = false;
        if (anoSelect) anoSelect.required = false;

        // Ativa requireds de personagem
        if (nomePersonagem) nomePersonagem.required = true;
        if (serieIdSeries) serieIdSeries.required = true;
    }
}
