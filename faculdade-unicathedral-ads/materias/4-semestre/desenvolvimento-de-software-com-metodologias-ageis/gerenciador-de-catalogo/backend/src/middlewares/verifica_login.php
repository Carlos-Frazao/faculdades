<?php
// Inicia a sessão para conseguir ler a "credencial"
session_start();

// Verifica se a variável de sessão NÃO existe ou se ela é diferente de true
if (!isset($_SESSION['admin_logado']) || $_SESSION['admin_logado'] !== true) {
    // Se o cara não tiver o "crachá", chuta ele de volta pro login
    header("Location: ../admin/login.php");
    exit;
}
?>