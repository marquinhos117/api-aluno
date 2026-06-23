-- cria o banco se nao existir
CREATE DATABASE IF NOT EXISTS gestaoalunos;

USE gestaoalunos;

-- cria a tabela de alunos
CREATE TABLE IF NOT EXISTS alunos (
    id               BIGINT       NOT NULL AUTO_INCREMENT,
    nome             VARCHAR(100) NOT NULL,
    sobrenome        VARCHAR(100) NOT NULL,
    endereco         VARCHAR(255),
    cpf              VARCHAR(14)  NOT NULL,
    numero_matricula VARCHAR(20)  NOT NULL,
    curso            VARCHAR(100) NOT NULL,
    periodo          VARCHAR(20)  NOT NULL,
    PRIMARY KEY (id)
);

-- insere dois alunos de exemplo
INSERT INTO alunos (nome, sobrenome, endereco, cpf, numero_matricula, curso, periodo)
VALUES ('Carlos', 'Souza', 'Rua das Flores, 123', '123.456.789-00', 'MAT-2026-001', 'Analise e Desenvolvimento de Sistemas', '3 semestre');

INSERT INTO alunos (nome, sobrenome, endereco, cpf, numero_matricula, curso, periodo)
VALUES ('Maria', 'Oliveira', 'Av. Brasil, 456', '987.654.321-00', 'MAT-2026-002', 'Ciencia da Computacao', '1 semestre');
