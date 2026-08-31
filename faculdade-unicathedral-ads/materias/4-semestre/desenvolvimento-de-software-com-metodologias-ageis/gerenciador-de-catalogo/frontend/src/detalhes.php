<?php
// 1. Conecta ao banco de dados
require_once '../../backend/src/config/conexao.php';

// 2. Valida se o ID da série foi passado via GET na URL
if (!isset($_GET['id']) || empty($_GET['id'])) {
    header("Location: index.php");
    exit;
}

$idseries = (int) $_GET['id'];

try {
    // 3. Busca as informações detalhadas da série
    $sql_serie = "SELECT * FROM series WHERE idseries = :id";
    $stmt_serie = $pdo->prepare($sql_serie);
    $stmt_serie->bindValue(':id', $idseries, PDO::PARAM_INT);
    $stmt_serie->execute();
    $serie = $stmt_serie->fetch(PDO::FETCH_ASSOC);

    // Se a série não existir no banco, redireciona para a home
    if (!$serie) {
        header("Location: index.php");
        exit;
    }

    // 4. Busca os personagens vinculados a essa série (Foreign Key)
    $sql_personagens = "SELECT * FROM personagens WHERE series_idseries = :id ORDER BY nome ASC";
    $stmt_personagens = $pdo->prepare($sql_personagens);
    $stmt_personagens->bindValue(':id', $idseries, PDO::PARAM_INT);
    $stmt_personagens->execute();
    $personagens = $stmt_personagens->fetchAll(PDO::FETCH_ASSOC);

} catch (Exception $e) {
    die("Erro ao carregar os detalhes: " . $e->getMessage());
}
?>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><?php echo htmlspecialchars($serie['titulo']); ?> - Detalhes</title>
    <link rel="stylesheet" href="./assets/css/style.css">
    <style>
        .detalhes-container {
            max-width: 1000px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .serie-hero {
            display: flex;
            gap: 30px;
            background: #ffffff;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 4px 12px rgba(0,0,0,0.1);
        }

        .serie-hero img {
            width: 280px;
            height: 400px;
            object-fit: cover;
            border-radius: 6px;
            flex-shrink: 0;
            background-color: #eaeaea;
        }

        .serie-info {
            display: flex;
            flex-direction: column;
            justify-content: space-between;
        }

        .serie-info h1 {
            font-size: 2rem;
            color: #222;
            margin-bottom: 10px;
        }

        .serie-badge {
            display: inline-block;
            background-color: #3583f8;
            color: white;
            padding: 4px 10px;
            border-radius: 4px;
            font-size: 0.9rem;
            font-weight: bold;
            margin-bottom: 15px;
            width: fit-content;
        }

        .serie-descricao {
            font-size: 1.05rem;
            line-height: 1.6;
            color: #444;
            margin-bottom: 20px;
        }

        .btn-voltar {
            display: inline-block;
            background-color: #333;
            color: white;
            padding: 10px 18px;
            text-decoration: none;
            border-radius: 4px;
            font-weight: bold;
            width: fit-content;
            transition: background-color 0.2s;
        }

        .btn-voltar:hover {
            background-color: #555;
        }

        /* Seção do Elenco / Personagens */
        .elenco-secao {
            margin-top: 40px;
            background: #ffffff;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 4px 12px rgba(0,0,0,0.1);
        }

        .elenco-secao h2 {
            font-size: 1.5rem;
            color: #222;
            margin-bottom: 20px;
            border-bottom: 2px solid #3583f8;
            padding-bottom: 8px;
        }

        .personagens-grid {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(140px, 1fr));
            gap: 20px;
        }

        .personagem-card {
            text-align: center;
            background: #f8f9fa;
            padding: 15px 10px;
            border-radius: 6px;
            border: 1px solid #e0e0e0;
        }

        .personagem-card img {
            width: 100px;
            height: 100px;
            border-radius: 50%;
            object-fit: cover;
            margin-bottom: 10px;
            background-color: #ddd;
        }

        .personagem-card .sem-foto {
            width: 100px;
            height: 100px;
            border-radius: 50%;
            background-color: #ccc;
            display: flex;
            align-items: center;
            justify-content: center;
            margin: 0 auto 10px auto;
            font-size: 2rem;
            color: #666;
        }

        .personagem-card h3 {
            font-size: 0.95rem;
            color: #333;
            word-wrap: break-word;
        }

        @media (max-width: 768px) {
            .serie-hero {
                flex-direction: column;
                align-items: center;
                text-align: center;
            }

            .serie-hero img {
                width: 100%;
                max-width: 250px;
                height: auto;
            }

            .serie-info {
                align-items: center;
            }
        }
    </style>
</head>
<body>
    <header>
        <h1>Gerenciamento de Catálogo</h1>
    </header>

    <main class="detalhes-container">

        <!-- Card Principal com Informações da Série -->
        <section class="serie-hero">
            <img src="<?php echo htmlspecialchars($serie['url_capa']); ?>" alt="Capa de <?php echo htmlspecialchars($serie['titulo']); ?>">
            <div class="serie-info">
                <div>
                    <h1><?php echo htmlspecialchars($serie['titulo']); ?></h1>
                    <span class="serie-badge">Ano: <?php echo htmlspecialchars($serie['ano_lancamento']); ?></span>
                    <p class="serie-descricao"><?php echo nl2br(htmlspecialchars($serie['descricao'])); ?></p>
                </div>
                <a href="index.php" class="btn-voltar">⬅️ Voltar ao Catálogo</a>
            </div>
        </section>

        <!-- Seção do Elenco / Personagens -->
        <section class="elenco-secao">
            <h2>👥 Elenco / Personagens</h2>

            <?php if (count($personagens) > 0): ?>
                <div class="personagens-grid">
                    <?php foreach ($personagens as $personagem): ?>
                        <div class="personagem-card">
                            <?php if (!empty($personagem['url_foto'])): ?>
                                <img src="<?php echo htmlspecialchars($personagem['url_foto']); ?>" alt="Foto de <?php echo htmlspecialchars($personagem['nome']); ?>">
                            <?php else: ?>
                                <div class="sem-foto">👤</div>
                            <?php endif; ?>
                            <h3><?php echo htmlspecialchars($personagem['nome']); ?></h3>
                        </div>
                    <?php endforeach; ?>
                </div>
            <?php else: ?>
                <p style="color: #666; font-style: italic;">Nenhum personagem cadastrado para esta obra ainda.</p>
            <?php endif; ?>
        </section>

    </main>

    <footer>
        <p>Catálogo desenvolvido para o projeto ksksksk</p>
    </footer>
</body>
</html>
