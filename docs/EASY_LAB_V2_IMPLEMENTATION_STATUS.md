# Easy Lab V2 — status da implementação

Atualizado em 2026-12-30. Esta branch é uma etapa de desenvolvimento e não deve ser tratada como versão pronta para produção.

## Implementado nesta branch

- Tabelas comerciais com nome, vigência e estado ativo/inativo.
- Regras por serviço: preço fixo ou desconto percentual.
- Associação e remoção de tabela comercial de um cliente por API.
- Resolução de preços no backend ao registrar uma OS; o preço informado pelo cliente web não é usado como fonte de verdade.
- Snapshot em cada serviço da OS com preço-base, regra, valor da regra e identificação/nome da tabela aplicada.
- Lançamentos manuais de contas a receber e pagar, associados opcionalmente a cliente e OS.
- Liquidações parciais e totais, saldo em aberto, histórico de movimentações e chave de idempotência.
- Resumo por período com contas a receber/a pagar por vencimento e recebimentos/pagamentos por data efetiva da movimentação.
- Migrações Flyway V2 e V3.

## Ainda pendente

- Telas e fluxos frontend para tabelas comerciais, associação de tabela e financeiro. As telas existentes ainda não expõem estas APIs.
- Testes automatizados específicos para cálculo de preços, vigência, liquidações concorrentes, idempotência e relatórios.
- Revisão e execução de todas as migrações contra uma cópia representativa do banco atual; nunca aplicar em produção sem backup e ensaio.
- Estornos, cancelamentos financeiros auditáveis, contas recorrentes, categorias, centros de custo, contas-caixa e conciliação bancária.
- Geração de títulos a receber a partir da condição de fechamento e faturamento de OS, após definição de regras de fechamento e datas de vencimento.
- Extrato financeiro detalhado do cliente e exportações PDF/CSV.
- Autenticação e autorização reais antes de implementar multi-laboratório. Não aceitar tenantId enviado livremente pelo frontend.
- NF-e/NFS-e: depende de provedor homologado, certificado/credenciais, regime tributário, município e dados fiscais reais.
- CI de backend e frontend confirmada. O último commit ainda aguarda execução/resultado dos checks; não declarar build validado até a conclusão.

## Regras de segurança e integridade

- Os valores são tratados com BigDecimal e NUMERIC(12,2).
- OS antigas preservam o snapshot comercial; alterações futuras na tabela não recalculam serviços já lançados.
- Liquidações não podem ultrapassar o saldo em aberto; a linha do lançamento é bloqueada durante a baixa.
- Uma chave de idempotência repetida não cria uma segunda movimentação e não pode ser reutilizada em outro lançamento.
- Não emitir ou simular documento fiscal autorizado sem confirmação do provedor fiscal.
