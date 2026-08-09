### Documentacao do Projeto Web
### Ligar o servidor: [php -S localhost:8000]

Diretório Raiz

index.php: A vitrine principal do projeto, listando o catálogo público e aplicando os filtros.

detalhes.php: A página pública que exibe a ficha técnica completa de uma obra e os perfis dos personagens vinculados.

.gitignore: Arquivo essencial para não subir credenciais do banco local ou arquivos de sistema para o repositório.

README.md: O documento de apresentação do projeto com as instruções de execução e os diagramas que você elaborou.

Diretório /assets (Recursos Estáticos)

css/style.css: A folha de estilos contendo toda a parte visual e regras de responsividade.

js/main.js: Arquivo para manipulação de interações de front-end (se necessário).

img/: Pasta destinada a receber os uploads de pôsteres e fotos de perfil dos personagens.

Diretório /config (Configurações e Lógica Global)

conexao.php: O script central que estabelece e retorna a conexão com o MySQL.

sessao.php: Funções utilitárias para verificar se a sessão do administrador está ativa e proteger as rotas.

Diretório /admin (Painel Restrito)

login.php: O formulário inicial que recebe o usuário e a senha para validação.

index.php: O dashboard do administrador após o login bem-sucedido.

series.php: O módulo responsável pelas operações de CRUD (criar, ler, atualizar e deletar) referentes às séries.

personagens.php: O módulo de CRUD exclusivo dos personagens, incluindo a lógica que obriga a seleção prévia de uma série (chave estrangeira).

logout.php: Script focado apenas em destruir os dados da sessão e redirecionar de volta ao login.

Diretório /database (Persistência e Estrutura)

schema.sql: O arquivo que guarda as queries de CREATE TABLE e os comandos iniciais de INSERT (perfeito para já deixar o banco populado com os dados da Elliot, do Mr. Robot e da fsociety para os testes de interface).

---

### GERENCIADOR-DE-CATALOGO/
│
├── backend/                  # Motor da aplicação (Regras de negócio e Banco)
│   └── src/
│       ├── config/           # Configurações globais e infraestrutura
│       │   └── conexao.php           # Ponte segura com o MySQL (PDO)
│       │
│       ├── controllers/      # Os "maestros" (Recebem dados, validam e mandam pro banco)
│       │   ├── validar_login.php     # Processa os dados do POST do login
│       │   ├── logout.php            # Regra para destruir a sessão
│       │   └── processa_cadastro.php # Lógica de INSERT no banco de dados
│       │
│       ├── admin/            # A interface (Views) restrita do Administrador
│       │   ├── assets/               # CSS e JS exclusivos do painel
│       │   ├── index.php             # Tela do formulário do painel
│       │   ├── login.php             # Tela visual do login
│       │   └── personagens.php       # Tela de listagem de personagens
│       │
│       └── middlewares/      # Interceptadores (Segurança)
│           └── verifica_login.php    # O "cão de guarda" das rotas restritas
│
├── frontend/                 # A Interface visual pública do cliente
│   ├── src/
│   │   ├── assets/           # CSS, fontes e imagens globais
│   │   ├── components/       # Pedaços reutilizáveis de UI (Ex: card de filme)
│   │   └── index.php         # A página inicial pública onde o catálogo aparece
│   │
│   └── slaa 
│
├── database/                 # Modelagem de dados
│   └── database.sql          # Script de criação das tabelas, mysql workbensh
│
├── estrutura-de-diretorios.md # Mapa atualizado do projeto
└── README.md                 # Documentação de como rodar o projeto

---