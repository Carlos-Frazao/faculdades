<?php
// Inicia a sessão para acharmos o "crachá" do usuário
session_start();

// Destrói todas as informações da sessão (rasga o crachá)
session_destroy();

// Manda o usuário de volta para a tela de login
header("Location: ../admin/login.php");
exit;
?>