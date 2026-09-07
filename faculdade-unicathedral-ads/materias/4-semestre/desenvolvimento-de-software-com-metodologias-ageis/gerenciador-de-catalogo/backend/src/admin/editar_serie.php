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
    <link rel="stylesheet" href="assets/css/style.css">
</head>
<body class="pagina-editar-personagem">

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
            <label>Gênero:</label>
            <select name="genero" required>
                <option value="">Selecione o gênero...</option>
                <?php
                $generos = ['Ação', 'Comédia', 'Drama', 'Suspense', 'Terror', 'Ficção Científica', 'Fantasia', 'Documentário', 'Animação', 'Romance', 'Crime', 'Musical'];
                foreach ($generos as $genero) {
                    $selecionado = ($genero == $serie_edit['genero']) ? 'selected' : '';
                    echo "<option value=\"$genero\" $selecionado>$genero</option>";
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