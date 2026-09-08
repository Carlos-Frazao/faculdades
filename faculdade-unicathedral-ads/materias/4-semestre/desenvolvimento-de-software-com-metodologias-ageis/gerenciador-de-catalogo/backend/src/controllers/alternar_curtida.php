<?php
require_once '../middlewares/verifica_usuario.php';
require_once '../config/conexao.php';

if ($_SERVER['REQUEST_METHOD'] !== 'POST') {
    header('Location: ../../../frontend/src/index.php');
    exit;
}

$idseries = filter_input(INPUT_POST, 'series_idseries', FILTER_VALIDATE_INT);

if (!$idseries) {
    header('Location: ../../../frontend/src/index.php');
    exit;
}

try {
    $stmt_serie = $pdo->prepare('SELECT idseries FROM series WHERE idseries = :id');
    $stmt_serie->execute([':id' => $idseries]);

    if (!$stmt_serie->fetch()) {
        header('Location: ../../../frontend/src/index.php');
        exit;
    }

    $id_usuario = (int) $_SESSION['id_usuario'];

    $sql_curtida = 'SELECT idcurtidas
                    FROM curtidas
                    WHERE idusuarios_autor = :id_usuario AND series_idseries = :idseries';
    $stmt_curtida = $pdo->prepare($sql_curtida);
    $stmt_curtida->execute([
        ':id_usuario' => $id_usuario,
        ':idseries' => $idseries,
    ]);
    $curtida = $stmt_curtida->fetch();

    if ($curtida) {
        $stmt_remover = $pdo->prepare('DELETE FROM curtidas WHERE idcurtidas = :id');
        $stmt_remover->execute([':id' => $curtida['idcurtidas']]);
    } else {
        $stmt_adicionar = $pdo->prepare('INSERT INTO curtidas (idusuarios_autor, series_idseries) VALUES (:id_usuario, :idseries)');
        $stmt_adicionar->execute([
            ':id_usuario' => $id_usuario,
            ':idseries' => $idseries,
        ]);
    }

    header("Location: ../../../frontend/src/detalhes.php?id=$idseries#curtidas");
    exit;
} catch (PDOException $e) {
    if ($e->getCode() === '23505') {
        header("Location: ../../../frontend/src/detalhes.php?id=$idseries#curtidas");
        exit;
    }

    header("Location: ../../../frontend/src/detalhes.php?id=$idseries&erro_curtida=" . urlencode('Não foi possível atualizar a curtida agora.'));
    exit;
}
?>
