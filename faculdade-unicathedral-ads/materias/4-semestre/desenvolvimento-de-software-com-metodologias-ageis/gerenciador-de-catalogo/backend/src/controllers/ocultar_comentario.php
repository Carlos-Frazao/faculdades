<?php
require_once '../middlewares/verifica_login.php';
require_once '../config/conexao.php';

if ($_SERVER['REQUEST_METHOD'] !== 'POST') {
    header('Location: ../admin/index.php');
    exit;
}

$idcomentario = filter_input(INPUT_POST, 'idcomentario', FILTER_VALIDATE_INT);
$idseries     = filter_input(INPUT_POST, 'idseries',     FILTER_VALIDATE_INT);

if (!$idcomentario || !$idseries) {
    header('Location: ../admin/index.php');
    exit;
}

try {
    // Alterna o estado: se está oculto, torna visível; se está visível, oculta
    $stmt = $pdo->prepare(
        'UPDATE comentarios SET oculto = NOT oculto WHERE idcomentarios = :id'
    );
    $stmt->execute([':id' => $idcomentario]);
} catch (PDOException $e) {
    header('Location: ../admin/editar_serie.php?id=' . $idseries . '&erro=' . urlencode('Não foi possível alterar o comentário.'));
    exit;
}

header('Location: ../admin/editar_serie.php?id=' . $idseries . '&sucesso=' . urlencode('Comentário atualizado.'));
exit;
?>
