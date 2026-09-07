# Documentação Técnica: Sistema de Gerenciamento de Catálogo (CRUD)

## Funcionalidades

- [ ] Colocar estrelas nas séries e filmes
- [ ] Criar perfil de utilizador

## O que falta ainda

- [x] Inserir séries e filmes
- [x] Inserir personagens
- [x] Editar personagens
- [x] Excluir personagens

    RF:
        Interface Pública:
            RF01✅ – Consultar Catálogo de Séries: O sistema deve permitir que qualquer visitante visualize a listagem de todas as séries televisivas registadas na base de dados.
            RF02✅ – Visualizar Perfis de Personagens: O sistema deve permitir que o visitante aceda à página detalhada de uma série, visualize o elenco associado e clique em um personagem para consultar sua página pública com foto, série vinculada e descrição/história.
            RF03❌ – Filtrar Série/Filme: O sistema deve disponibilizar filtros na interface para que o visitante possa selecionar o estilo. É fácil colocar um filtro
            RF04❌  –  Adicionar  Comentário:  O  sistema  deve  permitir  que  o  visitante  publique comentários  em  texto  nas  páginas  detalhadas  das  séries  ou  filmes,  promovendo  a interação e a troca de opiniões sobre as obras registradas.
            RF05❌ – Adicionar Curtidas na Série/Filme: O sistema deve disponibilizar um recurso visual  interativo  (como  um  botão  de  "curtir")  para  que  o  visitante  possa  registrar  sua avaliação positiva, ajudando a quantificar a popularidade das obras no catálogo.

        Painel Restrito:
            RF06✅ – Autenticação de Utilizador: O  sistema  deve  exigir  um  nome  de  utilizador  e uma palavra-passe válidos para conceder acesso ao painel administrativo.
            RF07✅ – Gerir Séries (CRUD): O sistema deve permitir que o administrador insira novas séries, edite as informações de séries existentes e remova registros da base de dados.
            RF08✅  –  Gerir  Personagens  (CRUD):  O  sistema  deve  permitir  que  o  administrador registre  novos  personagens  (vinculando-os  obrigatoriamente  a  uma  série  existente), atualize os seus dados (nome, descrição, afiliação, imagem) e os elimine do sistema.
            RF09✅  –  Encerramento  de  Sessão  (Logout):  O  sistema  deve  permitir  que  o administrador  termine  a  sua  sessão  em  segurança,  invalidando  o  acesso  ao  painel  sem uma nova autenticação.
    RNF:
        RNF01✅ – Ambiente de Execução (Tecnologia): O sistema deve ser desenvolvido para ambiente Web, utilizando as tecnologias HTML5, CSS3 e JavaScript para o front-end e a linguagem PHP para o processamento no back-end.
        RNF02✅ – Persistência de Dados: O sistema deve utilizar um sistema de gestão de bases de  dados  relacional  (SGBD  MySQL)  para  armazenar  de  forma  segura  todas  as informações do catálogo e dos utilizadores.
        RNF03✅  –  Usabilidade  e  Responsividade:  A  interface  pública  do  visitante  deve  ser totalmente responsiva, adaptando-se corretamente a diferentes tamanhos de ecrã, como computadores de secretária, tablets e dispositivos móveis.
        RNF04✅ – Segurança da Informação: O sistema não deve armazenar palavras-passe em texto limpo na base de dados. Todas as credenciais de acesso do administrador devem ser cifradas  utilizando  algoritmos  de  hashing  seguros  (como  o  password_hash  nativo  do PHP).
        RNF05✅ – Compatibilidade: A aplicação deve ser compatível e renderizar corretamente nos  principais  navegadores  do  mercado  (Google  Chrome,  Mozilla  Firefox,  Microsoft Edge e Safari).

## 1. Visão Geral do Sistema

