<?php
// Configurações do banco de dados (PostgreSQL local)
$host = 'aws-0-us-west-2.pooler.supabase.com';
$port = '6543';           // Porta padrão do PostgreSQL
$dbname = 'postgres'; // Nome do banco de dados que você criou no supabase
$usuario = 'postgres.ljtlkeybkqoxhmtggzzf';    // Usuário padrão do PostgreSQL
$senha = 'Frazao_0200';              // Defina a senha que você configurou no supabase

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
