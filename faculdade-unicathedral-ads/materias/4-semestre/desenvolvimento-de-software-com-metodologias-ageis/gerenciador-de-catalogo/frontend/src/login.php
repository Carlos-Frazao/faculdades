<?php
$erro = $_GET['erro'] ?? '';
$sucesso = $_GET['sucesso'] ?? '';
$voltar_para = $_GET['voltar_para'] ?? '';

if (!preg_match('/^detalhes\.php\?id=\d+$/', $voltar_para)) {
    $voltar_para = '';
}
?>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Entrar - Catálogo</title>
    <link rel="stylesheet" href="./assets/css/style.css">
</head>
<body>
    <header class="cabecalho-publico">
        <h1>Gerenciamento de Catálogo</h1>
        <nav class="nav-conta" aria-label="Navegação de conta">
            <a href="index.php">Catálogo</a>
            <a href="cadastro.php">Criar conta</a>
        </nav>
    </header>

    <main class="pagina-conta">
        <section class="card-conta" aria-labelledby="titulo-login">
            <p class="conta-sobretitulo">Conta pública</p>
            <h2 id="titulo-login">Entre na sua conta</h2>
            <p class="conta-explicacao">Use sua conta para comentar e curtir no catálogo.</p>

            <?php if ($erro !== ''): ?>
                <p class="mensagem mensagem-erro" role="alert"><?php echo htmlspecialchars($erro); ?></p>
            <?php endif; ?>

            <?php if ($sucesso !== ''): ?>
                <p class="mensagem mensagem-sucesso" role="status"><?php echo htmlspecialchars($sucesso); ?></p>
            <?php endif; ?>

            <form action="../../backend/src/controllers/validar_login_usuario.php" method="POST" class="form-conta">
                <input type="hidden" name="voltar_para" value="<?php echo htmlspecialchars($voltar_para); ?>">

                <label for="login">Nome de usuário (Login)</label>
                <input type="text" id="login" name="login" maxlength="50" autocomplete="username" placeholder="ex: joao123" required autofocus>

                <label for="senha">Senha</label>
                <input type="password" id="senha" name="senha" autocomplete="current-password" required>

                <button type="submit" class="btn-principal">Entrar</button>
            </form>

            <p class="conta-rodape">Ainda não possui conta? <a href="cadastro.php">Crie uma agora</a>.</p>
        </section>
    </main>
</body>
</html>
