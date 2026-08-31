<?php
require_once '../middlewares/verifica_login.php';
require_once '../config/conexao.php';

if (isset($_GET['id'])) {

    $id = $_GET['id'];

    try {
        $sql = "DELETE FROM personagens WHERE idpersonagens = :id";

        $stmt = $pdo->prepare($sql);
        $stmt->bindValue(':id', $id);

        $stmt->execute();

        header("Location: ../admin/personagens.php");
        exit;

    } catch (Exception $e) {
        die("Erro ao deletar personagem: " . $e->getMessage());
    }

} else {
    header("Location: ../admin/personagens.php");
    exit;
}
?>