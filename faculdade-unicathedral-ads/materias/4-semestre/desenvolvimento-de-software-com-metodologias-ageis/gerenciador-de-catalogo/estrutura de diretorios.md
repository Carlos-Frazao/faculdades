GERENCIADOR-DECATALOGO/
├── .gitignore              # Arquivos que o Git não deve rastrear
├── docker-compose.yml      # Configuração para subir tudo em containers (banco, api, web)
├── README.md               # Documentação inicial do projeto
│
├── frontend/               # O cliente (Interface)
│   ├── src/
│   │   ├── assets/         # Imagens, fontes, CSS global
│   │   ├── components/     # Botões, cabeçalhos, formulários reutilizáveis
│   │   ├── pages/          # As telas completas da aplicação
│   │   └── services/       # Funções que fazem as chamadas HTTP para a API
│   └── package.json        # Dependências do frontend (React, Vue, etc.)
│
├── backend/                # O servidor (A sua API)
│   ├── src/
│   │   ├── routes/         # Define as URLs da API (ex: GET /api/usuarios)
│   │   ├── controllers/    # O que acontece quando uma rota é chamada
│   │   ├── models/         # A estrutura dos dados e comunicação com o banco
│   │   └── config/         # Arquivos de conexão (banco de dados, chaves secretas)
│   └── requirements.txt    # Dependências do backend (ex: Python, PHP, Node)
│
└── database/               # Estrutura de Dados
    ├── migrations/         # Scripts SQL (ou código) que criam as tabelas no banco
    └── seeds/              # Dados iniciais "falsos" para popular o banco durante testes