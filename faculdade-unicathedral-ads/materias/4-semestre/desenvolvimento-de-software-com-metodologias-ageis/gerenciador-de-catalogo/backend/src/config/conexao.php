<?php
// Configurações de conexão PostgreSQL/Supabase.
// As credenciais podem vir de um arquivo .env (uso local) ou de variáveis de ambiente do sistema (Render, Heroku, etc).

$arquivo_env = dirname(__DIR__, 3) . '/.env';

$configuracoes = [];

// Se o arquivo .env existir (normalmente no seu ambiente local), lemos ele
if (file_exists($arquivo_env)) {
    $configuracoes = parse_ini_file($arquivo_env);
}

// Para cada variável, tentamos pegar primeiro do .env. Se não tiver, tentamos variáveis de ambiente do servidor (getenv)
$host = $configuracoes['DB_HOST'] ?? getenv('DB_HOST');
$port = $configuracoes['DB_PORT'] ?? getenv('DB_PORT');
$dbname = $configuracoes['DB_NAME'] ?? getenv('DB_NAME');
$usuario = $configuracoes['DB_USER'] ?? getenv('DB_USER');
$senha = $configuracoes['DB_PASSWORD'] ?? getenv('DB_PASSWORD');

// Limpeza das variaveis caso o getenv retorne false
$host = $host ?: '';
$port = $port ?: '';
$dbname = $dbname ?: '';
$usuario = $usuario ?: '';
$senha = $senha ?: '';

if ($host === '' || $port === '' || $dbname === '' || $usuario === '' || $senha === '') {
    die('Erro: Configurações do Banco de Dados estão vazias. Configure o arquivo .env (local) ou as Environment Variables no Render/Hospedagem.');
}

try {
    $pdo = new PDO("pgsql:host=$host;port=$port;dbname=$dbname", $usuario, $senha);
    $pdo->setAttribute(PDO::ATTR_ERRMODE, PDO::ERRMODE_EXCEPTION);
    $pdo->setAttribute(PDO::ATTR_DEFAULT_FETCH_MODE, PDO::FETCH_ASSOC);
    $pdo->exec("SET client_encoding TO 'UTF8'");
} catch (PDOException $e) {
    die('Erro ao conectar com o banco de dados. Verifique as credenciais no .env ou nas Environment Variables.');
}
?>
