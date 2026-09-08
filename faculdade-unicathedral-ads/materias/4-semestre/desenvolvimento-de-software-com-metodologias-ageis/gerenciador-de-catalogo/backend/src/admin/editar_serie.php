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

    // 4. Busca todos os comentários desta série para moderação
    $sql_comentarios = "SELECT c.idcomentarios, c.conteudo, c.data_criacao, c.oculto,
                               u.nome AS autor_nome
                        FROM comentarios c
                        JOIN usuarios u ON c.idusuarios_autor = u.idusuarios
                        WHERE c.series_idseries = :id
                        ORDER BY c.data_criacao DESC";
    $stmt_c = $pdo->prepare($sql_comentarios);
    $stmt_c->execute([':id' => $id]);
    $comentarios_serie = $stmt_c->fetchAll(PDO::FETCH_ASSOC);

} else {
    // Se acessar a página direto sem clicar no botão, volta pro painel
    header("Location: index.php");
    exit;
}

// Mensagens de feedback vindas dos controllers
$sucesso = htmlspecialchars($_GET['sucesso'] ?? '');
$erro    = htmlspecialchars($_GET['erro'] ?? '');
?>

<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Editar Série</title>
    <link rel="stylesheet" href="assets/css/style.css">
    <style>
        /* Seção de moderação de comentários */
        .secao-comentarios-admin {
            margin-top: 40px;
            border-top: 2px solid #e0e0e0;
            padding-top: 30px;
        }
        .secao-comentarios-admin h3 {
            font-size: 1.2rem;
            margin-bottom: 16px;
            color: #333;
        }
        .comentario-card {
            background: #f9f9f9;
            border: 1px solid #e0e0e0;
            border-radius: 8px;
            padding: 14px 16px;
            margin-bottom: 12px;
        }
        .comentario-card.oculto {
            background: #fff3f3;
            border-color: #f5c2c2;
            opacity: 0.8;
        }
        .comentario-meta {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 8px;
            font-size: 0.85rem;
            color: #666;
        }
        .comentario-autor {
            font-weight: bold;
            color: #333;
        }
        .badge-oculto {
            background: #e74c3c;
            color: #fff;
            font-size: 0.72rem;
            padding: 2px 8px;
            border-radius: 12px;
            margin-left: 8px;
        }
        .comentario-texto {
            color: #444;
            font-size: 0.95rem;
            margin-bottom: 12px;
            line-height: 1.5;
        }
        .acoes-comentario {
            display: flex;
            gap: 8px;
        }
        .btn-ocultar {
            background: #f39c12;
            color: #fff;
            border: none;
            padding: 6px 14px;
            border-radius: 6px;
            cursor: pointer;
            font-size: 0.85rem;
        }
        .btn-ocultar:hover { background: #d68910; }
        .btn-exibir {
            background: #27ae60;
            color: #fff;
            border: none;
            padding: 6px 14px;
            border-radius: 6px;
            cursor: pointer;
            font-size: 0.85rem;
        }
        .btn-exibir:hover { background: #1e8449; }
        .btn-excluir-comentario {
            background: #e74c3c;
            color: #fff;
            border: none;
            padding: 6px 14px;
            border-radius: 6px;
            cursor: pointer;
            font-size: 0.85rem;
        }
        .btn-excluir-comentario:hover { background: #c0392b; }
        .mensagem-feedback {
            padding: 10px 16px;
            border-radius: 6px;
            margin-bottom: 16px;
            font-size: 0.9rem;
        }
        .mensagem-sucesso { background: #d4edda; color: #155724; border: 1px solid #c3e6cb; }
        .mensagem-erro    { background: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; }
        .sem-comentarios  { color: #888; font-style: italic; font-size: 0.9rem; }
    </style>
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

    <!-- =========================================== -->
    <!-- SEÇÃO DE MODERAÇÃO DE COMENTÁRIOS DA SÉRIE  -->
    <!-- =========================================== -->
    <div class="secao-comentarios-admin">
        <h3>💬 Comentários desta Série (<?php echo count($comentarios_serie); ?>)</h3>

        <?php if ($sucesso): ?>
            <p class="mensagem-feedback mensagem-sucesso">✅ <?php echo $sucesso; ?></p>
        <?php endif; ?>
        <?php if ($erro): ?>
            <p class="mensagem-feedback mensagem-erro">❌ <?php echo $erro; ?></p>
        <?php endif; ?>

        <?php if (count($comentarios_serie) === 0): ?>
            <p class="sem-comentarios">Nenhum comentário ainda nesta série.</p>
        <?php else: ?>
            <?php foreach ($comentarios_serie as $c): ?>
                <div class="comentario-card <?php echo $c['oculto'] ? 'oculto' : ''; ?>">
                    <div class="comentario-meta">
                        <span>
                            <span class="comentario-autor"><?php echo htmlspecialchars($c['autor_nome']); ?></span>
                            <?php if ($c['oculto']): ?>
                                <span class="badge-oculto">🙈 Oculto</span>
                            <?php endif; ?>
                        </span>
                        <span><?php
                            try {
                                $data = new DateTime($c['data_criacao']);
                                echo $data->format('d/m/Y \à\s H:i');
                            } catch (Exception $e) {
                                echo htmlspecialchars($c['data_criacao']);
                            }
                        ?></span>
                    </div>

                    <p class="comentario-texto"><?php echo nl2br(htmlspecialchars($c['conteudo'])); ?></p>

                    <div class="acoes-comentario">
                        <!-- Botão Ocultar / Exibir (alterna) -->
                        <form action="../controllers/ocultar_comentario.php" method="POST" style="display:inline;">
                            <input type="hidden" name="idcomentario" value="<?php echo $c['idcomentarios']; ?>">
                            <input type="hidden" name="idseries"     value="<?php echo $serie_edit['idseries']; ?>">
                            <?php if ($c['oculto']): ?>
                                <button type="submit" class="btn-exibir">👁️ Exibir</button>
                            <?php else: ?>
                                <button type="submit" class="btn-ocultar"
                                        onclick="return confirm('Ocultar este comentário da interface pública?');">
                                    🙈 Ocultar
                                </button>
                            <?php endif; ?>
                        </form>

                        <!-- Botão Apagar permanentemente -->
                        <form action="../controllers/deletar_comentario.php" method="POST" style="display:inline;">
                            <input type="hidden" name="idcomentario" value="<?php echo $c['idcomentarios']; ?>">
                            <input type="hidden" name="idseries"     value="<?php echo $serie_edit['idseries']; ?>">
                            <button type="submit" class="btn-excluir-comentario"
                                    onclick="return confirm('Apagar permanentemente este comentário? Esta ação não pode ser desfeita.');">
                                🗑️ Apagar
                            </button>
                        </form>
                    </div>
                </div>
            <?php endforeach; ?>
        <?php endif; ?>
    </div>

</div>

</body>
</html>
