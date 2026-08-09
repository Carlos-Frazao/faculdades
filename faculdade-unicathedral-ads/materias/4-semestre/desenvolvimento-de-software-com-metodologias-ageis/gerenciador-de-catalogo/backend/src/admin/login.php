<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login - Administração</title>
    <!-- Apontando para o CSS organizado -->
    <link rel="stylesheet" href="assets/css/style.css">
</head>
<body class="login-container">

    <main class="container">
        <section class="card">
            
            <h2>Acesso Restrito</h2>
            
            <form action="../controllers/validar_login.php" method="POST">
                
                <label>Login:</label>
                <input type="text" name="login" required>

                <label>Senha:</label>
                <input type="password" name="senha" required>

                <button type="submit">Entrar no Sistema</button>

            </form>

        </section>
    </main>

</body>
</html>