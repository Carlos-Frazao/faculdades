<?php
session_start();

unset($_SESSION['usuario_logado'], $_SESSION['id_usuario'], $_SESSION['usuario_nome']);

$voltar_para = $_GET['voltar_para'] ?? '';
$destino = '../../../frontend/src/index.php';

if (preg_match('/^detalhes\.php\?id=\d+$/', $voltar_para)) {
    $destino = '../../../frontend/src/' . $voltar_para;
}

header("Location: $destino");
exit;
?>
