<?php
session_start();
require_once '../../backend/src/config/conexao.php';

if (!isset($_GET['id']) || (int) $_GET['id'] <= 0) {
    header("Location: index.php");
    exit;
}

$idpersonagens = (int) $_GET['id'];

// Verificar se o usuário público está autenticado
$usuario_logado = isset($_SESSION['usuario_logado'], $_SESSION['id_usuario']) && $_SESSION['usuario_logado'] === true;
$usuario_nome = $usuario_logado ? htmlspecialchars($_SESSION['usuario_nome']) : '';

try {
    $sql = "SELECT p.idpersonagens,
                   p.nome,
                   p.url_foto,
                   p.descricao,
                   s.idseries AS serie_id,
                   s.titulo AS serie_titulo
            FROM personagens p
            INNER JOIN series s ON p.series_idseries = s.idseries
            WHERE p.idpersonagens = :id";

    $stmt = $pdo->prepare($sql);
    $stmt->bindValue(':id', $idpersonagens, PDO::PARAM_INT);
    $stmt->execute();
    $personagem = $stmt->fetch(PDO::FETCH_ASSOC);

    if (!$personagem) {
        header("Location: index.php");
        exit;
    }
} catch (Exception $e) {
    die("Erro ao carregar os detalhes do personagem: " . $e->getMessage());
}

$nome_personagem = htmlspecialchars($personagem['nome']);
$nome_serie = htmlspecialchars($personagem['serie_titulo']);
?>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><?php echo $nome_personagem; ?> - Personagem</title>
    <link rel="stylesheet" href="./assets/css/personagem.css">
</head>
<body>
    <header class="cabecalho-publico">
        <h1><a href="personagem.php?id=<?php echo $idpersonagens; ?>">Gerenciamento de Catálogo</a></h1>
        <nav class="nav-conta" aria-label="Navegação de conta">
            <?php if ($usuario_logado): ?>
                <span class="nav-usuario">Olá, <strong><?php echo $usuario_nome; ?></strong></span>
                <a href="../../backend/src/controllers/logout_usuario.php">Sair</a>
            <?php else: ?>
                <a href="login.php">Entrar</a>
                <a href="cadastro.php">Criar conta</a>
            <?php endif; ?>
        </nav>
    </header>

    <main class="personagem-detalhes-container">
        <section class="personagem-layout">
            <article class="personagem-conteudo">
                <h1><?php echo $nome_personagem; ?></h1>
                <h2>História do personagem</h2>

                <?php if (!empty($personagem['descricao'])): ?>
                    <p class="personagem-descricao">
                        <?php echo nl2br(htmlspecialchars($personagem['descricao'])); ?>
                    </p>
                <?php else: ?>
                    <p class="personagem-descricao personagem-sem-descricao">
                        Nenhuma descrição foi cadastrada para este personagem ainda.
                    </p>
                <?php endif; ?>
            </article>

            <aside class="personagem-infobox" aria-label="Ficha do personagem">
                <?php if (!empty($personagem['url_foto'])): ?>
                    <img src="<?php echo htmlspecialchars($personagem['url_foto']); ?>"
                         alt="Foto de <?php echo $nome_personagem; ?>">
                <?php else: ?>
                    <div class="sem-foto" aria-label="Personagem sem foto">👤</div>
                <?php endif; ?>

                <h2><?php echo $nome_personagem; ?></h2>
                <dl>
                    <dt>Série:</dt>
                    <dd>
                        <a href="detalhes.php?id=<?php echo (int) $personagem['serie_id']; ?>">
                            <?php echo $nome_serie; ?>
                        </a>
                    </dd>
                </dl>
            </aside>
        </section>

        <a class="btn-voltar personagem-voltar"
           href="detalhes.php?id=<?php echo (int) $personagem['serie_id']; ?>">
            ⬅️ Voltar para <?php echo $nome_serie; ?>
        </a>
    </main>

    <footer>
        <p>© 2026</p>
        <a href="https://github.com/Carlos-Frazao" target="_blank" rel="noopener noreferrer" class="github-link">
            <img src="https://cdn-icons-png.flaticon.com/128/1051/1051326.png" alt="GitHub Logo" class="github-logo" width="26" height="26">
        </a>
    </footer>
</body>
</html>