O presente documento detalha a arquitetura, o fluxo de dados e a implementação técnica de um sistema de gerenciamento de catálogo de séries e filmes. A aplicação foi desenvolvida utilizando o paradigma estrutural focado na modularização de responsabilidades (uma abordagem inspirada no padrão MVC - *Model-View-Controller*), utilizando **PHP** no lado do servidor, **MariaDB/MySQL** como sistema de gerenciamento de banco de dados relacional, e **HTML5/CSS3** para a renderização da interface de usuário.

O sistema divide-se claramente em duas áreas de escopo:

1. **Frontend (Área Pública/Visitante):** Focada exclusivamente na exibição (Read) dos dados processados, implementando uma vitrine digital em formato de grid responsivo.
2. **Backend/Admin (Área Restrita):** Um painel de controle protegido por autenticação (middlewares) onde o administrador exerce controle total sobre os dados, podendo Inserir, Ler, Atualizar e Deletar registros.

---

## 2. Estrutura de Diretórios e Modularização

A regra de ouro da aplicação foi manter a separação estrita de escopos ("cada macaco no seu galho"). Arquivos de interface (Views) não processam lógica pesada de banco de dados, e arquivos de controle (Controllers) não renderizam HTML.

A árvore de diretórios consolidada é estruturada da seguinte forma:

    ```text
    gerenciador-de-catalogo/
    ├── frontend/
    │   └── src/
    │       ├── assets/
    │       │   └── css/
    │       │       └── style.css          # Estilos globais e lógica de Grid dinâmico (auto-fill)
    │       ├── components/
    │       │   └── card_serie.php         # Componente modular (molde) para renderização unitária de um card
    │       └── index.php                  # Ponto de entrada público, realiza o 'Read' e injeta os cards
    └── backend/
        └── src/
            ├── config/
            │   └── conexao.php            # Objeto de conexão PDO com o MariaDB
            ├── controllers/
            │   ├── processa_cadastro.php  # Controlador do Create (recebe POST e insere)
            │   ├── processa_edicao.php    # Controlador do Update (recebe POST e atualiza via idseries)
            │   └── deletar_serie.php      # Controlador do Delete (recebe GET e remove via idseries)
            ├── middlewares/
            │   └── verifica_login.php     # Sistema de segurança (Cão de guarda de rotas)
            └── admin/
                ├── index.php              # Dashboard do admin (Formulário de Inserção + Tabela de Gerenciamento)
                └── editar_serie.php       # Interface de edição que carrega os dados preenchidos de uma série
    ```

---

## 3. Implementação do Fluxo CRUD

Abaixo, detalhamos o ciclo de vida da informação passando pelas quatro operações fundamentais do banco de dados relacional.

### 3.1. CREATE (Inserção de Dados)

**Objetivo:** Capturar as informações de uma nova série via formulário e persistir de forma segura no MariaDB.

- **A Interface (`admin/index.php`):** O usuário preenche o formulário contendo `titulo`, `descricao`, `ano_lancamento` e `url_capa`. O campo de ano utiliza uma função nativa do PHP (`date("Y")`) em um laço `for` para gerar dinamicamente as opções (descendo até 1950), garantindo escalabilidade temporal sem necessidade de manutenção de código.
- **O Processamento (`controllers/processa_cadastro.php`):** Os dados são enviados via método `POST`. O controlador utiliza *Prepared Statements* (PDO) para inserir os dados na tabela `series`. Esta abordagem impede ataques de *SQL Injection*, pois separa a estrutura da query dos dados recebidos do usuário.

### 3.2. READ (Leitura e Apresentação)

O sistema realiza duas operações distintas de leitura (buscas na base de dados), servindo a propósitos diferentes.

#### A. Read do Frontend (Vitrine Pública)

