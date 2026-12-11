DROP DATABASE IF EXISTS CLINICA;
CREATE DATABASE CLINICA;
USE CLINICA;


DROP TABLE IF EXISTS EXAME;
DROP TABLE IF EXISTS ANAMNESE;
DROP TABLE IF EXISTS PAGAMENTO;
DROP TABLE IF EXISTS ITEM_ATENDIMENTO;
DROP TABLE IF EXISTS PROCEDIMENTO;
DROP TABLE IF EXISTS ATENDIMENTO;
DROP TABLE IF EXISTS AGENDAMENTO;
DROP TABLE IF EXISTS DENTISTA_UNIDADE;
DROP TABLE IF EXISTS UNIDADE_CADEIRA;
DROP TABLE IF EXISTS UNIDADE;
DROP TABLE IF EXISTS DENTISTA_ESPECIALIDADE;
DROP TABLE IF EXISTS DENTISTA;
DROP TABLE IF EXISTS USUARIO;
DROP TABLE IF EXISTS PACIENTE;
DROP TABLE IF EXISTS PESSOA;

CREATE TABLE PESSOA(
    id_pessoa   int AUTO_INCREMENT,
    nome        varchar(100) not null,
    cpf         char(11) unique not null,
    telefone    varchar(11),
    email       varchar(100),

    PRIMARY KEY (id_pessoa)
);

-- saber quais nomes dos procedimentos o diego ja fez e em qual unidade

INSERT INTO PESSOA (nome, cpf, telefone, email) VALUES
('Ana Clara Souza', '11122233344', '66999112233', 'ana.souza@email.com'),
('Bruno Henrique Lima', '22233344455', '66999223344', 'bruno.lima@email.com'),
('Carla Mendes Rocha', '33344455566', '66999334455', 'carla.rocha@email.com'),
('Dr. Diego Alves', '44455566677', '66999445566', 'diego.dentista@clinica.com'),
('Dra. Elena Costa', '55566677788', '66999556677', 'elena.dentista@clinica.com'),
('Dr. Fábio Martins', '66677788899', '66999667788', 'fabio.dentista@clinica.com'),
('Gabriela Nunes (Recepção)', '77788899900', '66999778899', 'gabi.recepcao@clinica.com');

SELECT DISTINCT pe.nome as nome, pr.nome as procedimento, uni.nome as unidade
FROM PESSOA pe 
JOIN PACIENTE pa  ON pa.id_pessoa = pe.id_pessoa
JOIN AGENDAMENTO age ON age.id_paciente = pa.id_pessoa
JOIN UNIDADE uni ON uni.id_unidade = age.id_unidade
JOIN ATENDIMENTO ate ON ate.id_agendamento = age.id_agendamento
JOIN ITEM_ATENDIMENTO ite ON ite.id_atendimento = ate.id_atendimento
JOIN PROCEDIMENTO pr ON pr.id_procedimento = ite.id_procedimento;

select * from AGENDAMENTO;
select * from PROCEDIMENTO;
select * from ATENDIMENTO;

CREATE TABLE PACIENTE( -- ESPECIALIZACAO
    id_pessoa       int,
    data_nascimento date not null,
    endereco        varchar(150),

    PRIMARY KEY (id_pessoa),
    CONSTRAINT fk_paciente FOREIGN KEY (id_pessoa) REFERENCES PESSOA (id_pessoa) -- CHAVES ESTRANGEIRA PARA PESSOA
    ON DELETE CASCADE
    ON UPDATE CASCADE
);

INSERT INTO PACIENTE (id_pessoa, data_nascimento, endereco) VALUES

(4, '2001-11-03', 'Rua Goiás, 89, Setor Sul');

INSERT INTO PACIENTE (id_pessoa, data_nascimento, endereco) VALUES
(1, '1995-04-12', 'Rua das Flores, 120, Centro'),
(2, '1988-09-25', 'Av. Mato Grosso, 450, Jardim das Oliveiras'),
(3, '2001-11-03', 'Rua Goiás, 89, Setor Sul');

