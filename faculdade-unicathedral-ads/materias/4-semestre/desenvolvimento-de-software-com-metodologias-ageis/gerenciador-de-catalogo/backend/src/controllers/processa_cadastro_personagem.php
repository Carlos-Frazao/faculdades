<?php
// 1. Cão de guarda
require_once '../middlewares/verifica_login.php';

// 2. Conexão
require_once '../config/conexao.php';

// 3. Verifica se veio via POST
if ($_SERVER["REQUEST_METHOD"] == "POST") {

    $nome = trim($_POST['nome']);
    $url_foto = trim($_POST['url_foto']);
    $descricao = trim($_POST['descricao'] ?? '');
    $series_idseries = $_POST['series_idseries'];

    // Validação básica
    if (empty($nome) || empty($series_idseries)) {
        die("Erro: O nome do personagem e a seleção da série são obrigatórios.");
    }

    try {
        $sql = "INSERT INTO personagens (nome, url_foto, descricao, series_idseries)
                VALUES (:nome, :url_foto, :descricao, :series_idseries)";

        $stmt = $pdo->prepare($sql);

        $stmt->bindValue(':nome', $nome);
        $stmt->bindValue(':url_foto', $url_foto);
        $stmt->bindValue(':descricao', $descricao);
        $stmt->bindValue(':series_idseries', $series_idseries);

        $stmt->execute();

        header("Location: ../admin/personagens.php");
        exit;

    } catch (Exception $e) {
        die("Erro ao cadastrar personagem: " . $e->getMessage());
    }
} else {
    header("Location: ../admin/personagens.php");
    exit;
}
?>