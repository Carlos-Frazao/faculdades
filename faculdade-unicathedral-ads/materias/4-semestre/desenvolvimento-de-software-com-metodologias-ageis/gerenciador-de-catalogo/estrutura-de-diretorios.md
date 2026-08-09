GERENCIADOR-DE-CATALOGO/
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