<?php
// 1. Conecta no banco (saindo do frontend e indo lá no backend buscar o arquivo)
session_start();
require_once '../../backend/src/config/conexao.php';

$usuario_logado = isset($_SESSION['usuario_logado'], $_SESSION['id_usuario']) && $_SESSION['usuario_logado'] === true;
$usuario_nome = $usuario_logado ? htmlspecialchars($_SESSION['usuario_nome']) : '';

// 2. Captar filtros da URL (GET)
$genero_filtro = $_GET['genero'] ?? '';
$decada_filtro = $_GET['decada'] ?? '';

// 3. Construir SQL dinâmico baseado nos filtros
$sql = "SELECT * FROM series WHERE 1=1";
$params = [];

if (!empty($genero_filtro) && $genero_filtro !== 'todos') {
    $sql .= " AND genero = :genero";
    $params[':genero'] = $genero_filtro;
}

if (!empty($decada_filtro) && $decada_filtro !== 'todos') {
    // Converter década para intervalo de anos
    $anos_decada = [
        '1950' => ['inicio' => 1950, 'fim' => 1959],
        '1960' => ['inicio' => 1960, 'fim' => 1969],
        '1970' => ['inicio' => 1970, 'fim' => 1979],
        '1980' => ['inicio' => 1980, 'fim' => 1989],
        '1990' => ['inicio' => 1990, 'fim' => 1999],
        '2000' => ['inicio' => 2000, 'fim' => 2009],
        '2010' => ['inicio' => 2010, 'fim' => 2019],
        '2020' => ['inicio' => 2020, 'fim' => 2029],
    ];
    if (isset($anos_decada[$decada_filtro])) {
        $sql .= " AND ano_lancamento BETWEEN :ano_inicio AND :ano_fim";
        $params[':ano_inicio'] = $anos_decada[$decada_filtro]['inicio'];
        $params[':ano_fim'] = $anos_decada[$decada_filtro]['fim'];
    }
}

$sql .= " ORDER BY idseries DESC";

// 4. Executar query com filtros
try {
    $stmt = $pdo->prepare($sql);
    foreach ($params as $key => $value) {
        $stmt->bindValue($key, $value);
    }
    $stmt->execute();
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
    <link rel="stylesheet" href="./assets/css/index.css">
    <link rel="icon" type="image/png" href="./components/favicon/favicon.png">   
</head>
<body>
    <header class="cabecalho-publico">
        <h1><a href="index.php">Gerenciamento de Catálogo</a></h1>
        <nav class="nav-conta" aria-label="Navegação de conta">
            <?php if ($usuario_logado): ?>
                <span class="nav-usuario">Olá, <strong><?php echo $usuario_nome; ?></strong></span>
                <a href="../../backend/src/controllers/logout_usuario.php">Sair</a>
            <?php else: ?>
                <a href="sobre.php">Sobre</a>
                <a href="login.php">Entrar</a>
                <a href="cadastro.php">Criar conta</a>
            <?php endif; ?>
        </nav>
    </header>

    <main class="container">
        <!-- Filtros de Busca -->
        <div class="filtros-container">
            <form method="GET" action="index.php" class="filtro-form">
                <div class="filtro-group">
                    <label for="genero">Gênero:</label>
                    <select name="genero" id="genero" class="filtro-select">
                        <option value="todos" <?php echo ($genero_filtro === '' || $genero_filtro === 'todos') ? 'selected' : ''; ?>>Todos os Gêneros</option>
                        <option value="Ação" <?php echo ($genero_filtro === 'Ação') ? 'selected' : ''; ?>>Ação</option>
                        <option value="Comédia" <?php echo ($genero_filtro === 'Comédia') ? 'selected' : ''; ?>>Comédia</option>
                        <option value="Drama" <?php echo ($genero_filtro === 'Drama') ? 'selected' : ''; ?>>Drama</option>
                        <option value="Suspense" <?php echo ($genero_filtro === 'Suspense') ? 'selected' : ''; ?>>Suspense</option>
                        <option value="Terror" <?php echo ($genero_filtro === 'Terror') ? 'selected' : ''; ?>>Terror</option>
                        <option value="Ficção Científica" <?php echo ($genero_filtro === 'Ficção Científica') ? 'selected' : ''; ?>>Ficção Científica</option>
                        <option value="Fantasia" <?php echo ($genero_filtro === 'Fantasia') ? 'selected' : ''; ?>>Fantasia</option>
                        <option value="Documentário" <?php echo ($genero_filtro === 'Documentário') ? 'selected' : ''; ?>>Documentário</option>
                        <option value="Animação" <?php echo ($genero_filtro === 'Animação') ? 'selected' : ''; ?>>Animação</option>
                        <option value="Romance" <?php echo ($genero_filtro === 'Romance') ? 'selected' : ''; ?>>Romance</option>
                        <option value="Crime" <?php echo ($genero_filtro === 'Crime') ? 'selected' : ''; ?>>Crime</option>
                        <option value="Musical" <?php echo ($genero_filtro === 'Musical') ? 'selected' : ''; ?>>Musical</option>
                    </select>
                </div>

                <div class="filtro-group">
                    <label for="decada">Década:</label>
                    <select name="decada" id="decada" class="filtro-select">
                        <option value="todos" <?php echo ($decada_filtro === '' || $decada_filtro === 'todos') ? 'selected' : ''; ?>>Todas as Décadas</option>
                        <option value="2020" <?php echo ($decada_filtro === '2020') ? 'selected' : ''; ?>>Anos 2020</option>
                        <option value="2010" <?php echo ($decada_filtro === '2010') ? 'selected' : ''; ?>>Anos 2010</option>
                        <option value="2000" <?php echo ($decada_filtro === '2000') ? 'selected' : ''; ?>>Anos 2000</option>
                        <option value="1990" <?php echo ($decada_filtro === '1990') ? 'selected' : ''; ?>>Anos 90</option>
                        <option value="1980" <?php echo ($decada_filtro === '1980') ? 'selected' : ''; ?>>Anos 80</option>
                        <option value="1970" <?php echo ($decada_filtro === '1970') ? 'selected' : ''; ?>>Anos 70</option>
                        <option value="1960" <?php echo ($decada_filtro === '1960') ? 'selected' : ''; ?>>Anos 60</option>
                        <option value="1950" <?php echo ($decada_filtro === '1950') ? 'selected' : ''; ?>>Anos 50</option>
                    </select>
                </div>

                <div class="filtro-botoes">
                    <button type="submit" class="btn-filtrar">🔍 Filtrar</button>
                    <a href="index.php" class="btn-limpar">Limpar Filtros</a>
                </div>
            </form>
        </div>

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
                echo "<p style='color: white;'>Nenhuma série cadastrada ainda.</p>";
            }
            ?>
        </div>
    </main>

    <footer>
        <p>© 2026</p>
        <a href="https://github.com/Carlos-Frazao" target="_blank" rel="noopener noreferrer" class="github-link">
            <img src="https://cdn-icons-png.flaticon.com/128/1051/1051326.png" alt="GitHub Logo" class="github-logo" width="26" height="26">
        </a>
    </footer>
</body>
</html>