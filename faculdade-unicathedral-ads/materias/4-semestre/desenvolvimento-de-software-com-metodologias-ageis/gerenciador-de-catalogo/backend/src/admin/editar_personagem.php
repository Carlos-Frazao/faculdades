<?php
require_once '../middlewares/verifica_login.php';
require_once '../config/conexao.php';

if (isset($_GET['id'])) {
    $id = $_GET['id'];

    // Busca dados do personagem
    $sql = "SELECT * FROM personagens WHERE idpersonagens = :id";
    $stmt = $pdo->prepare($sql);
    $stmt->bindValue(':id', $id);
    $stmt->execute();

    $personagem = $stmt->fetch(PDO::FETCH_ASSOC);

    if (!$personagem) {
        header("Location: personagens.php");
        exit;
    }

    // Busca as séries para o <select>
    $sql_series = "SELECT idseries, titulo FROM series ORDER BY titulo ASC";
    $stmt_series = $pdo->query($sql_series);
    $todas_series = $stmt_series->fetchAll(PDO::FETCH_ASSOC);

} else {
    header("Location: personagens.php");
    exit;
}
?>

<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Editar Personagem</title>
    <link rel="stylesheet" href="assets/css/style.css">
</head>
<body class="pagina-editar-personagem">

<div class="form-container">
    <h2>✏️ Editar Personagem</h2>

    <form action="../controllers/processa_edicao_personagem.php" method="POST">

        <!-- O ID escondido -->
        <input type="hidden" name="idpersonagens" value="<?php echo htmlspecialchars($personagem['idpersonagens']); ?>">

        <div class="form-group">
            <label>Nome do Personagem:</label>
            <input type="text" name="nome" value="<?php echo htmlspecialchars($personagem['nome']); ?>" required>
        </div>

        <div class="form-group">
            <label>URL da Foto (opcional):</label>
            <input type="text" name="url_foto" value="<?php echo htmlspecialchars($personagem['url_foto'] ?? ''); ?>">
        </div>

        <div class="form-group">
            <label>Descrição / História do Personagem:</label>
            <textarea name="descricao" rows="4"><?php echo htmlspecialchars($personagem['descricao'] ?? ''); ?></textarea>
        </div>

        <div class="form-group">
            <label>Série Vinculada:</label>
            <select name="series_idseries" required>
                <?php foreach ($todas_series as $serie): ?>
                    <?php
                        $selecionado = ($serie['idseries'] == $personagem['series_idseries']) ? 'selected' : '';
                    ?>
                    <option value="<?php echo htmlspecialchars($serie['idseries']); ?>" <?php echo $selecionado; ?>>
                        <?php echo htmlspecialchars($serie['titulo']); ?>
                    </option>
                <?php endforeach; ?>
            </select>
        </div>

        <button type="submit" class="btn-salvar">💾 Atualizar Personagem</button>
        <a href="personagens.php" class="btn-voltar">❌ Cancelar e Voltar</a>
    </form>
</div>

</body>
</html>
