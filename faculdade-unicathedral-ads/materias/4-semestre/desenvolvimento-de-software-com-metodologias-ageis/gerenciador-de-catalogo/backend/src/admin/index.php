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
                    <select name="ano_lancamento">
                        <option value="2024">2024</option>
                        <option value="2025">2025</option>
                        <option value="2026">2026</option>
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

        </section>
    </main>

    <script src="assets/js/main.js"></script>
    
</body>
</html>