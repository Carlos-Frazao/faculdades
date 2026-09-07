# Guia de Resolução: Senha Exposta no GitHub

Como o arquivo `conexao.php` original foi enviado (commitado) para o GitHub contendo a senha real do seu banco de dados Supabase, essa senha ficou registrada no histórico público (ou privado) da sua branch `main`.

Mesmo que a gente tenha removido a senha do código e colocado no `.env` agora, as pessoas ainda conseguem ler as versões antigas do código lá no GitHub. 

Siga os passos abaixo para resolver isso definitivamente quando tiver tempo.

---

## 1º Passo: Mudar a senha no Supabase (O mais importante!)
Esta é a ação principal. Mudando a senha lá no servidor, a senha antiga que está no GitHub passa a ser inútil.

1. Acesse o painel do seu projeto no [Supabase](https://app.supabase.com).
2. No menu lateral esquerdo, vá na engrenagem de configurações (**Settings**).
3. Selecione a aba **Database**.
4. Role a página até encontrar a seção **Database password**.
5. Clique em **Reset password**, crie uma nova senha forte e salve.

## 2º Passo: Atualizar o seu sistema local
Como você mudou a senha lá no Supabase, o seu projeto local (o código na sua máquina) vai parar de conectar no banco. Vamos arrumar isso:

1. Abra o arquivo `.env` que está na raiz do seu projeto.
2. Troque o valor da variável `DB_PASSWORD` pela **nova senha** que você acabou de criar.
   ```env
   DB_PASSWORD=sua_nova_senha_aqui
   ```
3. Pronto! O seu sistema local voltou a funcionar. E como o `.env` está no `.gitignore`, ele nunca vai pro GitHub.

---

## 3º Passo: (Opcional, porém recomendado) Limpar o histórico do Git
Se você quiser apagar literalmente o "rastro" da senha velha do seu GitHub, você precisará reescrever o histórico. 

Existem duas ferramentas famosas para isso. A mais avançada e moderna é o `git filter-repo`, mas a mais fácil de usar é o **BFG Repo-Cleaner**.

Se quiser usar o BFG, os passos resumidos são:

1. Baixe o **BFG** (requer ter o Java instalado na máquina).
2. Crie um arquivo de texto simples na sua máquina (ex: `senhas-para-limpar.txt`) e cole a senha antiga dentro dele.
3. Rode o comando do BFG no seu repositório apontando para esse arquivo de senhas. O BFG vai varrer o histórico inteiro e trocar a sua senha real pela palavra `***REMOVED***`.
4. Dê um push forçado (`git push --force`) na sua branch `main`.

Se preferir não fazer o passo 3 (Limpar o histórico), **garanta obrigatoriamente que fez o Passo 1 (trocar a senha no Supabase)**. Se a senha velha for desativada, não tem problema grave ela ficar morta no histórico de um projeto de faculdade.

---

## Lição aprendida valiosa!
Como você mesmo disse: melhor errar e aprender no campo de treinamento (faculdade) do que no campo de batalha (no trabalho com banco de dados de clientes reais)!

Sempre que iniciar um projeto real, a **primeira coisa que você faz** no primeiro dia de código é criar o `.gitignore` e colocar o `.env` lá dentro. 😉