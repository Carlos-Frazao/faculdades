# 🚀 Guia Definitivo: Como Hospedar o Gerenciador de Catálogo

Este guia foi criado para te ajudar a colocar o seu projeto (Frontend + Backend PHP + PostgreSQL) no ar, 100% de graça!

O seu projeto já possui o arquivo `Dockerfile` na raiz, o que significa que ele já está **pronto** para ser hospedado. Basta seguir os 3 passos abaixo.

---

## Passo 1: O Banco de Dados na Nuvem (Supabase)

O **Supabase** vai guardar todas as informações das suas séries e personagens de graça.

1. Acesse [supabase.com](https://supabase.com) e conecte com o seu GitHub.
2. Clique em **"New Project"**, dê um nome, coloque uma senha forte e escolha a região (pode ser "South America - São Paulo").
3. Espere o banco ser preparado (pode levar uns minutinhos).
4. No menu esquerdo, vá em **"SQL Editor"** e clique em **"New Query"**.
5. Abra o seu arquivo `database/database.sql` aqui no seu computador, copie TODO o código dele e cole lá no Supabase.
6. Clique no botão **"Run"** (no canto inferior direito) para que ele crie as tabelas na nuvem.
7. Agora, vá no menu **"Project Settings"** (ícone de engrenagem) > **"Database"**.
8. Desça um pouquinho até achar **"Connection string"** (aba URI). Ela será algo parecido com: `postgresql://postgres:SuaSenha@db.XXXXXX.supabase.co:5432/postgres`
9. Copie essa URL!

---

## Passo 2: Conectar o Código e Subir pro GitHub

Agora precisamos avisar o seu código PHP onde o banco de dados está morando.

1. Abra o arquivo `backend/src/config/conexao.php`.
2. Troque as informações de `$host`, `$dbname`, `$usuario` e `$senha` pelos dados que estavam naquela **Connection string** que você pegou no Supabase e salve o arquivo.
3. Abra o terminal aqui na página inicial do projeto e envie as novidades para o GitHub rodando:

```bash
git add .
git commit -m "Preparando arquivos para hospedagem com Docker e Postgres"
git push origin main
```

---

## Passo 3: Colocar o Site no Ar (Render)

O **Render** vai ser o computador na nuvem que vai ler o seu PHP e mostrar o site pro mundo.

1. Acesse [render.com](https://render.com) e crie uma conta usando o seu GitHub.
2. Na sua tela inicial, clique em **"New"** e escolha **"Web Service"**.
3. Selecione a opção **"Build and deploy from a Git repository"** e conecte o seu repositório do "gerenciador-de-catalogo".
4. Dê um nome para a aplicação (ex: `meu-catalogo-de-series`).
5. Onde diz **Runtime**, verifique se está selecionado **Docker** (ele costuma detectar sozinho por causa do arquivo `Dockerfile` que criamos).
6. Na parte de planos, escolha a opção **"Free"** (Grátis).
7. Clique no botão azul **"Create Web Service"** lá embaixo.

☕ **E agora é só aguardar!**
O Render vai demorar uns 3 a 5 minutos montando o servidor. Quando acabar, vai aparecer uma mensagem de "Live" e do lado superior esquerdo você verá o link oficial do seu site (ex: `https://meu-catalogo-de-series.onrender.com`). 

Basta entrar nesse link e o seu sistema estará no ar, rodando com o PostgreSQL bonitão! 

---
*Dúvidas quando voltar? É só me chamar na thread que a gente resolve qualquer erro juntos!*
