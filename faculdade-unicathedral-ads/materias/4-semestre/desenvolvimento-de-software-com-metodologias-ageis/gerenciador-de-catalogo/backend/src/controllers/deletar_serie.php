<?php
// 1. O Cão de Guarda
require_once '../middlewares/verifica_login.php';

// 2. A Conexão
require_once '../config/conexao.php';

// 3. Verifica se o ID do meliante foi passado na URL
if (isset($_GET['id'])) {
    $id = $_GET['id'];

    try {
        // Comando SQL para APAGAR a série
        $sql = "DELETE FROM series WHERE idseries = :id";
        $stmt = $pdo->prepare($sql);
        $stmt->bindValue(':id', $id);
        
        // Fogo na bomba!
        $stmt->execute();

    } catch (Exception $e) {
        // Se der erro, só pra garantir
        echo "Erro ao deletar: " . $e->getMessage();
        exit;
    }
}

// 4. Volta pro painel como se nada tivesse acontecido
header("Location: ../admin/index.php");
exit;
?>