<?php
require_once '../middlewares/verifica_login.php';
require_once '../config/conexao.php';

// 1. Busca todas as séries
$sql_series = "SELECT * FROM series ORDER BY idseries DESC";
$stmt_series = $pdo->query($sql_series);
$series_admin = $stmt_series->fetchAll(PDO::FETCH_ASSOC);

// 2. Busca todos os personagens vinculados às séries
$sql_personagens = "SELECT p.*, s.titulo AS serie_titulo
                     FROM personagens p
                     INNER JOIN series s ON p.series_idseries = s.idseries
                     ORDER BY p.idpersonagens DESC";
$stmt_personagens = $pdo->query($sql_personagens);
$personagens_admin = $stmt_personagens->fetchAll(PDO::FETCH_ASSOC);

// 3. Busca comentários com autor e série
$sql_comentarios = "SELECT c.idcomentarios, c.conteudo, c.data_criacao,
                           u.nome AS autor_nome, s.titulo AS serie_titulo, s.idseries
                    FROM comentarios c
                    JOIN usuarios u ON c.idusuarios_autor = u.idusuarios
                    JOIN series s ON c.series_idseries = s.idseries
                    ORDER BY c.data_criacao DESC";
$stmt_comentarios = $pdo->query($sql_comentarios);
$comentarios_admin = $stmt_comentarios->fetchAll(PDO::FETCH_ASSOC);

// 4. Busca total de curtidas por série
$sql_curtidas = "SELECT s.idseries, s.titulo, COUNT(c.idcurtidas) AS total_curtidas
                 FROM series s
                 LEFT JOIN curtidas c ON s.idseries = c.series_idseries
                 GROUP BY s.idseries, s.titulo
                 ORDER BY s.titulo";
$stmt_curtidas = $pdo->query($sql_curtidas);
$curtidas_admin = $stmt_curtidas->fetchAll(PDO::FETCH_ASSOC);
?>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Painel Admin - Gerenciamento</title>
    <link rel="stylesheet" href="assets/css/style.css">
