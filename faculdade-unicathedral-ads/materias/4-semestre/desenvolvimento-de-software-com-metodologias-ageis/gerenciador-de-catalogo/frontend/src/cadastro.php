<?php
$erro = $_GET['erro'] ?? '';
$nome_anterior = $_GET['nome'] ?? '';
$login_anterior = $_GET['login'] ?? '';
?>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Criar conta - Catálogo</title>
    <link rel="stylesheet" href="./assets/css/style.css">
</head>
<body>
    <header class="cabecalho-publico">
        <h1>Gerenciamento de Catálogo</h1>
        <nav class="nav-conta" aria-label="Navegação de conta">
            <a href="index.php">Catálogo</a>
            <a href="login.php">Entrar</a>
        </nav>
    </header>

    <main class="pagina-conta">
        <section class="card-conta" aria-labelledby="titulo-cadastro">
            <p class="conta-sobretitulo">Conta pública</p>
            <h2 id="titulo-cadastro">Crie sua conta</h2>
            <p class="conta-explicacao">Entre para comentar e curtir as suas séries e filmes favoritos.</p>

            <?php if ($erro !== ''): ?>
                <p class="mensagem mensagem-erro" role="alert"><?php echo htmlspecialchars($erro); ?></p>
            <?php endif; ?>

            <form action="../../backend/src/controllers/processa_cadastro_usuario.php" method="POST" class="form-conta">
                <label for="nome">Nome que aparecerá nos comentários</label>
                <input type="text" id="nome" name="nome" maxlength="100" value="<?php echo htmlspecialchars($nome_anterior); ?>" autocomplete="name" required>

                <label for="login">Nome de usuário (Login)</label>
                <input type="text" id="login" name="login" maxlength="50" value="<?php echo htmlspecialchars($login_anterior); ?>" autocomplete="username" required>
                <small>Escolha um nome de usuário único, sem espaços em branco (ex: joao123).</small>

                <label for="senha">Senha</label>
                <input type="password" id="senha" name="senha" minlength="6" autocomplete="new-password" required>

                <label for="confirmar_senha">Confirmar senha</label>
                <input type="password" id="confirmar_senha" name="confirmar_senha" minlength="6" autocomplete="new-password" required>

                <button type="submit" class="btn-principal">Criar conta</button>
            </form>

            <p class="conta-rodape">Já possui uma conta? <a href="login.php">Entre aqui</a>.</p>
        </section>
    </main>
</body>
</html>