CREATE TABLE USUARIO( -- ESPECIALIZACAO
    id_pessoa   int,
    login       varchar(30) unique not null,
    senha_hash  varchar(255) not null,
    perfil varchar(20) not null,
    CHECK (perfil IN ('ADMIN', 'RECEPCAO', 'DENTISTA')),

    PRIMARY KEY (id_pessoa),
    CONSTRAINT fk_usuario FOREIGN KEY (id_pessoa) REFERENCES PESSOA (id_pessoa)
    ON DELETE CASCADE
    ON UPDATE CASCADE
);

INSERT INTO USUARIO (id_pessoa, login, senha_hash, perfil) VALUES
(4, 'diego.admin', 'Admin123456789', 'ADMIN'),
(5, 'elena.dent', 'Dentista123456', 'DENTISTA'),
(7, 'gabi.recep', 'Recepcao123456', 'RECEPCAO');

CREATE TABLE DENTISTA( -- ESPECIALIZACAO
    id_pessoa int,
    cro       varchar(8) not null,
    uf_cro    char(2) not null,

    UNIQUE(cro, uf_cro),
    PRIMARY KEY (id_pessoa),
    CONSTRAINT fk_dentista FOREIGN KEY (id_pessoa) REFERENCES PESSOA (id_pessoa)
    ON DELETE CASCADE
    ON UPDATE CASCADE
);

INSERT INTO DENTISTA (id_pessoa, cro, uf_cro) VALUES
(4, '12345', 'MT'),
(5, '67890', 'GO'),
(6, '54321', 'MT');

CREATE TABLE DENTISTA_ESPECIALIDADE(
    id_dentista int not null,
    especialidade varchar(40),

    PRIMARY KEY (id_dentista, especialidade),
    CONSTRAINT DENT_ESPECI FOREIGN KEY (id_dentista) REFERENCES DENTISTA (id_pessoa)
    ON DELETE CASCADE
    ON UPDATE CASCADE
);

INSERT INTO DENTISTA_ESPECIALIDADE (id_dentista, especialidade) VALUES
(4, 'Ortodontia'),
(5, 'Endodontia'),
(6, 'Implantodontia'),
(4, 'Clínica Geral');

CREATE TABLE UNIDADE(
    id_unidade int AUTO_INCREMENT,
    nome        varchar(25) not null,
    endereco    varchar(100) not null,
    telefone    varchar(11),

    PRIMARY KEY (id_unidade)
);

INSERT INTO UNIDADE (nome, endereco, telefone) VALUES
('Unidade Centro', 'Av. Ministro João Alberto, 100', '6634011111'),
('Unidade Jardim', 'Rua Presidente Vargas, 250', '6634012222'),
('Unidade Araguaia', 'Av. Beira Rio, 500', '6634013333');

CREATE TABLE UNIDADE_CADEIRA(
    id_unidade int,
    numero_cadeira int not null,
    
    PRIMARY KEY (id_unidade, numero_cadeira),
    CONSTRAINT fk_unidade_cadeira FOREIGN KEY (id_unidade) REFERENCES UNIDADE (id_unidade)
    ON DELETE CASCADE
    ON UPDATE CASCADE
);

INSERT INTO UNIDADE_CADEIRA (id_unidade, numero_cadeira) VALUES
(1, 1),
(1, 2),
(2, 1),
(3, 1);

CREATE TABLE DENTISTA_UNIDADE(
    id_dentista int,
    id_unidade  int,

    PRIMARY KEY(id_dentista, id_unidade),
    CONSTRAINT fk_dent_uni_dentista FOREIGN KEY (id_dentista) REFERENCES DENTISTA (id_pessoa)
    ON DELETE CASCADE
    ON UPDATE CASCADE,
    CONSTRAINT fK_dent_uni_uni FOREIGN KEY(id_unidade) REFERENCES UNIDADE (id_unidade)
    ON DELETE CASCADE
    ON UPDATE CASCADE
);

INSERT INTO DENTISTA_UNIDADE (id_dentista, id_unidade) VALUES
(4, 1),
(5, 2),
(6, 3),
(4, 2);

