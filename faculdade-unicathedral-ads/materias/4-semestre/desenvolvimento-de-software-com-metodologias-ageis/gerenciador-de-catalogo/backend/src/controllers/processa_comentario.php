<?php
require_once '../middlewares/verifica_usuario.php';
require_once '../config/conexao.php';

if ($_SERVER['REQUEST_METHOD'] !== 'POST') {
    header('Location: ../../../frontend/src/index.php');
    exit;
}

$idseries = filter_input(INPUT_POST, 'series_idseries', FILTER_VALIDATE_INT);
$conteudo = trim($_POST['conteudo'] ?? '');

if (!$idseries || mb_strlen($conteudo) < 1 || mb_strlen($conteudo) > 1000) {
    $destino = $idseries ? "../../../frontend/src/detalhes.php?id=$idseries&erro_comentario=" . urlencode('Escreva um comentário entre 1 e 1000 caracteres.') : '../../../frontend/src/index.php';
    header("Location: $destino");
    exit;
}

try {
    $stmt_serie = $pdo->prepare('SELECT idseries FROM series WHERE idseries = :id');
    $stmt_serie->execute([':id' => $idseries]);

    if (!$stmt_serie->fetch()) {
        header('Location: ../../../frontend/src/index.php');
        exit;
    }

    $sql = 'INSERT INTO comentarios (conteudo, idusuarios_autor, series_idseries)
            VALUES (:conteudo, :id_usuario, :idseries)';
    $stmt = $pdo->prepare($sql);
    $stmt->execute([
        ':conteudo' => $conteudo,
        ':id_usuario' => (int) $_SESSION['id_usuario'],
        ':idseries' => $idseries,
    ]);

    header("Location: ../../../frontend/src/detalhes.php?id=$idseries#comentarios");
    exit;
} catch (PDOException $e) {
    header("Location: ../../../frontend/src/detalhes.php?id=$idseries&erro_comentario=" . urlencode('Não foi possível publicar o comentário agora.'));
    exit;
}
?>
