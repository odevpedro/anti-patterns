# Data Model — Ultimate Bad Coffee API

> Documento vivo do modelo de dados. Atualizado sempre que uma entidade for criada, alterada ou removida.
> **Ultima atualizacao:** 2026-06-01

---

## Indice

- [Visao Geral](#visao-geral)
- [Entidades](#entidades)
- [Enums e Dominio de Valores](#enums-e-dominio-de-valores)
- [Classificacao de Privacidade](#classificacao-de-privacidade)
- [Decisoes de Modelagem (Anti-Patterns)](#decisoes-de-modelagem-anti-patterns)

---

## Visao Geral

Modelo de dados com 39 entidades JPA mapeadas para H2 in-memory com estrategia `create-drop`. O nucleo do dominio gira em torno de cliente, produto, pedido, pagamento e entrega, com entidades de suporte para endereco, telefone, ingrediente, lote, estoque, cupom, avaliacao, notificacao e auditoria.

**Banco de dados:** H2 in-memory (create-drop)
**ORM:** Hibernate 6.3 / JPA (Jakarta)
**Estrategia de fetch:** FetchType.EAGER na maioria dos relacionamentos (N+1 garantido)
**Estrategia de heranca:** MappedSuperclass via BaseEntity (campos repetidos em todas as tabelas)

---

## Entidades

---

### BaseEntity

Classe base abstrata que todas as entidades estendem. Contem campos de auditoria e campos genericos que representam um anti-pattern de tabela generica.

**Tabela:** (abstrata — campos herdados por todas as tabelas)

| Campo | Tipo | Nullable | Descricao | Anti-Pattern |
|-------|------|----------|-----------|--------------|
| `id` | BIGINT (PK) | Nao | Identificador unico, gerado por identity | OK |
| `createdAt` | TIMESTAMP | Sim | Data de criacao | Ausencia de `@CreationTimestamp` |
| `updatedAt` | TIMESTAMP | Sim | Data de atualizacao | Ausencia de `@UpdateTimestamp` |
| `version` | INTEGER | Sim | Controle de versao (otimista) | Nullable para Version |
| `ativo` | BOOLEAN | Sim | Soft delete | Nao deveria estar na base |
| `observacaoInterna` | VARCHAR(255) | Sim | Observacao interna | Nome inconsistente (pt-br + en) |
| `codigoInterno` | VARCHAR(255) | Sim | Codigo interno | Generico sem utilidade clara |
| `usuarioCriacao` | VARCHAR(255) | Sim | Usuario que criou | Sem FK para tabela de usuarios |
| `usuarioAlteracao` | VARCHAR(255) | Sim | Usuario que alterou | Sem FK para tabela de usuarios |
| `origem` | VARCHAR(255) | Sim | Origem do registro | Campo sem enumeracao |
| `tag` | VARCHAR(255) | Sim | Tag de classificacao | String livre sem controle |
| `campoLivre1` | VARCHAR(255) | Sim | Campo livre generico | Anti-pattern: expansao via string |
| `campoLivre2` | VARCHAR(255) | Sim | Campo livre generico | Anti-pattern: expansao via string |
| `campoLivre3` | VARCHAR(255) | Sim | Campo livre generico | Anti-pattern: expansao via string |

---

### Cliente

**Tabela:** `cliente`

| Campo | Tipo | Nullable | Descricao |
|-------|------|----------|-----------|
| `nome` | VARCHAR(255) | Nao | Nome do cliente |
| `email` | VARCHAR(255) | Nao | Email |
| `cpf` | VARCHAR(255) | Nao | CPF (sem validacao ou hash) |
| `senha` | VARCHAR(255) | Sim | Senha em texto plano |
| `dataNascimento` | TIMESTAMP | Sim | Data de nascimento |

**Relacionamentos:**
- Um `Cliente` tem muitos `Endereco` via `endereco.cliente_id` (EAGER)
- Um `Cliente` tem muitos `Telefone` via `telefone.cliente_id` (EAGER)
- Um `Cliente` tem muitos `Pedido` via `pedido.cliente_id` (EAGER)
- Um `Cliente` tem muitos `DocumentoCliente` via `documento_cliente.id_cliente` (LAZY)
- Um `Cliente` tem muitos `Notificacao` via `notificacao.cliente_id` (LAZY)
- Um `Cliente` tem muitos `PreferenciaCliente` via `preferencia_cliente.cliente_id` (EAGER)
- Um `Cliente` tem muitos `SessaoUsuario` via `sessao_usuario.cliente_id` (LAZY)
- Um `Cliente` tem muitos `TokenResetSenha` via `token_reset_senha.cliente_id` (LAZY)

---

### Produto

**Tabela:** `produto`

| Campo | Tipo | Nullable | Descricao |
|-------|------|----------|-----------|
| `nome` | VARCHAR(255) | Nao | Nome do produto |
| `descricao` | VARCHAR(255) | Sim | Descricao |
| `preco` | DOUBLE | Sim | Preco unitario |
| `quantidadeEstoque` | INTEGER | Sim | Quantidade em estoque |

**Relacionamentos:**
- Muitos `Produto` tem um `CategoriaProduto` via `produto.categoria_id` (EAGER)
- Muitos `Produto` tem um `Fornecedor` via `produto.fornecedor_id` (EAGER)
- Um `Produto` tem muitos `Ingrediente` via `ingrediente.produto_id` (EAGER)
- Um `Produto` tem muitos `LoteProduto` via `lote_produto.produto_id` (EAGER)

---

### Pedido

**Tabela:** `pedido`

| Campo | Tipo | Nullable | Descricao |
|-------|------|----------|-----------|
| `dataPedido` | TIMESTAMP | Sim | Data do pedido |
| `status` | VARCHAR(50) | Sim | Status (enum StatusPedido, mas armazenado como String) |
| `tipo` | VARCHAR(50) | Sim | Tipo (enum TipoPedido, mas armazenado como String) |
| `valorTotal` | DOUBLE | Sim | Valor total |
| `taxaServico` | DOUBLE | Sim | Taxa de servico |
| `taxaEntrega` | DOUBLE | Sim | Taxa de entrega |
| `observacao` | VARCHAR(255) | Sim | Observacao |

**Relacionamentos:**
- Muitos `Pedido` tem um `Cliente` via `pedido.cliente_id` (EAGER)
- Muitos `Pedido` tem um `Funcionario` via `pedido.funcionario_id` (EAGER)
- Muitos `Pedido` tem um `UnidadeCafeteria` via `pedido.unidade_id` (EAGER)
- Muitos `Pedido` tem uma `Mesa` via `pedido.mesa_id` (EAGER)
- Muitos `Pedido` tem um `Cupom` via `pedido.cupom_id` (EAGER)
- Um `Pedido` tem muitos `ItemPedido` via `item_pedido.pedido_id` (EAGER)
- Um `Pedido` tem um `Pagamento` via `pagamento.pedido_id` (EAGER)
- Um `Pedido` tem um `Desconto` via `desconto.pedido_id` (LAZY)
- Um `Pedido` tem um `Taxa` via `taxa.pedido_id` (LAZY)
- Um `Pedido` tem uma `Entrega` via `entrega.pedido_id` (LAZY)
- Um `Pedido` tem uma `NotaFiscal` via `nota_fiscal.pedido_id` (LAZY)
- Um `Pedido` tem uma `AvaliacaoPedido` via `avaliacao_pedido.pedido_id` (LAZY)
- Um `Pedido` tem muitos `HistoricoStatusPedido` via `historico_status_pedido.pedido_id` (EAGER)

---

### Demais Entidades (Lista Resumida)

| Entidade | Tabela | Relacionamento Principal |
|----------|--------|--------------------------|
| `Endereco` | `endereco` | N:1 com Cliente |
| `Telefone` | `telefone` | N:1 com Cliente |
| `DocumentoCliente` | `documento_cliente` | N:1 com Cliente |
| `PreferenciaCliente` | `preferencia_cliente` | N:1 com Cliente |
| `CategoriaProduto` | `categoria_produto` | 1:N com Produto |
| `SubcategoriaProduto` | `subcategoria_produto` | N:1 com CategoriaProduto |
| `Fornecedor` | `fornecedor` | 1:N com Produto |
| `Ingrediente` | `ingrediente` | N:1 com Produto |
| `LoteProduto` | `lote_produto` | N:1 com Produto |
| `Estoque` | `estoque` | 1:1 com Produto |
| `ItemPedido` | `item_pedido` | N:1 com Pedido e Produto |
| `Pagamento` | `pagamento` | 1:1 com Pedido |
| `Desconto` | `desconto` | 1:1 com Pedido |
| `Taxa` | `taxa` | 1:1 com Pedido |
| `Entrega` | `entrega` | 1:1 com Pedido |
| `NotaFiscal` | `nota_fiscal` | 1:1 com Pedido |
| `AvaliacaoPedido` | `avaliacao_pedido` | 1:1 com Pedido |
| `HistoricoStatusPedido` | `historico_status_pedido` | N:1 com Pedido |
| `Cupom` | `cupom` | 1:N com Pedido |
| `UnidadeCafeteria` | `unidade_cafeteria` | 1:N com Pedido e Funcionario |
| `Mesa` | `mesa` | N:1 com UnidadeCafeteria |
| `Reserva` | `reserva` | N:1 com Mesa e Cliente |
| `Funcionario` | `funcionario` | N:1 com UnidadeCafeteria |
| `Notificacao` | `notificacao` | N:1 com Cliente |
| `SessaoUsuario` | `sessao_usuario` | N:1 com Cliente |
| `TokenResetSenha` | `token_reset_senha` | N:1 com Cliente |
| `LogAuditoria` | `log_auditoria` | Independente |
| `EventoSistema` | `evento_sistema` | Independente |

---

## Enums e Dominio de Valores

### StatusPedido

Usado em: `pedido.status`, `historico_status_pedido.status_anterior`, `historico_status_pedido.status_novo`

| Valor | Significado |
|-------|-------------|
| `PENDENTE` | Pedido criado, aguardando processamento |
| `EM_PREPARACAO` | Em preparacao |
| `PRONTO` | Pronto para retirada/entrega |
| `FINALIZADO` | Finalizado |
| `CANCELADO` | Cancelado |
| `CANCELADO_POR_FALTA_ESTOQUE` | Cancelado por falta de estoque |
| `AGUARDANDO_PAGAMENTO` | Aguardando pagamento |
| `PAGAMENTO_RECUSADO` | Pagamento recusado |
| `EM_ROTA_DE_ENTREGA` | Em rota de entrega |
| `ENTREGUE` | Entregue |

### FormaPagamento

Usado em: `pagamento.forma_pagamento`

| Valor | Significado |
|-------|-------------|
| `DINHEIRO` | Dinheiro |
| `CARTAO_CREDITO` | Cartao de credito |
| `CARTAO_DEBITO` | Cartao de debito |
| `PIX` | PIX |
| `VALE_REFEICAO` | Vale refeicao |
| `BITCOIN_FAKE` | Bitcoin (fake) |
| `TROCA_DE_PRODUTO` | Troca de produto |

### Demais Enums

`StatusPagamento`, `CargoFuncionario`, `TipoPedido`, `TipoEntrega`, `StatusEntrega`, `TipoNotificacao`, `TipoEventoSistema`, `BandeiraCartao` — definidos em `src/main/java/com/example/ultimatebadcoffee/enums/`.

**Nota sobre anti-pattern:** Todos os enums sao armazenados como `VARCHAR` nas tabelas, sem `@Enumerated(EnumType.STRING)` explicito ou validacao de constraints CHECK no banco.

---

## Classificacao de Privacidade

| Campo | Tabela | Classificacao | Problema |
|-------|--------|---------------|----------|
| `senha` | `cliente` | Critico | Armazenada em texto plano, exposta em System.out |
| `cpf` | `cliente` | Sensivel — art. 5 LGPD | Exposto em System.out e respostas de API |
| `email` | `cliente` | Pessoal | Exposto sem criptografia |
| `numeroCartao` | `pagamento` | Critico | Armazenado e logado em texto plano |
| `cvv` | `pagamento` | Critico | Armazenado (viola PCI DSS) e logado |
| `salario` | `funcionario` | Sensivel | Exposto em respostas de API |
| `cpf` | `funcionario` | Sensivel | Exposto sem protecao |

---

## Decisoes de Modelagem (Anti-Patterns)

### ADR-DM-001 — Campos Genericos na BaseEntity

| Campo | Detalhe |
|-------|---------|
| **Status** | Implementado (anti-pattern intencional) |
| **Data** | 2026-06-01 |
| **Contexto** | Necessidade de armazenar dados extras sem modificar o schema |
| **Decisao** | Adicionar `campoLivre1`, `campoLivre2`, `campoLivre3` como VARCHAR(255) |
| **Alternativas** | `@ElementCollection`, tabela separada `atributo_extra`, JSON column |
| **Consequencias** | Perda de tipo, ausencia de constraints, acoplamento por posicao |

### ADR-DM-002 — FetchType.EAGER como Padrao

| Campo | Detalhe |
|-------|---------|
| **Status** | Implementado (anti-pattern intencional) |
| **Data** | 2026-06-01 |
| **Contexto** | Simplificar o acesso a dados relacionados sem planejar performance |
| **Decisao** | Usar FetchType.EAGER na maioria dos relacionamentos @ManyToOne e @OneToMany |
| **Alternativas** | FetchType.LAZY com JPQL fetch joins, EntityGraph, batch fetching |
| **Consequencias** | N+1 queries, sobrecarga de memoria, serializacao circular |
