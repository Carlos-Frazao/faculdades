<?php
session_start();
require_once '../../backend/src/config/conexao.php';

// Validar e carregar a série solicitada
if (!isset($_GET['id']) || empty($_GET['id'])) {
    header("Location: index.php");
    exit;
}

$idseries = (int) $_GET['id'];

// Verificar se o usuário público está autenticado
$usuario_logado = isset($_SESSION['usuario_logado'], $_SESSION['id_usuario']) && $_SESSION['usuario_logado'] === true;
$id_usuario = $usuario_logado ? (int) $_SESSION['id_usuario'] : null;
$usuario_nome = $usuario_logado ? htmlspecialchars($_SESSION['usuario_nome']) : '';

$erro_comentario = htmlspecialchars($_GET['erro_comentario'] ?? '');
$erro_curtida = htmlspecialchars($_GET['erro_curtida'] ?? '');

try {
    // Dados da série
    $stmt_serie = $pdo->prepare("SELECT * FROM series WHERE idseries = :id");
    $stmt_serie->execute([':id' => $idseries]);
    $serie = $stmt_serie->fetch();

    if (!$serie) {
        header("Location: index.php");
        exit;
    }

    // Personagens
    $stmt_personagens = $pdo->prepare(
        "SELECT * FROM personagens WHERE series_idseries = :id ORDER BY nome ASC"
    );
    $stmt_personagens->execute([':id' => $idseries]);
    $personagens = $stmt_personagens->fetchAll();

    // Total de curtidas
    $stmt_total_curtidas = $pdo->prepare(
        "SELECT COUNT(*) AS total FROM curtidas WHERE series_idseries = :id"
    );
    $stmt_total_curtidas->execute([':id' => $idseries]);
    $total_curtidas = (int) $stmt_total_curtidas->fetchColumn();

    // O usuário logado já curtiu?
    $usuario_ja_curtiu = false;
    if ($usuario_logado) {
        $stmt_curtida = $pdo->prepare(
            "SELECT 1 FROM curtidas WHERE idusuarios_autor = :uid AND series_idseries = :sid"
        );
        $stmt_curtida->execute([':uid' => $id_usuario, ':sid' => $idseries]);
        $usuario_ja_curtiu = (bool) $stmt_curtida->fetchColumn();
    }

    // Comentários
    $stmt_comentarios = $pdo->prepare(
        "SELECT c.idcomentarios, c.conteudo, c.data_criacao, u.nome AS autor
         FROM comentarios c
         JOIN usuarios u ON c.idusuarios_autor = u.idusuarios
         WHERE c.series_idseries = :id AND (c.oculto = FALSE OR c.oculto IS NULL)
         ORDER BY c.data_criacao DESC"
    );
    $stmt_comentarios->execute([':id' => $idseries]);
    $comentarios = $stmt_comentarios->fetchAll();

} catch (Exception $e) {
    die("Erro ao carregar os detalhes: " . $e->getMessage());
}
?>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><?php echo htmlspecialchars($serie['titulo']); ?> - Detalhes</title>
    <link rel="stylesheet" href="./assets/css/detalhes.css">
