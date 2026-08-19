<?php
// 1. O Cão de Guarda
require_once '../middlewares/verifica_login.php';

// 2. A Conexão com o banco
require_once '../config/conexao.php';

// 3. Pega o ID que veio na URL quando você clicou no botão "Editar"
if (isset($_GET['id'])) {
    $id = $_GET['id'];
    
    // Busca os dados APENAS dessa série específica
    $sql = "SELECT * FROM series WHERE idseries = :id";
    $stmt = $pdo->prepare($sql);
    $stmt->bindValue(':id', $id);
    $stmt->execute();
    
    $serie_edit = $stmt->fetch(PDO::FETCH_ASSOC);

    // Se o meliante tentar digitar um ID falso na URL, chuta ele de volta pro painel
    if (!$serie_edit) {
        header("Location: index.php");
        exit;
    }
} else {
    // Se acessar a página direto sem clicar no botão, volta pro painel
    header("Location: index.php");
    exit;
}
?>

<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Editar Catálogo</title>
    <!-- Um CSS básico só para essa tela não ficar bagunçada -->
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
    <h2>✏️ Editar Série</h2>

    <!-- ATENÇÃO: Esse form vai mandar os dados para um arquivo novo chamado processa_edicao.php -->
    <form action="../controllers/processa_edicao.php" method="POST">
        
        <!-- O CAMPO ESCONDIDO: O sistema precisa do ID para saber quem atualizar -->
        <input type="hidden" name="idseries" value="<?php echo htmlspecialchars($serie_edit['idseries']); ?>">

        <div class="form-group">
            <label>Título:</label>
            <!-- value="..." puxa o texto para dentro da caixinha -->
            <input type="text" name="titulo" value="<?php echo htmlspecialchars($serie_edit['titulo']); ?>" required>
        </div>

        <div class="form-group">
            <label>Descrição:</label>
            <!-- Textarea não tem value, o texto vai no meio das tags -->
            <textarea name="descricao" rows="4" required><?php echo htmlspecialchars($serie_edit['descricao']); ?></textarea>
        </div>

        <div class="form-group">
            <label>Ano Lançamento:</label>
            <select name="ano_lancamento" required>
                <?php
                $ano_atual = date("Y"); 
                for ($ano = $ano_atual; $ano >= 1950; $ano--) {
                    $selecionado = ($ano == $serie_edit['ano_lancamento']) ? 'selected' : '';
                    echo "<option value=\"$ano\" $selecionado>$ano</option>";
                }
                ?>
            </select>
        </div>

        <div class="form-group">
            <label>URL da Capa:</label>
            <input type="text" name="url_capa" value="<?php echo htmlspecialchars($serie_edit['url_capa']); ?>" required>
        </div>

        <button type="submit" class="btn-salvar">Salvar Alterações</button>
        <a href="index.php" class="btn-voltar">Cancelar e Voltar</a>
    </form>
</div>

</body>
</html>