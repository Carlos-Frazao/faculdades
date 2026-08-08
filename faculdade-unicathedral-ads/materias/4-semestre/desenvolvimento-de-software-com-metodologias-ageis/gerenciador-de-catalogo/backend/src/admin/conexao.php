<?php
// Configurações do banco de dados (padrão do XAMPP)
$host = 'localhost';
$dbname = 'catalogo_serie';
$usuario = 'root';
$senha = '';

try {
    // Cria a conexão PDO
    $pdo = new PDO("mysql:host=$host;dbname=$dbname;charset=utf8", $usuario, $senha);
    
    // Configura o PDO para avisar se der algum erro no SQL (salva muito tempo na hora de debugar)
    $pdo->setAttribute(PDO::ATTR_ERRMODE, PDO::ERRMODE_EXCEPTION);
    
} catch (PDOException $e) {
    // Se der erro, para tudo e avisa
    die("Erro ao conectar com o banco de dados: " . $e->getMessage());
}
?>