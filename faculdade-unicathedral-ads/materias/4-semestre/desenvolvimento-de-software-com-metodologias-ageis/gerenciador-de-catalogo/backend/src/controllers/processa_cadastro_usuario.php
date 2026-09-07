<?php
require_once '../config/conexao.php';

if ($_SERVER['REQUEST_METHOD'] !== 'POST') {
    header('Location: ../../../frontend/src/cadastro.php');
    exit;
}

$nome = trim($_POST['nome'] ?? '');
$login = trim($_POST['login'] ?? '');
$senha = $_POST['senha'] ?? '';
$confirmar_senha = $_POST['confirmar_senha'] ?? '';

$erro = '';

if ($nome === '' || $login === '' || $senha === '' || $confirmar_senha === '') {
    $erro = 'Preencha todos os campos.';
} elseif (mb_strlen($nome) > 100 || mb_strlen($login) > 50) {
    $erro = 'Nome ou login excede o limite permitido.';
} elseif (preg_match('/\s/', $login)) {
    $erro = 'O login não pode conter espaços em branco.';
} elseif (mb_strlen($senha) < 6) {
    $erro = 'A senha deve ter pelo menos 6 caracteres.';
} elseif ($senha !== $confirmar_senha) {
    $erro = 'A confirmação de senha não confere.';
}

if ($erro !== '') {
    header('Location: ../../../frontend/src/cadastro.php?erro=' . urlencode($erro) . '&nome=' . urlencode($nome) . '&login=' . urlencode($login));
    exit;
}

try {
    $sql = 'INSERT INTO usuarios (nome, login, senha, tipo) VALUES (:nome, :login, :senha, :tipo)';
    $stmt = $pdo->prepare($sql);
    $stmt->execute([
        ':nome' => $nome,
        ':login' => $login,
        ':senha' => password_hash($senha, PASSWORD_DEFAULT),
        ':tipo' => 'usuario',
    ]);

    header('Location: ../../../frontend/src/login.php?sucesso=' . urlencode('Conta criada. Entre para comentar e curtir.'));
    exit;
} catch (PDOException $e) {
    if ($e->getCode() === '23505') {
        $erro = 'Este login já está em uso.';
    } else {
        $erro = 'Não foi possível criar sua conta agora.';
    }

    header('Location: ../../../frontend/src/cadastro.php?erro=' . urlencode($erro) . '&nome=' . urlencode($nome) . '&login=' . urlencode($login));
    exit;
}
?>
