CREATE TABLE IF NOT EXISTS tabelas_comerciais (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    vigencia_inicio DATE NOT NULL,
    vigencia_fim DATE,
    ativo BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT ck_tabela_vigencia CHECK (vigencia_fim IS NULL OR vigencia_fim >= vigencia_inicio)
);

CREATE TABLE IF NOT EXISTS regras_tabela_comercial (
    id BIGSERIAL PRIMARY KEY,
    tabela_id BIGINT NOT NULL REFERENCES tabelas_comerciais(id),
    servico_id BIGINT NOT NULL REFERENCES servicos_laboratorio(id),
    tipo VARCHAR(24) NOT NULL,
    valor NUMERIC(12,2) NOT NULL CHECK (valor >= 0),
    CONSTRAINT uk_regra_tabela_servico UNIQUE (tabela_id, servico_id),
    CONSTRAINT ck_regra_tipo CHECK (tipo IN ('PRECO_FIXO', 'DESCONTO_PERCENTUAL')),
    CONSTRAINT ck_regra_desconto CHECK (tipo <> 'DESCONTO_PERCENTUAL' OR valor <= 100)
);

ALTER TABLE clientes ADD COLUMN IF NOT EXISTS tabela_comercial_id BIGINT REFERENCES tabelas_comerciais(id);
ALTER TABLE servicos_pedido ADD COLUMN IF NOT EXISTS preco_base NUMERIC(12,2);
ALTER TABLE servicos_pedido ADD COLUMN IF NOT EXISTS tipo_regra_comercial VARCHAR(24);
ALTER TABLE servicos_pedido ADD COLUMN IF NOT EXISTS valor_regra_comercial NUMERIC(12,2);
ALTER TABLE servicos_pedido ADD COLUMN IF NOT EXISTS tabela_comercial_id BIGINT;
ALTER TABLE servicos_pedido ADD COLUMN IF NOT EXISTS tabela_comercial_nome VARCHAR(100);
