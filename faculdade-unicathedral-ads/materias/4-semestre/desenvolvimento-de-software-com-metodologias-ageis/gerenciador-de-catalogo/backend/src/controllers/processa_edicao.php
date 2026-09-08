<?php
// 1. O Cão de Guarda: Bloqueia invasores
require_once '../middlewares/verifica_login.php';

// 2. A Conexão: Puxa o banco de dados
require_once '../config/conexao.php';

// 3. Verifica se os dados vieram realmente do formulário (botão Salvar)
if ($_SERVER["REQUEST_METHOD"] == "POST") {
    
    // Pegando as informações atualizadas e o ID escondido
    $idseries       = $_POST['idseries'];
    $titulo         = $_POST['titulo'];
    $descricao      = $_POST['descricao'];
    $ano_lancamento = $_POST['ano_lancamento'];
    $genero         = $_POST['genero'];
    $url_capa       = $_POST['url_capa'];

    try {
        // Comando SQL para ATUALIZAR (Update) a série específica usando a chave primária
        $sql = "UPDATE series
                SET titulo = :titulo,
                    descricao = :descricao,
                    ano_lancamento = :ano_lancamento,
                    genero = :genero,
                    url_capa = :url_capa
                WHERE idseries = :idseries";

        $stmt = $pdo->prepare($sql);

        // Trocando as chaves de segurança (:) pelos novos dados
        $stmt->bindValue(':titulo', $titulo);
        $stmt->bindValue(':descricao', $descricao);
        $stmt->bindValue(':ano_lancamento', $ano_lancamento);
        $stmt->bindValue(':genero', $genero);
        $stmt->bindValue(':url_capa', $url_capa);
        $stmt->bindValue(':idseries', $idseries);

        // Executa o disparo de atualização no banco de dados!
        $stmt->execute();

        // Se deu tudo certo, joga o admin de volta pro painel principal
        header("Location: ../admin/index.php");
        exit;

    } catch (Exception $e) {
        // Se der pau no SQL, ele te avisa
        echo "Deu erro ao atualizar no banco: " . $e->getMessage();
    }

} else {
    // Expulsa quem tentar acessar pela URL direto sem preencher o formulário
    header("Location: ../admin/index.php");
    exit;
}
?>