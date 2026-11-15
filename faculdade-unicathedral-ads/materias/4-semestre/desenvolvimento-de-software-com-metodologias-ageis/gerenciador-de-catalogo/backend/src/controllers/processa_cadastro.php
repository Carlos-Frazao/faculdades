<?php
// Bloqueia invasores
require_once '../middlewares/verifica_login.php';

// Puxa o banco de dados
require_once '../config/conexao.php';

// Verifica se os dados vieram realmente do formulário
if ($_SERVER["REQUEST_METHOD"] == "POST") {

    $tipo_cadastro = $_POST['tipo_cadastro'] ?? '';

    try {

        if ($tipo_cadastro === 'serie') {

            $titulo         = trim($_POST['titulo'] ?? '');
            $descricao      = trim($_POST['descricao_serie'] ?? '');
            $ano_lancamento = $_POST['ano_lancamento'] ?? null;
            $genero         = trim($_POST['genero'] ?? '');
            $url_capa       = trim($_POST['url_capa'] ?? '');

            if (empty($titulo) || empty($ano_lancamento)) {
                throw new Exception("Título e Ano de Lançamento são obrigatórios.");
            }

            $sql = "INSERT INTO series (titulo, descricao, ano_lancamento, genero, url_capa)
                    VALUES (:titulo, :descricao, :ano_lancamento, :genero, :url_capa)";

            $stmt = $pdo->prepare($sql);
            $stmt->bindValue(':titulo', $titulo);
            $stmt->bindValue(':descricao', $descricao);
            $stmt->bindValue(':ano_lancamento', $ano_lancamento);
            $stmt->bindValue(':genero', $genero);
            $stmt->bindValue(':url_capa', $url_capa);

            $stmt->execute();

        } elseif ($tipo_cadastro === 'personagem') {

            $nome_personagem     = trim($_POST['nome_personagem'] ?? '');
            $descricao_personagem = trim($_POST['descricao_personagem'] ?? '');
            $url_foto_personagem = trim($_POST['url_foto_personagem'] ?? '');
            $series_idseries     = $_POST['series_idseries'] ?? null;

            if (empty($nome_personagem) || empty($series_idseries)) {
                throw new Exception("Nome do personagem e a Série vinculada são obrigatórios.");
            }

            $sql = "INSERT INTO personagens (nome, url_foto, series_idseries, descricao)
                    VALUES (:nome, :url_foto, :series_idseries, :descricao)";

            $stmt = $pdo->prepare($sql);
            $stmt->bindValue(':nome', $nome_personagem);
            $stmt->bindValue(':descricao', $descricao_personagem);
            $stmt->bindValue(':url_foto', $url_foto_personagem);
            $stmt->bindValue(':series_idseries', $series_idseries);

            $stmt->execute();

        } else {
            throw new Exception("Tipo de cadastro inválido!");
        }

        // Se tudo deu certo, volta para o painel
        header("Location: ../admin/index.php");
        exit;

    } catch (Exception $e) {
        echo "<h3>Erro ao cadastrar:</h3> <p>" . htmlspecialchars($e->getMessage()) . "</p>";
        echo "<a href='../admin/index.php'>Voltar ao Painel</a>";
    }

} else {
    // Expulsa quem tentar acessar pela URL direto
    header("Location: ../admin/index.php");
    exit;
}
?>