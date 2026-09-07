<?php
session_start();
require_once '../config/conexao.php';

if ($_SERVER['REQUEST_METHOD'] !== 'POST') {
    header('Location: ../../../frontend/src/login.php');
    exit;
}

$login = trim($_POST['login'] ?? '');
$senha = $_POST['senha'] ?? '';
$voltar_para = $_POST['voltar_para'] ?? '';

$destino = '../../../frontend/src/index.php';
if (preg_match('/^detalhes\.php\?id=\d+$/', $voltar_para)) {
    $destino = '../../../frontend/src/' . $voltar_para;
}

try {
    $sql = "SELECT idusuarios, nome, senha
            FROM usuarios
            WHERE login = :login AND tipo = 'usuario'
            LIMIT 1";
    $stmt = $pdo->prepare($sql);
    $stmt->execute([':login' => $login]);
    $usuario = $stmt->fetch();

    if (!$usuario || !password_verify($senha, $usuario['senha'])) {
        header('Location: ../../../frontend/src/login.php?erro=' . urlencode('Login ou senha incorretos.') . '&voltar_para=' . urlencode($voltar_para));
        exit;
    }

    session_regenerate_id(true);
    $_SESSION['usuario_logado'] = true;
    $_SESSION['id_usuario'] = (int) $usuario['idusuarios'];
    $_SESSION['usuario_nome'] = $usuario['nome'];

    header("Location: $destino");
    exit;
} catch (PDOException $e) {
    header('Location: ../../../frontend/src/login.php?erro=' . urlencode('Não foi possível entrar agora.'));
    exit;
}
?>
