<?php
// Configurações de conexão PostgreSQL/Supabase.
// As credenciais locais ficam no arquivo .env, ignorado pelo Git.

$arquivo_env = dirname(__DIR__, 3) . '/.env';

if (!file_exists($arquivo_env)) {
    die('Arquivo .env não encontrado no caminho: ' . $arquivo_env . '<br>Copie .env.example para .env e preencha as credenciais do banco.');
}

$configuracoes = parse_ini_file($arquivo_env);

$host = $configuracoes['DB_HOST'] ?? '';
$port = $configuracoes['DB_PORT'] ?? '';
$dbname = $configuracoes['DB_NAME'] ?? '';
$usuario = $configuracoes['DB_USER'] ?? '';
$senha = $configuracoes['DB_PASSWORD'] ?? '';

if ($host === '' || $port === '' || $dbname === '' || $usuario === '' || $senha === '') {
    die('Configure todas as variáveis DB_* no arquivo .env.');
}

try {
    $pdo = new PDO("pgsql:host=$host;port=$port;dbname=$dbname", $usuario, $senha);
    $pdo->setAttribute(PDO::ATTR_ERRMODE, PDO::ERRMODE_EXCEPTION);
    $pdo->setAttribute(PDO::ATTR_DEFAULT_FETCH_MODE, PDO::FETCH_ASSOC);
    $pdo->exec("SET client_encoding TO 'UTF8'");
} catch (PDOException $e) {
    die('Erro ao conectar com o banco de dados. Verifique as configurações do .env.');
}
?>
