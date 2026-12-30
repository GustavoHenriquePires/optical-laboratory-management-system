CREATE TABLE IF NOT EXISTS clientes (
    id BIGSERIAL PRIMARY KEY,
    razao_social VARCHAR(120),
    nome_fantasia VARCHAR(120),
    cnpj VARCHAR(14),
    inscricao_estadual VARCHAR(14),
    uf VARCHAR(2),
    telefone VARCHAR(11),
    email VARCHAR(150),
    condicao_fechamento VARCHAR(20),
    data_cadastro TIMESTAMP
);

ALTER TABLE clientes DROP COLUMN IF EXISTS cpf;
ALTER TABLE clientes DROP COLUMN IF EXISTS nome;
ALTER TABLE clientes ADD COLUMN IF NOT EXISTS razao_social VARCHAR(120);
ALTER TABLE clientes ADD COLUMN IF NOT EXISTS nome_fantasia VARCHAR(120);
ALTER TABLE clientes ADD COLUMN IF NOT EXISTS cnpj VARCHAR(14);
ALTER TABLE clientes ADD COLUMN IF NOT EXISTS inscricao_estadual VARCHAR(14);
ALTER TABLE clientes ADD COLUMN IF NOT EXISTS uf VARCHAR(2);
ALTER TABLE clientes ADD COLUMN IF NOT EXISTS condicao_fechamento VARCHAR(20);

CREATE UNIQUE INDEX IF NOT EXISTS uk_clientes_cnpj ON clientes (cnpj) WHERE cnpj IS NOT NULL;
