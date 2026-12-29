# Easy Lab V2 — Arquitetura e plano de evolução

## Decisões aprovadas

- Documentos fiscais: NF-e e NFS-e.
- Acesso: multi-laboratório (multi-tenant).
- Tabelas comerciais: preço fixo e desconto percentual, com possibilidade de combinar regras.

## Princípios de arquitetura

1. Evoluir o sistema existente sem reescrever módulos funcionais antes de auditá-los.
2. Isolar todos os dados operacionais por laboratório (tenant).
3. Manter valores financeiros em `BigDecimal` no backend e tipos decimais no banco; nunca usar ponto flutuante para dinheiro.
4. Preservar o preço aplicado no momento da contratação em cada item da OS/romaneio. Alterações futuras na tabela não recalculam documentos históricos.
5. Separar o documento auxiliar em PDF do documento fiscal autorizado em XML/PDF. Um arquivo gerado localmente não equivale a uma nota fiscal autorizada.
6. Integrar provedores fiscais por adaptadores, sem acoplar regras de negócio a um único fornecedor.

## Domínios e módulos

### Plataforma e multi-laboratório
- Laboratório/tenant, unidades/filiais, usuários, convites, perfis e permissões.
- Contexto do tenant resolvido no servidor a partir da sessão autenticada; nunca confiar em `tenantId` enviado livremente pelo frontend.
- Todas as entidades de negócio recebem `tenant_id`; consultas, relacionamentos, jobs e arquivos são sempre escopados pelo tenant.
- Avaliar Row-Level Security no PostgreSQL como defesa adicional, além dos filtros obrigatórios na aplicação.
- Auditoria de ações administrativas, financeiras e fiscais.

### Clientes e tabelas comerciais
- Cadastro de tabelas com nome, vigência, estado ativo/inativo e laboratório proprietário.
- Associação de uma tabela padrão ao cliente, com possibilidade de exceções por serviço.
- Regras por serviço: preço fixo, desconto percentual, ou combinação de preço-base com desconto.
- Precedência sugerida: exceção específica do cliente > regra da tabela atribuída > tabela padrão do laboratório.
- Validar vigência e impedir regras ambíguas ou descontos inválidos.
- Ao criar/confirmar OS, calcular e persistir preço-base, regra aplicada, desconto, preço final e identificação/versão da tabela.

### Ordens de serviço e romaneios
- Cada serviço lançado na OS guarda um snapshot comercial imutável do preço aplicado.
- Romaneio agrega OS e serviços, quantidades, valores unitários, descontos e total.
- Reimpressões usam os valores históricos gravados; não recalculam com a tabela atual.
- Cancelamentos e ajustes devem gerar eventos/estornos auditáveis, não apagar movimentações financeiras já conciliadas.

### Financeiro
- Contas a receber e a pagar, parcelas, vencimentos, pagamentos, recebimentos, baixas parciais e estornos.
- Caixa/bancos, categorias, centros de custo, despesas recorrentes e transferências.
- Conciliação e trilha de auditoria; prevenção de duplicidade com chaves de idempotência.
- Relatório financeiro individual do cliente: período, OS, romaneios, serviços, tabela aplicada, documentos fiscais, pagamentos, créditos, débitos e saldo.
- Visão gerencial: fluxo de caixa, inadimplência, contas vencidas/a vencer, receitas/despesas e DRE gerencial.
- A emissão fiscal não deve, sozinha, registrar recebimento: faturamento e liquidação são eventos distintos.

### Fiscal
- Modelo comum para documento fiscal, com tipo NF-e/NFS-e, status, chave/número, série, protocolo, ambiente, datas, valores e vínculo com cliente/OS/romaneio.
- Adaptadores separados para NF-e e NFS-e, pois provedores, municípios, regras e payloads podem variar.
- Armazenar XML autorizado, PDF/DANFE ou representação auxiliar, retornos do provedor, eventos e histórico.
- Estados explícitos: rascunho, enviado, autorizado, rejeitado, cancelado e, quando aplicável, inutilizado.
- Exigir credenciais/certificado, dados fiscais, regime tributário, CNAE/serviço e configuração municipal/SEFAZ conforme o documento.
- Nunca apresentar PDF de romaneio ou recibo como nota fiscal autorizada.

### Relatórios e documentos
- Romaneio em PDF.
- Extrato financeiro por cliente em PDF e exportação tabular.
- Relatórios de faturamento, contas a receber/pagar, fluxo de caixa e produção.
- Arquivos fiscais XML/PDF vinculados ao documento fiscal e armazenados em object storage privado, com URLs temporárias e escopo por tenant.