</head>
<body>

    <header class="header-admin">
        <h1>Painel do Administrador</h1>
        <nav>
            <a href="../controllers/logout.php" class="btn-sair">Sair do Sistema</a>
        </nav>
    </header>

    <main class="container">
        <section class="card">

            <h2>Inserir no Catálogo</h2>

            <form action="../controllers/processa_cadastro.php" method="POST">

                <label>O que você vai inserir?</label>
                <select name="tipo_cadastro" id="tipo_cadastro" onchange="alternarFormulario()">
                    <option value="serie">Filme/Série</option>
                    <option value="personagem">Personagem</option>
                    <option value="comentarios">Comentários (Moderação)</option>
                    <option value="curtidas">Estatísticas de Curtidas</option>
                </select>

                <hr>

                <!-- SESSÃO FILME/SÉRIE -->
                <div id="secao_serie">
                    <h3>Dados do Filme/Série</h3>

                    <label>Título:</label>
                    <input type="text" name="titulo" id="titulo_serie">

                    <label>Descrição:</label>
                    <textarea name="descricao" id="descricao_serie" rows="3"></textarea>

                    <label>Ano Lançamento:</label>
                    <select name="ano_lancamento" id="ano_lancamento" required>
                        <option value="">Selecione o ano...</option>
                        <?php
                        $ano_atual = date("Y");
                        for ($ano = $ano_atual; $ano >= 1950; $ano--) {
                            echo "<option value=\"$ano\">$ano</option>";
                        }
                        ?>
                    </select>

                    <label>Gênero:</label>
                    <select name="genero" id="genero_serie">
                        <option value="">Selecione o gênero...</option>
                        <option value="Ação">Ação</option>
                        <option value="Comédia">Comédia</option>
                        <option value="Drama">Drama</option>
                        <option value="Suspense">Suspense</option>
                        <option value="Terror">Terror</option>
                        <option value="Ficção Científica">Ficção Científica</option>
                        <option value="Fantasia">Fantasia</option>
                        <option value="Documentário">Documentário</option>
                        <option value="Animação">Animação</option>
                        <option value="Romance">Romance</option>
                        <option value="Crime">Crime</option>
                        <option value="Musical">Musical</option>
                    </select>

                    <label>URL da Capa:</label>
                    <input type="text" name="url_capa" id="url_capa_serie">
                </div>

                <!-- SESSÃO PERSONAGEM -->
                <div id="secao_personagem" style="display: none;">
                    <h3>Dados do Personagem</h3>

                    <label>Nome do Personagem:</label>
                    <input type="text" name="nome_personagem" id="nome_personagem">

                    <label for="sinopse">Sinopse do Personagem:</label>
                    <input type="text" name="sinopse" id="dsinopse" placeholder="Informe a sinopse">
                    <textarea name="descricao" rows="4"><?php echo htmlspecialchars($personagem['descricao'] ?? ''); ?></textarea>
                                        
                    <label>URL da Foto:</label>
                    <input type="text" name="url_foto_personagem" id="url_foto_personagem">

                    <label>É de qual Filme/Série? (Chave Estrangeira):</label>
                    <select name="series_idseries" id="series_idseries">
                        <option value="">Selecione uma série...</option>
                        <?php foreach ($series_admin as $serie): ?>
                            <option value="<?php echo htmlspecialchars($serie['idseries']); ?>">
                                <?php echo htmlspecialchars($serie['titulo']); ?>
                            </option>
                        <?php endforeach; ?>
                    </select>
                </div>

                <div id="submit_button_wrapper">
                    <button type="submit">Salvar no Banco de Dados</button>
                </div>

            </form>

            <hr style="margin: 40px 0;">

            <!-- GERENCIAMENTO DE SÉRIES -->
            <div id="tabela_serie">
                <h2>Séries Cadastradas (Gerenciamento)</h2>

                <div class="table-container">
                    <table class="admin-table">
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Capa</th>
                                <th>Título</th>
                                <th>Ano</th>
                                <th>Ações</th>
                            </tr>
                        </thead>
                        <tbody>
                            <?php if (count($series_admin) > 0): ?>
                                <?php foreach ($series_admin as $serie): ?>
                                    <tr>
                                        <td><?php echo htmlspecialchars($serie['idseries']); ?></td>
                                        <td>
                                            <?php if (!empty($serie['url_capa'])): ?>
                                                <img src="<?php echo htmlspecialchars($serie['url_capa']); ?>" width="50" style="border-radius: 4px;" alt="Capa">
                                            <?php else: ?>
                                                <span>🎬</span>
                                            <?php endif; ?>
                                        </td>
                                        <td><?php echo htmlspecialchars($serie['titulo']); ?></td>
                                        <td><?php echo htmlspecialchars($serie['ano_lancamento']); ?></td>
                                        <td class="acoes">
                                            <a href="editar_serie.php?id=<?php echo $serie['idseries']; ?>">✏️ Editar</a>
                                            <a href="../controllers/deletar_serie.php?id=<?php echo $serie['idseries']; ?>" onclick="return confirm('Tem certeza que deseja excluir esta série?');">🗑️ Excluir</a>
                                        </td>
                                    </tr>
                                <?php endforeach; ?>
                            <?php else: ?>
                                <tr><td colspan="5" style="text-align: center; padding: 15px;">Nenhuma série cadastrada.</td></tr>
                            <?php endif; ?>
                        </tbody>
                    </table>
                </div>
            </div>

            <!-- GERENCIAMENTO DE PERSONAGENS -->
            <div id="tabela_personagem" style="display: none;">
                <h2>Personagens Cadastrados (Gerenciamento)</h2>

                <div class="table-container">
                    <table class="admin-table">
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Foto</th>
                                <th>Nome</th>
                                <th>Série Vinculada</th>
                                <th>Ações</th>
                            </tr>
                        </thead>
                        <tbody>
                            <?php if (count($personagens_admin) > 0): ?>
                                <?php foreach ($personagens_admin as $personagem): ?>
                                    <tr>
                                        <td><?php echo htmlspecialchars($personagem['idpersonagens']); ?></td>
                                        <td>
                                            <?php if (!empty($personagem['url_foto'])): ?>
                                                <img src="<?php echo htmlspecialchars($personagem['url_foto']); ?>" width="50" style="border-radius: 4px;" alt="Foto">
                                            <?php else: ?>
                                                <span>👤</span>
                                            <?php endif; ?>
                                        </td>
                                        <td><?php echo htmlspecialchars($personagem['nome']); ?></td>
                                        <td><?php echo htmlspecialchars($personagem['serie_titulo']); ?></td>
                                        <td class="acoes">
                                            <a href="editar_personagem.php?id=<?php echo $personagem['idpersonagens']; ?>">✏️ Editar</a>
                                            <a href="../controllers/deletar_personagem.php?id=<?php echo $personagem['idpersonagens']; ?>" onclick="return confirm('Tem certeza que deseja excluir este personagem?');">🗑️ Excluir</a>
                                        </td>
                                    </tr>
                                <?php endforeach; ?>
                            <?php else: ?>
                                <tr><td colspan="5" style="text-align: center; padding: 15px;">Nenhum personagem cadastrado.</td></tr>
                            <?php endif; ?>
                        </tbody>
                    </table>
                </div>
            </div>

            <!-- GERENCIAMENTO DE COMENTÁRIOS -->
            <div id="tabela_comentarios" style="display: none;">
                <h2>Comentários dos Usuários (Moderação)</h2>

                <div class="table-container">
                    <table class="admin-table">
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Autor</th>
                                <th>Série</th>
                                <th>Comentário</th>
                                <th>Data</th>
                                <th>Ações</th>
                            </tr>
                        </thead>
                        <tbody>
                            <?php if (count($comentarios_admin) > 0): ?>
                                <?php foreach ($comentarios_admin as $comentario): ?>
                                    <tr>
                                        <td><?php echo htmlspecialchars($comentario['idcomentarios']); ?></td>
                                        <td><?php echo htmlspecialchars($comentario['autor_nome']); ?></td>
                                        <td>
                                            <a href="../../frontend/src/detalhes.php?id=<?php echo $comentario['idseries']; ?>" target="_blank">
                                                <?php echo htmlspecialchars($comentario['serie_titulo']); ?>
                                            </a>
                                        </td>
                                        <td class="comentario-preview">
                                            <?php echo htmlspecialchars(mb_strimwidth($comentario['conteudo'], 0, 80, '...')); ?>
                                        </td>
                                        <td>
                                            <?php
                                                $data = new DateTime($comentario['data_criacao']);
                                                echo $data->format('d/m/Y H:i');
                                            ?>
                                        </td>
                                        <td class="acoes">
                                            <form action="../controllers/deletar_comentario.php" method="POST" style="display: inline;">
                                                <input type="hidden" name="idcomentario" value="<?php echo $comentario['idcomentarios']; ?>">
                                                <button type="submit" class="btn-excluir" onclick="return confirm('Tem certeza que deseja excluir este comentário?');">🗑️ Excluir</button>
                                            </form>
                                        </td>
                                    </tr>
                                <?php endforeach; ?>
                            <?php else: ?>
                                <tr><td colspan="6" style="text-align: center; padding: 15px;">Nenhum comentário encontrado.</td></tr>
                            <?php endif; ?>
                        </tbody>
                    </table>
                </div>
            </div>

            <!-- ESTATÍSTICAS DE CURTIDAS -->
            <div id="tabela_curtidas" style="display: none;">
                <h2>Curtidas por Série</h2>

                <div class="table-container">
                    <table class="admin-table">
                        <thead>
                            <tr>
                                <th>Série</th>
                                <th>Total de Curtidas</th>
                            </tr>
                        </thead>
                        <tbody>
                            <?php if (count($curtidas_admin) > 0): ?>
                                <?php foreach ($curtidas_admin as $curtida): ?>
                                    <tr>
                                        <td>
                                            <a href="../../frontend/src/detalhes.php?id=<?php echo $curtida['idseries']; ?>" target="_blank">
                                                <?php echo htmlspecialchars($curtida['titulo']); ?>
                                            </a>
                                        </td>
                                        <td class="total-curtidas">❤️ <?php echo (int) $curtida['total_curtidas']; ?></td>
                                    </tr>
                                <?php endforeach; ?>
                            <?php else: ?>
                                <tr><td colspan="2" style="text-align: center; padding: 15px;">Nenhuma série encontrada.</td></tr>
                            <?php endif; ?>
                        </tbody>
                    </table>
                </div>
            </div>

        </section>
    </main>

    <script src="assets/js/main.js"></script>

</body>
</html>
