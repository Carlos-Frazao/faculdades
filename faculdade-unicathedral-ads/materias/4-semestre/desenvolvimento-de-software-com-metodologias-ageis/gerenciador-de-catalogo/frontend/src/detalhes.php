<?php
// 1. Conecta ao banco de dados
require_once '../../backend/src/config/conexao.php';

// 2. Valida se o ID da série foi passado via GET na URL
if (!isset($_GET['id']) || empty($_GET['id'])) {
    header("Location: index.php");
    exit;
}

$idseries = (int) $_GET['id'];

try {
    // 3. Busca as informações detalhadas da série
    $sql_serie = "SELECT * FROM series WHERE idseries = :id";
    $stmt_serie = $pdo->prepare($sql_serie);
    $stmt_serie->bindValue(':id', $idseries, PDO::PARAM_INT);
    $stmt_serie->execute();
    $serie = $stmt_serie->fetch(PDO::FETCH_ASSOC);

    // Se a série não existir no banco, redireciona para a home
    if (!$serie) {
        header("Location: index.php");
        exit;
    }

    // 4. Busca os personagens vinculados a essa série (Foreign Key)
    $sql_personagens = "SELECT * FROM personagens WHERE series_idseries = :id ORDER BY nome ASC";
    $stmt_personagens = $pdo->prepare($sql_personagens);
    $stmt_personagens->bindValue(':id', $idseries, PDO::PARAM_INT);
    $stmt_personagens->execute();
    $personagens = $stmt_personagens->fetchAll(PDO::FETCH_ASSOC);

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
    <link rel="stylesheet" href="./assets/css/style.css">
</head>
<body>
    <header>
        <h1>Gerenciamento de Catálogo</h1>
    </header>

    <main class="detalhes-container">

        <!-- Card Principal com Informações da Série -->
        <section class="serie-hero">
            <img src="<?php echo htmlspecialchars($serie['url_capa']); ?>" alt="Capa de <?php echo htmlspecialchars($serie['titulo']); ?>">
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

        <!-- Seção do Elenco / Personagens -->
        <section class="elenco-secao">
            <h2>👥 Elenco / Personagens</h2>

            <?php if (count($personagens) > 0): ?>
                <div class="personagens-grid">
                    <?php foreach ($personagens as $personagem): ?>
                        <a class="personagem-card-link" href="personagem.php?id=<?php echo (int) $personagem['idpersonagens']; ?>">
                            <div class="personagem-card">
                                <?php if (!empty($personagem['url_foto'])): ?>
                                    <img src="<?php echo htmlspecialchars($personagem['url_foto']); ?>" alt="Foto de <?php echo htmlspecialchars($personagem['nome']); ?>">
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

    </main>

    <footer>
        <p>Catálogo desenvolvido para o projeto ksksksk</p>
    </footer>
</body>
</html>