## Modelo de dados inicial (conceitual)

- `tenants`, `tenant_units`, `users`, `tenant_memberships`, `roles`, `permissions`
- `clients`, `commercial_tables`, `commercial_table_rules`, `client_price_overrides`
- `service_catalog`, `service_orders`, `service_order_lines`, `delivery_notes`, `delivery_note_lines`
- `receivable_accounts`, `payable_accounts`, `financial_installments`, `financial_transactions`, `cash_accounts`, `cost_centers`, `financial_categories`
- `fiscal_documents`, `fiscal_document_events`, `fiscal_provider_configs`
- `audit_events`, `outbox_events`, `file_objects`

Todas as tabelas de negócio devem possuir `tenant_id`, índices compostos iniciando pelo tenant quando fizer sentido e restrições únicas também escopadas pelo tenant.

## Fluxo comercial e financeiro

1. Usuário seleciona cliente ao criar OS.
2. Backend identifica a tabela comercial válida do cliente e resolve preço por serviço.
3. Backend grava snapshot da regra, preço-base, desconto e preço final em cada linha da OS.
4. Romaneio apresenta os mesmos valores e totaliza sem recalcular.
5. Ao faturar, o sistema cria o documento fiscal apropriado e registra o vínculo com OS/romaneio.
6. O financeiro cria títulos a receber conforme condição de pagamento; pagamentos/baixas são registrados separadamente.
7. Extrato do cliente consolida títulos, pagamentos, créditos, débitos e saldo, com rastreabilidade até OS, romaneio e documento fiscal.

## Segurança e integridade

- Autenticação e autorização por tenant e função (RBAC).
- Verificação de tenant em cada endpoint, consulta, arquivo e tarefa assíncrona.
- Testes automatizados de isolamento entre dois laboratórios.
- Segredos fiscais e certificados fora do repositório; criptografia e controle de acesso.
- Logs sem senhas, tokens, certificados ou dados fiscais desnecessários.
- Transações de banco para faturamento e baixa; eventos assíncronos com outbox e idempotência.
- Migrações versionadas; evitar depender de `ddl-auto=update` em produção.

## Plano de implementação

### Fase 0 — auditoria e fundação
- Inventariar frontend, backend, persistência, autenticação, testes e deploy atuais.
- Definir estratégia de migração de dados e criar ambiente de testes.
- Criar tenant, membership, contexto de tenant, RBAC e testes de isolamento antes de liberar multi-lab.

### Fase 1 — catálogo e preços
- Catálogo de serviços.
- Tabelas comerciais, regras fixas/percentuais e exceções por cliente.
- Cálculo server-side e snapshots de preço na OS.
- Romaneio atualizado com preço e desconto por linha.

### Fase 2 — financeiro
- Contas a receber/pagar, parcelas, pagamentos, baixas parciais e estornos.
- Caixa, categorias, centros de custo e relatórios.
- Extrato individual por cliente e integração com romaneios.

### Fase 3 — fiscal
- Configuração fiscal por tenant.
- Seleção e homologação do provedor NF-e/NFS-e.
- Emissão em ambiente de homologação, tratamento de rejeições e cancelamento.
- Armazenamento de XML autorizado e PDF correspondente.

### Fase 4 — relatórios, operação e produção
- Indicadores gerenciais, exportações, auditoria, alertas e rotinas de fechamento.
- Testes de carga, segurança, backup e restauração.
- Implantação gradual por laboratório.

## Pontos que dependem de configuração fiscal real

A implementação da emissão legal depende do enquadramento tributário de cada laboratório, dados cadastrais, certificado digital quando exigido, município e provedor de NFS-e, credenciamento/ambiente SEFAZ para NF-e e contratação/custos do integrador. A arquitetura suporta os dois tipos, mas não deve prometer autorização fiscal antes dessas integrações e validações.

## Critérios de aceite essenciais

- Um laboratório não consegue consultar, alterar, exportar ou baixar dados de outro.
- Alterar uma tabela comercial não modifica OS/romaneios antigos.
- Preço fixo, percentual e combinação produzem valores determinísticos e testados.
- Romaneio e extrato do cliente apresentam o mesmo valor comercial persistido.
- Pagamento parcial atualiza saldo sem apagar histórico.
- Documento fiscal só recebe status autorizado após confirmação do provedor.
- XML/PDF ficam vinculados ao tenant, cliente e operação correta.
