<?php
// 1. Conecta no banco (saindo do frontend e indo lá no backend buscar o arquivo)
require_once '../../backend/src/config/conexao.php';

// 2. Busca as séries no banco (trazendo as mais recentes primeiro)
try {
    $sql = "SELECT * FROM series ORDER BY idseries DESC";
    $stmt = $pdo->query($sql);
    // Transforma o resultado em um Array do PHP
    $series_do_banco = $stmt->fetchAll(PDO::FETCH_ASSOC);
} catch (Exception $e) {
    echo "Erro ao carregar o catálogo: " . $e->getMessage();
    $series_do_banco = [];
}
?>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Gerenciador de Catálogo de Séries</title>
    <link rel="stylesheet" href="./assets/css/style.css">
</head>
<body>
    <header>
        <h1>Gerenciamento de Catálogo</h1>
    </header>
    
    <main class="container">
        <div class="cards">
            <?php 
            // 3. Verifica se tem alguma série no banco
            if (count($series_do_banco) > 0) {
                // Se tiver, faz um loop passando por cada uma delas
                foreach ($series_do_banco as $serie) {
                    // O PHP injeta o componente aqui, e o componente usa a variável $serie
                    include 'components/card_serie.php';
                }
            } else {
                // Se o banco estiver vazio, mostra um aviso amigável
                echo "<p style='color: white;'>Nenhuma série cadastrada ainda. Vá no painel admin para adicionar!</p>";
            }
            ?>
        </div>
    </main>

    <footer>
        <p>Catálogo desenvolvido para o projeto ksksksk</p>
    </footer>
</body>
</html>