CREATE TABLE AGENDAMENTO(
    id_agendamento      int AUTO_INCREMENT,
    data_hora           datetime not null,
    duracao_min         int not null,
    situacao            varchar(20) not null default 'AGENDADO',
    numero_cadeira      int not null,
    data_cancelamento   date,
    motivo_cancelamento varchar(30),
    id_paciente         int not null,
    id_dentista         int not null,
    id_unidade          int not null,
    id_usuario_cancelou int,

    PRIMARY KEY (id_agendamento),
    CONSTRAINT fk_agendamento_paci FOREIGN KEY (id_paciente) REFERENCES PACIENTE (id_pessoa) ON DELETE RESTRICT  ON UPDATE CASCADE,
    CONSTRAINT fk_agendamento_dent FOREIGN KEY (id_dentista) REFERENCES DENTISTA (id_pessoa) ON DELETE RESTRICT  ON UPDATE CASCADE,
    CONSTRAINT fk_agendamento_unid FOREIGN KEY (id_unidade) REFERENCES UNIDADE (id_unidade) ON DELETE RESTRICT  ON UPDATE CASCADE,
    CONSTRAINT fk_agendamento_cancel FOREIGN KEY (id_usuario_cancelou) REFERENCES USUARIO (id_pessoa) ON DELETE SET NULL ON UPDATE CASCADE,
    CONSTRAINT fk_agendamento_cadeira FOREIGN KEY (id_unidade, numero_cadeira) REFERENCES UNIDADE_CADEIRA (id_unidade, numero_cadeira) ON DELETE RESTRICT ON UPDATE CASCADE,

    CHECK (situacao IN ('AGENDADO', 'CONFIRMADO', 'REALIZADO', 'CANCELADO', 'FALTOU')),
    CHECK (duracao_min > 0)
);

INSERT INTO AGENDAMENTO (data_hora, duracao_min, situacao, numero_cadeira, data_cancelamento, motivo_cancelamento, id_paciente, id_dentista, id_unidade, id_usuario_cancelou) VALUES
('2026-12-01 08:30:00', 45, 'REALIZADO', 1, NULL, NULL, 1, 4, 1, NULL),
('2026-12-02 10:00:00', 60, 'REALIZADO', 1, NULL, NULL, 2, 5, 2, NULL),
('2026-12-03 14:00:00', 30, 'REALIZADO', 1, NULL, NULL, 3, 6, 3, NULL),
('2026-12-05 16:00:00', 30, 'CANCELADO', 2, '2026-12-04', 'Imprevisto pessoal', 1, 4, 1, 7);

CREATE TABLE ATENDIMENTO(
    id_atendimento  int not null AUTO_INCREMENT,
    observacoes     varchar(300),
    ativo           bool not null default true,
    id_agendamento  int not null unique,

    PRIMARY KEY (id_atendimento),
    CONSTRAINT fk_atendimento FOREIGN KEY (id_agendamento) REFERENCES AGENDAMENTO (id_agendamento)
    ON DELETE RESTRICT
    ON UPDATE CASCADE
);

INSERT INTO ATENDIMENTO (observacoes, ativo, id_agendamento) VALUES
('Paciente relata leve sensibilidade ao frio.', true, 1),
('Tratamento de canal iniciado sem intercorrências.', true, 2),
('Avaliação pós-operatória de implante ok.', true, 3);

CREATE TABLE PROCEDIMENTO(
    id_procedimento int AUTO_INCREMENT,
    nome            varchar(100) not null,
    preco           decimal(9,2) not null,
    duracao_padrao_min int not null,
    especialidade   varchar(20),

    PRIMARY KEY (id_procedimento),
    CHECK (preco >= 0),
    CHECK (duracao_padrao_min > 0)
);

INSERT INTO PROCEDIMENTO (nome, preco, duracao_padrao_min, especialidade) VALUES
('Profilaxia (Limpeza)', 180.00, 40, 'Clínica Geral'),
('Restauração em Resina', 250.00, 50, 'Dentística'),
('Tratamento Endodôntico', 850.00, 60, 'Endodontia');

CREATE TABLE ITEM_ATENDIMENTO(
    id_atendimento  int,
    id_item         int,
    id_procedimento int not null,
    dente_fdi       int,
    observacao      varchar(300),
    valor_cobrado   decimal(9,2) not null,
    ativo           bool not null default true,

    PRIMARY KEY (id_atendimento, id_item),
    CONSTRAINT fk_item_aten FOREIGN KEY (id_atendimento) REFERENCES ATENDIMENTO (id_atendimento)
    ON DELETE CASCADE
    ON UPDATE CASCADE,
    CONSTRAINT fk_item_procedimento FOREIGN KEY (id_procedimento) REFERENCES PROCEDIMENTO (id_procedimento)
    ON DELETE RESTRICT 
    ON UPDATE CASCADE,
    CHECK (valor_cobrado >= 0),
    CHECK (dente_fdi BETWEEN 11 AND 85)
);

