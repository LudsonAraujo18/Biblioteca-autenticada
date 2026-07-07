-- Tabela Editora
CREATE TABLE editora (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    cnpj VARCHAR(18) NOT NULL UNIQUE
);

-- Tabela Autor
CREATE TABLE autor (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    nacionalidade VARCHAR(100) NOT NULL
);

-- Tabela ResumoLivro
CREATE TABLE resumo_livro (
    id BIGSERIAL PRIMARY KEY,
    texto TEXT NOT NULL
);

-- Tabela Livro
CREATE TABLE livro (
    id BIGSERIAL PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    isbn VARCHAR(13) NOT NULL UNIQUE,
    ano_publicacao INTEGER NOT NULL,
    editora_id BIGINT NOT NULL,
    resumo_livro_id BIGINT UNIQUE
);

-- Tabela associativa Livro_Autor
CREATE TABLE livro_autor (
    livro_id BIGINT NOT NULL,
    autor_id BIGINT NOT NULL,
    PRIMARY KEY (livro_id, autor_id),
    FOREIGN KEY (livro_id) REFERENCES livro(id) ON DELETE CASCADE,
    FOREIGN KEY (autor_id) REFERENCES autor(id) ON DELETE CASCADE
);

-- Tabela Usuario
CREATE TABLE usuario (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL
);

-- Chaves estrangeiras
ALTER TABLE livro
ADD CONSTRAINT fk_livro_editora
FOREIGN KEY (editora_id) REFERENCES editora(id);

ALTER TABLE livro
ADD CONSTRAINT fk_livro_resumo
FOREIGN KEY (resumo_livro_id) REFERENCES resumo_livro(id);

-- Tabelas de auditoria do Hibernate Envers
CREATE TABLE livro_audit (
    id BIGSERIAL PRIMARY KEY,
    rev BIGINT NOT NULL,
    revtype SMALLINT NOT NULL,
    titulo VARCHAR(255),
    isbn VARCHAR(13),
    ano_publicacao INTEGER,
    editora_id BIGINT,
    resumo_livro_id BIGINT
);

CREATE TABLE revinfo (
    rev BIGSERIAL PRIMARY KEY,
    timestamp BIGINT NOT NULL,
    username VARCHAR(255)
);

ALTER TABLE livro_audit
ADD CONSTRAINT fk_livro_audit_revinfo
FOREIGN KEY (rev) REFERENCES revinfo(rev);