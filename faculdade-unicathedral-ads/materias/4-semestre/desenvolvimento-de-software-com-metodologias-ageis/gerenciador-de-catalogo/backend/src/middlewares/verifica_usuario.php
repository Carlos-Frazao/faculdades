<?php
// Protege ações exclusivas de usuários públicos autenticados.
session_start();

if (!isset($_SESSION['usuario_logado'], $_SESSION['id_usuario']) || $_SESSION['usuario_logado'] !== true) {
    $voltar_para = $_POST['voltar_para'] ?? $_GET['voltar_para'] ?? '';
    $destino = '../../frontend/src/login.php';

    if (preg_match('/^detalhes\.php\?id=\d+$/', $voltar_para)) {
        $destino .= '?voltar_para=' . urlencode($voltar_para);
    }

    header("Location: $destino");
    exit;
}
?>