INSERT INTO ITEM_ATENDIMENTO (id_atendimento, id_item, id_procedimento, dente_fdi, observacao, valor_cobrado, ativo) VALUES
(1, 1, 1, NULL, 'Limpeza completa superior e inferior', 180.00, true),
(1, 2, 2, 16, 'Restauração oclusal dente 16', 250.00, true),
(2, 1, 3, 36, 'Primeira sessão de canal no molar 36', 850.00, true),
(3, 1, 1, 21, 'Manutenção preventiva', 180.00, true);

CREATE TABLE PAGAMENTO(
    id_pagamento    int AUTO_INCREMENT,
    forma           varchar(20) not null,
    valor           decimal(9,2) not null,
    parcelas        int not null default 1,
    data_pag        date not null,
    numero_recibo   int,
    id_atendimento  int not null,

    PRIMARY KEY (id_pagamento),
    CONSTRAINT fk_pagamento FOREIGN KEY (id_atendimento) REFERENCES ATENDIMENTO (id_atendimento)
    ON DELETE RESTRICT
    ON UPDATE CASCADE,
    CHECK (forma IN ('DINHEIRO', 'PIX', 'CARTAO_DEBITO', 'CARTAO_CREDITO', 'BOLETO', 'CONVENIO')),
    CHECK (valor > 0),
    CHECK (parcelas >= 1)
);

INSERT INTO PAGAMENTO (forma, valor, parcelas, data_pag, numero_recibo, id_atendimento) VALUES
('PIX', 430.00, 1, '2026-12-01', 1001, 1),
('CARTAO_CREDITO', 850.00, 3, '2026-12-02', 1002, 2),
('CARTAO_DEBITO', 180.00, 1, '2026-12-03', 1003, 3);

CREATE TABLE ANAMNESE (
    id_anamnese     int AUTO_INCREMENT,
    data_ana        date not null,
    alergias        varchar(300),
    medicamentos    varchar(300),
    doencas         varchar(300),
    observacoes     varchar(400),
    ativo           bool not null default true,
    id_paciente     int not null,

    PRIMARY KEY (id_anamnese),
    CONSTRAINT fk_anamnese FOREIGN KEY (id_paciente) REFERENCES PACIENTE (id_pessoa)
    ON DELETE RESTRICT
    ON UPDATE CASCADE
);

INSERT INTO ANAMNESE (data_ana, alergias, medicamentos, doencas, observacoes, ativo, id_paciente) VALUES
('2026-11-20', 'Dipirona', 'Nenhum', 'Nenhuma', 'Paciente ansiosa com anestesia.', true, 1),
('2026-11-25', 'Nenhuma', 'Losartana 50mg', 'Hipertensão controlada', 'Aferir pressão antes de procedimentos.', true, 2),
('2026-11-28', 'Penicilina', 'Antialérgico esporádico', 'Rinite alérgica', 'Nenhuma restrição adicional.', true, 3);

CREATE TABLE EXAME (
    id_exame        int AUTO_INCREMENT,
    tipo            varchar(60) not null,
    data_exa        date not null,
    caminho_arquivo varchar(100),
    ativo           bool not null default true,
    id_paciente     int not null,

    PRIMARY KEY (id_exame),
    CONSTRAINT fk_exame FOREIGN KEY (id_paciente) REFERENCES PACIENTE (id_pessoa)
    ON DELETE RESTRICT
    ON UPDATE CASCADE
);

INSERT INTO EXAME (tipo, data_exa, caminho_arquivo, ativo, id_paciente) VALUES
('Radiografia Panorâmica', '2026-11-21', '/exdames/pac1_panoramica.pdf', true, 1),
('Radiografia Periapical', '2026-12-02', '/exames/pac2_periapical_36.png', true, 2),
('Tomografia Computadorizada', '2026-11-29', '/exames/pac3_tomo_implante.dcm', true, 3);


