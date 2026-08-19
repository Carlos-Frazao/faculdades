<?php require_once '../middlewares/verifica_login.php'; ?>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Painel Admin - Gerenciamento</title>
    <!-- Apontando para o CSS organizado -->
    <link rel="stylesheet" href="assets/css/style.css">
</head>
<body>

    <header class="header-admin">
        <h1>Painel do Administrador</h1>
        <a href="../controllers/logout.php" class="btn-sair">Sair do Sistema</a>
    </header>

    <main class="container">
        <section class="card">
            
            <h2>Inserir no Catálogo</h2>

            <form action="../controllers/processa_cadastro.php" method="POST">
                
                <label>O que você vai inserir?</label>
                <select name="tipo_cadastro" id="tipo_cadastro" onchange="alternarFormulario()">
                    <option value="serie">Filme/Série</option>
                    <option value="personagem">Personagem</option>
                </select>

                <hr>

                <!-- SESSÃO FILME/SÉRIE -->
                <div id="secao_serie">
                    <h3>Dados do Filme/Série</h3>
                    
                    <label>Título:</label>
                    <input type="text" name="titulo">

                    <label>Descrição:</label>
                    <textarea name="descricao" rows="3"></textarea>

                    <label>Ano Lançamento:</label>
                    <select name="ano_lancamento" id="ano_lancamento" required>
                        <option value="">Selecione o ano...</option>
                        <?php
                        // Pega o ano atual automaticamente pelo servidor
                        $ano_atual = date("Y"); 
                        
                        // Faz um loop do ano atual descendo até 1950
                        for ($ano = $ano_atual; $ano >= 1950; $ano--) {
                            echo "<option value=\"$ano\">$ano</option>";
                        }
                        ?>
                    </select>

                    <label>URL da Capa:</label>
                    <input type="text" name="url_capa">
                </div>

                <!-- SESSÃO PERSONAGEM -->
                <!-- Esse display: none continua aqui para a div começar escondida -->
                <div id="secao_personagem" style="display: none;">
                    <h3>Dados do Personagem</h3>
                    
                    <label>Nome do Personagem:</label>
                    <input type="text" name="nome_personagem">

                    <label>URL da Foto:</label>
                    <input type="text" name="url_foto_personagem">

                    <label>É de qual Filme/Série? (Chave Estrangeira):</label>
                    <select name="series_idseries">
                        <option value="">Selecione uma série...</option>
                        <option value="1">Breaking Bad (Exemplo)</option>
                        <option value="2">Mr. Robot (Exemplo)</option>
                    </select>
                </div>

                <button type="submit">Salvar no Banco de Dados</button>

            </form>

            <!-- Read = ler  e  buscando todo o conteúdo do banco e jogando na tela admin com botão de [ATUALIZAR E EXCLUIR] -->
            <hr style="margin: 40px 0;">
            <h2>Séries Cadastradas (Gerenciamento)</h2>

            <table style="width: 100%; margin-top: 20px; text-align: left; border-collapse: collapse;">
                <thead>
                    <tr style="background-color: #3583f8; color: white;">
                        <th style="padding: 10px;">ID</th>
                        <th style="padding: 10px;">Capa</th>
                        <th style="padding: 10px;">Título</th>
                        <th style="padding: 10px;">Ano</th>
                        <th style="padding: 10px;">Ações</th>
                    </tr>
                </thead>
                <tbody>
                    <?php
                    // 1. Puxa a conexão e busca as séries
                    require_once '../config/conexao.php';
                    $sql = "SELECT * FROM series ORDER BY idseries DESC";
                    $stmt = $pdo->query($sql);
                    $series_admin = $stmt->fetchAll(PDO::FETCH_ASSOC);

                    // 2. Monta as linhas da tabela
                    if (count($series_admin) > 0) {
                        foreach ($series_admin as $serie) {
                            echo "<tr style='border-bottom: 1px solid #ccc;'>";
                            echo "<td style='padding: 10px;'>" . htmlspecialchars($serie['idseries']) . "</td>";
                            echo "<td style='padding: 10px;'><img src='" . htmlspecialchars($serie['url_capa']) . "' width='50' style='border-radius: 4px;'></td>";
                            echo "<td style='padding: 10px;'>" . htmlspecialchars($serie['titulo']) . "</td>";
                            echo "<td style='padding: 10px;'>" . htmlspecialchars($serie['ano_lancamento']) . "</td>";
                            
                            // 3. Os botões de U (Update) e D (Delete) com o ID na URL
                            echo "<td style='padding: 10px;'>
                                    <a href='editar_serie.php?id=" . $serie['idseries'] . "' style='text-decoration: none;'>✏️ Editar</a> &nbsp;|&nbsp; 
                                    <a href='../controllers/deletar_serie.php?id=" . $serie['idseries'] . "' style='text-decoration: none;' onclick=\"return confirm('Tem certeza que o meliante deseja excluir a série " . htmlspecialchars($serie['titulo']) . "?');\">🗑️ Excluir</a>
                                </td>";
                            echo "</tr>";
                        }
                    } else {
                        echo "<tr><td colspan='5' style='padding: 10px; text-align: center;'>Nenhuma série cadastrada.</td></tr>";
                    }
                    ?>
                </tbody>
            </table>

        </section>
    </main>

    <script src="assets/js/main.js"></script>
    
</body>
</html>