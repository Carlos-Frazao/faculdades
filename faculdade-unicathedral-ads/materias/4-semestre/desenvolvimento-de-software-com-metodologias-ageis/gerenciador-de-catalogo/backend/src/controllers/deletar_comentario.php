<?php
require_once '../middlewares/verifica_login.php';
require_once '../config/conexao.php';

if ($_SERVER['REQUEST_METHOD'] !== 'POST') {
    header('Location: ../admin/index.php');
    exit;
}

$idcomentario = filter_input(INPUT_POST, 'idcomentario', FILTER_VALIDATE_INT);
$idseries = filter_input(INPUT_POST, 'idseries', FILTER_VALIDATE_INT);

if (!$idcomentario) {
    header('Location: ../admin/index.php');
    exit;
}

try {
    $stmt = $pdo->prepare('DELETE FROM comentarios WHERE idcomentarios = :id');
    $stmt->execute([':id' => $idcomentario]);
} catch (PDOException $e) {
    if ($idseries) {
        header('Location: ../admin/editar_serie.php?id=' . $idseries . '&erro=' . urlencode('Não foi possível excluir o comentário.'));
    } else {
        header('Location: ../admin/index.php?erro_comentario=' . urlencode('Não foi possível excluir o comentário.'));
    }
    exit;
}

if ($idseries) {
    header('Location: ../admin/editar_serie.php?id=' . $idseries . '&sucesso=' . urlencode('Comentário excluído.'));
} else {
    header('Location: ../admin/index.php?sucesso_comentario=' . urlencode('Comentário excluído.'));
}
exit;
?>