</head>
<body>
    <header class="cabecalho-publico">
        <h1><a href="detalhes.php">Gerenciamento de Catálogo</a></h1>
        <h1><a href="detalhes.php?id=<?php echo $idseries; ?>">Gerenciamento de Catálogo</a></h1>
        <nav class="nav-conta" aria-label="Navegação de conta">
            <?php if ($usuario_logado): ?>
                <span class="nav-usuario">Olá, <strong><?php echo $usuario_nome; ?></strong></span>
                <a href="../../backend/src/controllers/logout_usuario.php?voltar_para=<?php echo urlencode("detalhes.php?id=$idseries"); ?>">Sair</a>
            <?php else: ?>
                <a href="login.php?voltar_para=<?php echo urlencode("detalhes.php?id=$idseries"); ?>">Entrar</a>
                <a href="cadastro.php">Criar conta</a>
            <?php endif; ?>
        </nav>
    </header>

    <main class="detalhes-container">

        <!-- Informações da série -->
        <section class="serie-hero">
            <img src="<?php echo htmlspecialchars($serie['url_capa']); ?>"
                 alt="Capa de <?php echo htmlspecialchars($serie['titulo']); ?>">
            <div class="serie-info">
                <div>
                    <h1><?php echo htmlspecialchars($serie['titulo']); ?></h1>
                    <?php if (!empty($serie['genero'])): ?>
                        <span class="serie-badge"><?php echo htmlspecialchars($serie['genero']); ?></span>
                    <?php endif; ?>
                    <span class="serie-badge">Ano: <?php echo htmlspecialchars($serie['ano_lancamento']); ?></span>
                    <p class="serie-descricao"><?php echo nl2br(htmlspecialchars($serie['descricao'])); ?></p>
                </div>
                <a href="index.php" class="btn-voltar">⬅️ Voltar ao Catálogo</a>
            </div>
        </section>

        <!-- Curtidas -->
        <section class="curtidas-secao" id="curtidas">
            <div class="curtidas-info">
                <span class="curtidas-total" aria-live="polite">
                    ❤️ <?php echo $total_curtidas; ?>
                    <?php echo $total_curtidas === 1 ? 'curtida' : 'curtidas'; ?>
                </span>

                <?php if ($erro_curtida !== ''): ?>
                    <p class="mensagem mensagem-erro" role="alert"><?php echo $erro_curtida; ?></p>
                <?php endif; ?>

                <?php if ($usuario_logado): ?>
                    <form action="../../backend/src/controllers/alternar_curtida.php" method="POST">
                        <input type="hidden" name="series_idseries" value="<?php echo $idseries; ?>">
                        <button type="submit" class="btn-curtir <?php echo $usuario_ja_curtiu ? 'btn-curtir-ativo' : ''; ?>">
                            <?php echo $usuario_ja_curtiu ? '💔 Descurtir' : '❤️ Curtir'; ?>
                        </button>
                    </form>
                <?php else: ?>
                    <a href="login.php?voltar_para=<?php echo urlencode("detalhes.php?id=$idseries"); ?>"
                       class="btn-curtir btn-curtir-visitante">Entre para curtir</a>
                <?php endif; ?>
            </div>
        </section>

        <!-- Elenco -->
        <section class="elenco-secao">
            <h2>👥 Elenco / Personagens</h2>

            <?php if (count($personagens) > 0): ?>
                <div class="personagens-grid">
                    <?php foreach ($personagens as $personagem): ?>
                        <a class="personagem-card-link"
                           href="personagem.php?id=<?php echo (int) $personagem['idpersonagens']; ?>">
                            <div class="personagem-card">
                                <?php if (!empty($personagem['url_foto'])): ?>
                                    <img src="<?php echo htmlspecialchars($personagem['url_foto']); ?>"
                                         alt="Foto de <?php echo htmlspecialchars($personagem['nome']); ?>">
                                <?php else: ?>
                                    <div class="sem-foto">👤</div>
                                <?php endif; ?>
                                <h3><?php echo htmlspecialchars($personagem['nome']); ?></h3>
                            </div>
                        </a>
                    <?php endforeach; ?>
                </div>
            <?php else: ?>
                <p class="personagens-vazio">Nenhum personagem cadastrado para esta obra ainda.</p>
            <?php endif; ?>
        </section>

        <!-- Comentários -->
        <section class="comentarios-secao" id="comentarios">
            <h2>💬 Comentários (<?php echo count($comentarios); ?>)</h2>

            <?php if ($erro_comentario !== ''): ?>
                <p class="mensagem mensagem-erro" role="alert"><?php echo $erro_comentario; ?></p>
            <?php endif; ?>

            <?php if ($usuario_logado): ?>
                <form action="../../backend/src/controllers/processa_comentario.php"
                      method="POST"
                      class="form-comentario">
                    <input type="hidden" name="series_idseries" value="<?php echo $idseries; ?>">
                    <label for="conteudo">
                        Comentando como <strong><?php echo $usuario_nome; ?></strong>
                    </label>
                    <textarea id="conteudo"
                              name="conteudo"
                              rows="4"
                              maxlength="1000"
                              placeholder="Escreva o que achou desta obra..."
                              required></textarea>
                    <div class="form-comentario-rodape">
                        <small class="contador-chars" aria-live="polite"></small>
                        <button type="submit" class="btn-principal">Publicar comentário</button>
                    </div>
                </form>
            <?php else: ?>
                <p class="aviso-login-comentario">
                    <a href="login.php?voltar_para=<?php echo urlencode("detalhes.php?id=$idseries"); ?>">Entre</a>
                    ou
                    <a href="cadastro.php">crie uma conta</a>
                    para deixar seu comentário.
                </p>
            <?php endif; ?>

            <?php if (count($comentarios) > 0): ?>
                <ol class="lista-comentarios">
                    <?php foreach ($comentarios as $comentario): ?>
                        <li class="comentario-item">
                            <header class="comentario-cabecalho">
                                <strong class="comentario-autor">
                                    <?php echo htmlspecialchars($comentario['autor']); ?>
                                </strong>
                                <time class="comentario-data"
                                      datetime="<?php echo htmlspecialchars($comentario['data_criacao']); ?>">
                                    <?php
                                        $data = new DateTime($comentario['data_criacao']);
                                        echo $data->format('d/m/Y \à\s H:i');
                                    ?>
                                </time>
                            </header>
                            <p class="comentario-texto">
                                <?php echo nl2br(htmlspecialchars($comentario['conteudo'])); ?>
                            </p>
                        </li>
                    <?php endforeach; ?>
                </ol>
            <?php else: ?>
                <p class="comentarios-vazio">Nenhum comentário ainda. Seja o primeiro!</p>
            <?php endif; ?>
        </section>

    </main>

    <footer>
            <p>© 2026</p>
            <a href="https://github.com/Carlos-Frazao" target="_blank" rel="noopener noreferrer" class="github-link">
                <img src="https://cdn-icons-png.flaticon.com/128/1051/1051326.png" alt="GitHub Logo" class="github-logo" width="26" height="26">
            </a>
        </footer>

    <script>
        // Contador de caracteres no textarea de comentário
        const textarea = document.getElementById('conteudo');
        const contador = document.querySelector('.contador-chars');
        if (textarea && contador) {
            function atualizarContador() {
                const restantes = 1000 - textarea.value.length;
                contador.textContent = restantes + ' caracteres restantes';
            }
            textarea.addEventListener('input', atualizarContador);
            atualizarContador();
        }
    </script>
</body>
</html>