- **Local:** `frontend/src/index.php`
- **Mecânica:** O sistema requisita o arquivo `conexao.php`, executa a instrução `SELECT * FROM series ORDER BY idseries DESC` (garantindo que os últimos cadastros apareçam primeiro) e armazena o resultado em um array associativo.
- **Renderização:** Utilizando um laço `foreach`, o sistema varre o array de resultados e, para cada iteração, aciona um `include` do componente `card_serie.php`.
- **Estilização:** O design da vitrine é controlado por CSS Grid no arquivo `style.css`. A propriedade `grid-template-columns: repeat(5, 1fr)` foi fundamental para definir um limite estrito de 5 cards por linha. Para o redimensionamento sem distorção das capas, aplicou-se a propriedade `object-fit: cover` nas tags `<img>`.

#### B. Read do Backend (Dashboard Administrativo)

- **Local:** `backend/src/admin/index.php`
- **Mecânica:** Similar ao frontend, mas a renderização ocorre em formato tabular (`<table>`). Cada iteração do laço constrói uma linha da tabela exibindo ID, Título, Ano e as Ações Administrativas. Os botões de ação ("Editar" e "Excluir") transportam em suas URLs o identificador único da tupla (`idseries`).

### 3.3. UPDATE (Atualização de Dados)

A etapa mais complexa do ciclo, dividida em captura de estado e submissão de estado.

- **Captura e Hidratação de Dados (`admin/editar_serie.php`):**
    Quando o administrador clica em "Editar", a URL passa o parâmetro `id` via método `GET` (ex: `editar_serie.php?id=4`). O arquivo imediatamente executa um `SELECT` específico para aquele `idseries`.
    O formulário HTML é gerado dinamicamente já "hidratado" com as informações:
    Atributos `value` preenchem os `<input>`.
    O texto é injetado entre as tags `<textarea>`.
    Lógica condicional (operador ternário) injeta o atributo `selected` no ano correspondente dentro do laço `<select>`.
- **Crucial:** Um `<input type="hidden">` armazena o `idseries` para manter o rastreamento invisível da tupla.
- **O Processamento (`controllers/processa_edicao.php`):**
    Após submetido, o controlador capta as novas strings via `POST`, acopla os valores às marcações seguras (`:titulo`, `:descricao`, etc.) e executa a query `UPDATE series SET... WHERE idseries = :idseries`. Em seguida, utiliza `header("Location: ...")` para redirecionar o fluxo de volta ao painel.

### 3.4. DELETE (Exclusão de Dados)

- **Objetivo:** Remover permanentemente um registro do catálogo de forma rápida e segura.
- **O Gatilho:** Na tabela administrativa, o link de exclusão aciona um evento JavaScript `onclick="return confirm(...)"`, criando uma camada de proteção primária contra cliques acidentais.
- **O Processamento (`controllers/deletar_serie.php`):**
    O script recebe o parâmetro `id` via `GET`. Após validação básica, ele executa a query `DELETE FROM series WHERE idseries = :id`. Sendo uma operação leve e de responsabilidade única, o retorno à página principal ocorre em milissegundos após a deleção.

---

## 4. Considerações de Segurança e Engenharia de Software

- **Proteção de XSS (Cross-Site Scripting):** Toda variável originada do banco de dados e impressa nas Views (tanto front quanto admin) é envolvida na função `htmlspecialchars()`. Isso converte caracteres especiais em entidades HTML, impedindo a execução arbitrária de código JavaScript malicioso nas páginas.
- **Autenticação Obrigatória:** Todos os arquivos da camada administrativa e da camada de controle exigem o arquivo `verifica_login.php`, garantindo que acessos diretos via barra de endereço sejam interceptados e recusados caso a sessão administrativa não seja válida.
- **Separação de Preocupações (SoC):** A alocação de rotinas de processamento de banco de dados (`processa_*.php`) dentro do diretório `/controllers`, isoladas das interfaces HTML no diretório `/admin`, garante a manutenibilidade do código. Este paradigma permite que o layout seja completamente reformulado no futuro sem que a lógica de manipulação de dados precise ser alterada.
