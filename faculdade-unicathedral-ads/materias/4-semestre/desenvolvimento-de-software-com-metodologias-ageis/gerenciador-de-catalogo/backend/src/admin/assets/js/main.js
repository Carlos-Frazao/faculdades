function alternarFormulario() {
    var tipo = document.getElementById("tipo_cadastro").value;
    var divSerie = document.getElementById("secao_serie");
    var divPersonagem = document.getElementById("secao_personagem");

    if (tipo === "serie") {
        divSerie.style.display = "block";
        divPersonagem.style.display = "none";
    } else if (tipo === "personagem") {
        divSerie.style.display = "none";
        divPersonagem.style.display = "block";
    }
}