<?php
require_once '../middlewares/verifica_login.php';
require_once '../config/conexao.php';

if ($_SERVER["REQUEST_METHOD"] == "POST") {

    $idpersonagens   = $_POST['idpersonagens'];
    $nome            = trim($_POST['nome']);
    $url_foto        = trim($_POST['url_foto']);
    $descricao       = trim($_POST['descricao'] ?? '');
    $series_idseries = $_POST['series_idseries'];

    if (empty($idpersonagens) || empty($nome) || empty($series_idseries)) {
        die("Erro: Dados incompletos. Nome e Série são obrigatórios.");
    }

    try {
        $sql = "UPDATE personagens
                SET nome = :nome,
                    url_foto = :url_foto,
                    descricao = :descricao,
                    series_idseries = :series_idseries
                WHERE idpersonagens = :idpersonagens";

        $stmt = $pdo->prepare($sql);

        $stmt->bindValue(':nome', $nome);
        $stmt->bindValue(':url_foto', $url_foto);
        $stmt->bindValue(':descricao', $descricao);
        $stmt->bindValue(':series_idseries', $series_idseries);
        $stmt->bindValue(':idpersonagens', $idpersonagens);

        $stmt->execute();

        header("Location: ../admin/personagens.php");
        exit;

    } catch (Exception $e) {
        die("Erro ao atualizar personagem no banco: " . $e->getMessage());
    }

} else {
    header("Location: ../admin/personagens.php");
    exit;
}
?>