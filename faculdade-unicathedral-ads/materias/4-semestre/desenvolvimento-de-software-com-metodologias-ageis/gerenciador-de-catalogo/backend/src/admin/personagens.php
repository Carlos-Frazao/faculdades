<?php
// 1. O Cão de Guarda: Bloqueia invasores
require_once '../middlewares/verifica_login.php';

// 2. A Conexão com o banco
require_once '../config/conexao.php';

// 3. Buscar todas as séries para preencher o select (Foreign Key)
$sql_series = "SELECT idseries, titulo FROM series ORDER BY titulo ASC";
$stmt_series = $pdo->query($sql_series);
$series_disponiveis = $stmt_series->fetchAll(PDO::FETCH_ASSOC);

// 4. Buscar todos os personagens já cadastrados (com JOIN para pegar o nome da série)
$sql_personagens = "SELECT p.*, s.titulo as serie_titulo
                     FROM personagens p
                     INNER JOIN series s ON p.series_idseries = s.idseries
                     ORDER BY p.idpersonagens DESC";
$stmt_personagens = $pdo->query($sql_personagens);
$personagens_cadastrados = $stmt_personagens->fetchAll(PDO::FETCH_ASSOC);
?>

<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Gerenciar Personagens - Painel Admin</title>
    <link rel="stylesheet" href="assets/css/style.css">
</head>
<body>

    <header class="header-admin">
        <h1>Gerenciamento de Personagens</h1>
        <nav>
            <a href="index.php">⬅️ Voltar ao Painel</a>
            <a href="../controllers/logout.php" class="btn-sair">Sair do Sistema</a>
        </nav>
    </header>

    <main class="container">
        <section class="card">

            <h2>Cadastrar Novo Personagem</h2>
            <p class="texto-ajuda">
                Lembre-se: todo personagem precisa estar vinculado a uma série existente.
            </p>

            <form action="../controllers/processa_cadastro_personagem.php" method="POST">

                <label for="nome">Nome do Personagem:</label>
                <input type="text" name="nome" id="nome" placeholder="Ex: Walter White" required>

                <label for="sinopse">Sinopse do Personagem:</label>
                <input type="text" name="sinopse" id="sinopse" placeholder="Informe a sinopse"required>

                <label for="url_foto">URL da Foto do Personagem:</label>
                <input type="text" name="url_foto" id="url_foto" placeholder="https://exemplo.com/foto.jpg">

                <label for="descricao">Descrição / História do Personagem:</label>
                <textarea name="descricao" id="descricao" rows="4" placeholder="Escreva um pouco sobre a história e o papel do personagem na série..."></textarea>

                <label for="series_idseries">Vincular à Série:</label>
                <select name="series_idseries" id="series_idseries" required>
                    <option value="">Selecione uma série...</option>
                    <?php foreach ($series_disponiveis as $serie): ?>
                        <option value="<?php echo htmlspecialchars($serie['idseries']); ?>">
                            <?php echo htmlspecialchars($serie['titulo']); ?>
                        </option>
                    <?php endforeach; ?>
                </select>

                <button type="submit" class="btn-sucesso">💾 Salvar Personagem</button>
            </form>

            <hr>

            <h2>Personagens Cadastrados</h2>

            <div class="table-container">
                <table class="admin-table">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Foto</th>
                            <th>Nome do Personagem</th>
                            <th>Série Vinculada</th>
                            <th>Ações</th>
                        </tr>
                    </thead>
                    <tbody>
                        <?php if (count($personagens_cadastrados) > 0): ?>
                            <?php foreach ($personagens_cadastrados as $personagem): ?>
                                <tr>
                                    <td><?php echo htmlspecialchars($personagem['idpersonagens']); ?></td>
                                    <td>
                                        <?php if (!empty($personagem['url_foto'])): ?>
                                            <img class="personagem-miniatura" src="<?php echo htmlspecialchars($personagem['url_foto']); ?>"
                                                 width="50"
                                                 alt="Foto">
                                        <?php else: ?>
                                            <span class="personagem-sem-foto">👤</span>
                                        <?php endif; ?>
                                    </td>
                                    <td><?php echo htmlspecialchars($personagem['nome']); ?></td>
                                    <td><?php echo htmlspecialchars($personagem['serie_titulo']); ?></td>
                                    <td class="acoes">
                                        <a href="editar_personagem.php?id=<?php echo $personagem['idpersonagens']; ?>">✏️ Editar</a>
                                        <a href="../controllers/deletar_personagem.php?id=<?php echo $personagem['idpersonagens']; ?>"
                                           onclick="return confirm('Tem certeza?');">
                                            🗑️ Excluir
                                        </a>
                                    </td>
                                </tr>
                            <?php endforeach; ?>
                        <?php else: ?>
                            <tr>
                                <td colspan="5" class="tabela-vazia">Nenhum personagem cadastrado.</td>
                            </tr>
                        <?php endif; ?>
                    </tbody>
                </table>
            </div>
        </section>
    </main>

</body>
</html>
