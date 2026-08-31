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
    <!-- Reaproveitando o CSS enxuto da tela de editar_serie.php -->
    <style>
        body { background-color: #899bdd; font-family: Arial, sans-serif; display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }
        .form-container { background-color: #fff; padding: 30px; border-radius: 8px; box-shadow: 0 4px 10px rgba(0,0,0,0.1); width: 100%; max-width: 500px; }
        .form-container h2 { text-align: center; color: #333; margin-top: 0; }
        .form-group { margin-bottom: 15px; }
        .form-group label { display: block; margin-bottom: 5px; font-weight: bold; color: #555; }
        .form-group input, .form-group textarea, .form-group select { width: 100%; padding: 10px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box; }
        .btn-salvar { width: 100%; padding: 12px; background-color: #333; color: white; border: none; border-radius: 4px; font-size: 16px; cursor: pointer; transition: 0.3s; }
        .btn-salvar:hover { background-color: #555; }
        .btn-voltar { display: block; text-align: center; margin-top: 15px; text-decoration: none; color: #3583f8; font-weight: bold; }
    </style>
</head>
<body>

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
