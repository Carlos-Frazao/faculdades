<?php
// Bloqueia invasores
require_once '../middlewares/verifica_login.php';

// Puxa o banco de dados
require_once '../config/conexao.php';

// Verifica se os dados vieram realmente do formulário
if ($_SERVER["REQUEST_METHOD"] == "POST") {
    
    // Pegando as informações que o usuário digitou
    $tipo_cadastro  = $_POST['tipo_cadastro'];
    // Veja se os 'names' dos seus inputs HTML batem com esses aqui:
    $titulo         = $_POST['titulo'];
    $descricao      = $_POST['descricao'];
    $ano_lancamento = $_POST['ano_lancamento'] ?? null; 
    $url_capa       = $_POST['url_capa'];

    try { // <-- OLHA O TRY AQUI! Ele inicia a tentativa de conexão

        if ($tipo_cadastro === 'serie') {
            
            $sql = "INSERT INTO series (titulo, descricao, ano_lancamento, url_capa) 
                    VALUES (:titulo, :descricao, :ano_lancamento, :url_capa)";
            
            $stmt = $pdo->prepare($sql);
            $stmt->bindValue(':ano_lancamento', $ano_lancamento);
            
        } elseif ($tipo_cadastro === 'personagem') {
            
            $sql = "INSERT INTO personagens (nome, descricao, url_imagem) 
                    VALUES (:titulo, :descricao, :url_capa)";
            
            $stmt = $pdo->prepare($sql);
            
        } else {
            // Se não for nem série nem personagem, interrompe tudo e gera um erro!
            throw new Exception("Tipo de cadastro inválido!");
        }

        // Trocando as chaves de segurança (:) pelos dados reais digitados
        $stmt->bindValue(':titulo', $titulo);
        $stmt->bindValue(':descricao', $descricao);
        $stmt->bindValue(':url_capa', $url_capa);

        // Executa o disparo no banco de dados!
        $stmt->execute();

        // Se deu tudo certo, joga o admin de volta pro painel
        header("Location: ../admin/index.php");
        exit;

    } catch (Exception $e) { 
        // Se der pau no SQL ou no tipo de cadastro, ele te avisa qual foi o erro
        echo "Deu erro ao inserir no banco: " . $e->getMessage();
    }

} else {
    // Expulsa quem tentar acessar pela URL direto sem preencher o formulário
    header("Location: ../admin/index.php");
    exit;
}
?>