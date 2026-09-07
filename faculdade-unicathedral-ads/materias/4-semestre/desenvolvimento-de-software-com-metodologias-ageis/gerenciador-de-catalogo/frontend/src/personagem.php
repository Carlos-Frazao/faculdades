<?php
require_once '../../backend/src/config/conexao.php';

if (!isset($_GET['id']) || (int) $_GET['id'] <= 0) {
    header("Location: index.php");
    exit;
}

$idpersonagens = (int) $_GET['id'];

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
    <link rel="stylesheet" href="./assets/css/style.css">
</head>
<body>
    <header>
        <h1>Gerenciamento de Catálogo</h1>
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
        <p>Catálogo desenvolvido para o projeto ksksksk</p>
    </footer>
</body>
</html>
