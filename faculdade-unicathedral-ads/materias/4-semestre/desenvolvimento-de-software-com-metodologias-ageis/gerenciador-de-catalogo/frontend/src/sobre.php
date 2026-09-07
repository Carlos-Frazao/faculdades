<?php
session_start();

// Verificar se o usuário público está autenticado
$usuario_logado = isset($_SESSION['usuario_logado'], $_SESSION['id_usuario']) && $_SESSION['usuario_logado'] === true;
$usuario_nome = $usuario_logado ? htmlspecialchars($_SESSION['usuario_nome']) : '';
?>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Sobre - Gerenciador de Catálogo</title>
    <link rel="stylesheet" href="./assets/css/style.css">
</head>
<body>
    <header class="cabecalho-publico">
        <h1>Gerenciamento de Catálogo</h1>
        <nav class="nav-conta" aria-label="Navegação de conta">
            <a href="index.php">Catálogo</a>
            <?php if ($usuario_logado): ?>
                <span class="nav-usuario">Olá, <strong><?php echo $usuario_nome; ?></strong></span>
                <a href="../../backend/src/controllers/logout_usuario.php">Sair</a>
            <?php else: ?>
                <a href="login.php">Entrar</a>
                <a href="cadastro.php">Criar conta</a>
            <?php endif; ?>
        </nav>
    </header>

    <main class="container">
        <section class="card" style="max-width: 800px; margin: 40px auto; padding: 30px;">
            <h1 style="color: #222; margin-bottom: 20px;">Sobre este Projeto</h1>

            <h2 style="color: #3583f8; margin-top: 30px; margin-bottom: 15px;">📋 O Projeto</h2>
            <p style="color: #555; line-height: 1.6; margin-bottom: 20px;">
                Este é um Gerenciador de Catálogo de Séries e Filmes, desenvolvido como projeto acadêmico da disciplina de <strong>Desenvolvimento de Software com Metodologias Ágeis</strong> na Universidade Catedral, 4º semestre de Análise e Desenvolvimento de Sistemas.
            </p>

            <h2 style="color: #3583f8; margin-top: 30px; margin-bottom: 15px;">🎯 Funcionalidades</h2>
            <ul style="color: #555; line-height: 1.8; margin-bottom: 20px;">
                <li><strong>Catálogo Público:</strong> Navegue por séries e filmes com filtros por gênero e década</li>
                <li><strong>Criação de Conta:</strong> Registre-se para deixar comentários e curtir suas obras favoritas</li>
                <li><strong>Comentários:</strong> Compartilhe sua opinião sobre cada série ou filme</li>
                <li><strong>Curtidas:</strong> Marque suas obras favoritas com um coração</li>
                <li><strong>Painel Administrativo:</strong> Gerenciar o catálogo, moderar comentários e visualizar estatísticas</li>
            </ul>

            <h2 style="color: #3583f8; margin-top: 30px; margin-bottom: 15px;">🛠️ Tecnologias Utilizadas</h2>
            <ul style="color: #555; line-height: 1.8; margin-bottom: 20px;">
                <li><strong>Backend:</strong> PHP 8.5 com PDO</li>
                <li><strong>Frontend:</strong> HTML5, CSS3, JavaScript</li>
                <li><strong>Banco de Dados:</strong> PostgreSQL (Supabase)</li>
                <li><strong>Autenticação:</strong> Sessões PHP com hash de senha seguro</li>
            </ul>

            <h2 style="color: #3583f8; margin-top: 30px; margin-bottom: 15px;">👥 Segurança</h2>
            <p style="color: #555; line-height: 1.6; margin-bottom: 20px;">
                Este projeto implementa práticas modernas de segurança:
            </p>
            <ul style="color: #555; line-height: 1.8; margin-bottom: 20px;">
                <li>Senhas armazenadas com hash <code>password_hash()</code></li>
                <li>Proteção contra injeção SQL com prepared statements</li>
                <li>Escape de saída contra XSS</li>
                <li>Validação de sessão em rotas protegidas</li>
                <li>Row Level Security no banco de dados</li>
            </ul>

            <h2 style="color: #3583f8; margin-top: 30px; margin-bottom: 15px;">📝 Requisistos Funcionais Implementados</h2>
            <ul style="color: #555; line-height: 1.8; margin-bottom: 20px;">
                <li>✅ <strong>RF01:</strong> Visualizar catálogo de séries com filtros</li>
                <li>✅ <strong>RF02:</strong> Detalhes de série com elenco</li>
                <li>✅ <strong>RF03:</strong> Gerenciamento administrativo</li>
                <li>✅ <strong>RF04:</strong> Comentários de usuários autenticados</li>
                <li>✅ <strong>RF05:</strong> Curtidas (likes) de usuários autenticados</li>
            </ul>

            <div style="background-color: #f8f9fa; padding: 20px; border-radius: 6px; margin-top: 30px; text-align: center;">
                <p style="color: #666; margin: 0;">
                    Desenvolvido com ❤️ para a disciplina de Desenvolvimento de Software com Metodologias Ágeis
                </p>
            </div>
        </section>
    </main>

    <footer>
        <p>Catálogo desenvolvido para o projeto ksksksk</p>
    </footer>
</body>
</html>
