CREATE TABLE IF NOT EXISTS lancamentos_financeiros (
 id BIGSERIAL PRIMARY KEY,
 natureza VARCHAR(10) NOT NULL CHECK (natureza IN ('RECEBER','PAGAR')),
 descricao VARCHAR(180) NOT NULL,
 cliente_id BIGINT REFERENCES clientes(id),
 pedido_id BIGINT REFERENCES pedidos(id),
 valor NUMERIC(12,2) NOT NULL CHECK (valor > 0),
 valor_liquidado NUMERIC(12,2) NOT NULL DEFAULT 0 CHECK (valor_liquidado >= 0 AND valor_liquidado <= valor),
 vencimento DATE NOT NULL,
 status VARCHAR(12) NOT NULL DEFAULT 'ABERTO' CHECK (status IN ('ABERTO','PARCIAL','QUITADO','CANCELADO')),
 criado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
CREATE INDEX IF NOT EXISTS idx_lancamentos_natureza_vencimento ON lancamentos_financeiros(natureza,vencimento);
CREATE INDEX IF NOT EXISTS idx_lancamentos_cliente_vencimento ON lancamentos_financeiros(cliente_id,vencimento);
CREATE TABLE IF NOT EXISTS movimentacoes_financeiras (
 id BIGSERIAL PRIMARY KEY,
 lancamento_id BIGINT NOT NULL REFERENCES lancamentos_financeiros(id),
 valor NUMERIC(12,2) NOT NULL CHECK (valor > 0),
 data_movimento DATE NOT NULL,
 forma VARCHAR(80),
 chave_idempotencia VARCHAR(80) UNIQUE,
 criado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
