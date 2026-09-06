<?php
// Configurações do banco de dados (PostgreSQL local)
$host = 'postgresql://postgres:Eduardo_0200@db.ljtlkeybkqoxhmtggzzf.supabase.co:5432/postgres';
$port = '5432';           // Porta padrão do PostgreSQL
$dbname = 'catalogo_serie';
$usuario = 'postgres';    // Usuário padrão do PostgreSQL
$senha = 'Eduardo_0200';              // Defina a senha que você configurou no supabase

try {
    // Cria a conexão PDO com PostgreSQL
    $pdo = new PDO("pgsql:host=$host;port=$port;dbname=$dbname", $usuario, $senha);

    // Configura o PDO para avisar se der algum erro no SQL
    $pdo->setAttribute(PDO::ATTR_ERRMODE, PDO::ERRMODE_EXCEPTION);

    // Configura o charset para UTF-8
    $pdo->exec("SET client_encoding TO 'UTF8'");

} catch (PDOException $e) {
    // Se der erro, para tudo e avisa
    die("Erro ao conectar com o banco de dados: " . $e->getMessage());
}
?>
