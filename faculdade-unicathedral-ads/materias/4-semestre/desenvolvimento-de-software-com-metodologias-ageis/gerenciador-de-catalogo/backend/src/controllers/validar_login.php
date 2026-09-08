<?php
// Inicia a sessão para o navegador "lembrar" que o admin está logado
session_start();

// Puxa o arquivo de conexão com o banco
require_once '../config/conexao.php';

// Verifica se os dados realmente vieram do formulário
if ($_SERVER["REQUEST_METHOD"] == "POST") {
    
    // Captura o que o usuário digitou
    $login_digitado = $_POST['login'];
    $senha_digitada = $_POST['senha'];

    try {
        // Prepara a consulta (isso evita ataques de SQL Injection!)
        $sql = "SELECT idusuarios, login, senha
                FROM usuarios
                WHERE login = :login AND tipo = 'admin'
                LIMIT 1";
        $stmt = $pdo->prepare($sql);
        $stmt->bindParam(':login', $login_digitado);
        $stmt->execute();

        $usuario = $stmt->fetch(PDO::FETCH_ASSOC);

        // Verifica se achou o usuário E se a senha bate com a criptografia do banco
        if ($usuario && password_verify($senha_digitada, $usuario['senha'])) {
            
            // Sucesso! Cria a sessão administrativa e manda pro painel
            session_regenerate_id(true);
            $_SESSION['admin_logado'] = true;
            $_SESSION['id_admin'] = $usuario['idusuarios'];
            
            header("Location: ../admin/index.php");
            exit;

        } else {
            // Falhou! Manda de volta pro login com erro
            echo "<script>alert('Login ou senha incorretos!'); window.location.href='../admin/login.php';</script>";
        }

    } catch (PDOException $e) {
        echo "Erro no banco de dados: " . $e->getMessage();
    }
} else {
    // Se tentarem acessar o arquivo direto pela URL, manda pro login
    header("Location: ../admin/login.php");
    exit;
}
?>