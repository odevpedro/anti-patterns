# System Feature Flows

> Registro historico e incremental dos fluxos internos de cada funcionalidade.
> Este documento cresce a cada nova feature implementada e nunca tem secoes removidas.

---

## Indice

- [Visao Geral da Arquitetura](#visao-geral-da-arquitetura)
- [Convencoes deste Documento](#convencoes-deste-documento)
- [Feature: CRUD de Clientes](#feature-crud-de-clientes)
- [Feature: Checkout de Pedido](#feature-checkout-de-pedido)

---

## Visao Geral da Arquitetura

**Padrao arquitetural:** Nenhum — mistura intencional de MVC, Service Layer e logica no controller.

**Fluxo global de uma requisicao:**

```
HTTP Request
    └── MonstroController (unico controller, 1376 linhas)
            └── try-catch(Exception) → HTTP 200 sempre
                    ├── Repository (JPA, acesso direto sem service layer)
                    ├── Service (PedidoServiceRuim, metodo unico de 280+ linhas)
                    └── System.out.println (dados sensiveis vazados)
```

**Violacoes arquiteturais catalogadas:**

| Camada | Problema |
|--------|----------|
| `controller` | Injecao de dependencia por campo (`@Autowired private`), repositorios injetados diretamente |
| `service` | Metodo unico onipresente que acumula validacao, calculo, persistencia, gateway, email, auditoria |
| `repository` | Chamado diretamente do controller na maioria dos endpoints, sem camada intermediaria |
| `entity` | Acoplamento entre camadas: entidades JPA expostas diretamente na resposta HTTP |

---

## Convencoes deste Documento

- **Anti-patterns** sao intencionais e documentados como tal
- **Erros** sao capturados como `Exception` generica e retornam HTTP 200 com mensagem generica
- **Dados sensiveis** sao expostos via `System.out.println` em todas as camadas
- **DTOs** sao usados de forma inconsistente — alguns endpoints usam, outros recebem a entidade diretamente
- **Transacoes** nao sao gerenciadas explicitamente (sem `@Transactional`)

---

# Feature: CRUD de Clientes

> **Versao:** 1.0.0
> **Implementada em:** 2026-06-01
> **Status:** Concluida

---

## Resumo

CRUD completo de clientes com armazenamento de senha em texto plano e exposicao de dados sensiveis via console.

**Motivacao:** Demonstrar violacoes de seguranca (LGPD/PCI DSS) e boas praticas de API REST.
**Resultado:** Clientes com CPF e senha trafegam em texto plano e sao logados no console do servidor.

---

## Fluxo Principal

### 1. Ponto de Entrada

- **Tipo:** HTTP REST
- **Arquivo:** `MonstroController.java`
- **Rota:** `/api/clientes` (GET, POST, PUT, DELETE)
- **Autenticacao:** Nenhuma

### 2. Validacao de Entrada

Nao ha validacao formal. Campos obrigatorios como `nome`, `email` e `cpf` na entidade JPA possuem `@Column(nullable = false)`, mas a validacao e delegada ao banco, gerando `DataIntegrityViolationException` que e capturada pelo bloco `try-catch(Exception)` e retorna HTTP 200.

### 3. Orquestracao

- **Arquivo:** `MonstroController.java` (metodos de clientes)

1. Controller recebe a requisicao HTTP
2. Repository e chamado diretamente (sem service layer)
3. Entidade e retornada diretamente na resposta (serializacao Jackson)
4. `System.out.println` exibe dados do cliente no console (CPF, senha)

### 4. Violacoes de Seguranca

| Violacao | Descricao | Localizacao |
|----------|-----------|-------------|
| Senha em texto plano | Campo `senha` armazenado sem hash | `Cliente.java:60` |
| Exposicao de CPF | `System.out.println("CPF: " + cliente.getCpf())` | `MonstroController.java` |
| Exposicao de senha | `System.out.println("Senha: " + cliente.getSenha())` | `MonstroController.java` |
| Sem autenticacao | Qualquer cliente pode ser listado/criado/alterado sem credenciais | `MonstroController.java` |

### 5. Persistencia

| Repository | Operacao | Localizacao |
|------------|----------|-------------|
| `ClienteRepository` | `findAll()`, `save()`, `findById()`, `delete()` | Controller (injeção direta) |

### 6. Resposta Final

**Sucesso — `200 OK` (inclusive em caso de erro):**

```json
{
  "id": 1,
  "nome": "Maria",
  "email": "maria@email.com",
  "cpf": "123.456.789-00",
  "senha": "123456",
  "enderecos": [ ... ],
  "telefones": [ ... ]
}
```

---

# Feature: Checkout de Pedido

> **Versao:** 1.0.0
> **Implementada em:** 2026-06-01
> **Status:** Concluida

---

## Resumo

Fluxo completo de checkout de pedido implementado em um unico metodo de 280+ linhas que acumula responsabilidades de validacao, calculo, persistencia, gateway de pagamento, envio de email, auditoria e eventos de sistema.

**Motivacao:** Demonstrar o anti-pattern do metodo onipresente (god method) e violacoes de segregacao de responsabilidades (SRP).
**Resultado:** Um metodo que viola todos os principios SOLID e expoe dados sensiveis de cartao de credito no console.

---

## Fluxo Principal

### 1. Ponto de Entrada

- **Tipo:** HTTP REST
- **Arquivo:** `MonstroController.java` e `PedidoServiceRuim.java`
- **Rota:** `POST /api/pedidos/{id}/checkout`
- **Autenticacao:** Nenhuma

### 2. Validacao de Entrada

Validacao manual feita dentro do metodo `fazerTudoDoPedido()` com null checks e verificacoes de valores negativos. Nao ha validacao declarativa ou framework de bean validation.

### 3. Orquestracao — Metodo Unico

- **Arquivo:** `PedidoServiceRuim.java`
- **Metodo:** `fazerTudoDoPedido()` (280+ linhas)

O metodo executa sequencialmente:

1. Busca o pedido no repositorio
2. Busca o cliente associado
3. Calcula subtotal iterando sobre itens do pedido
4. Aplica taxa de servico (10%)
5. Aplica taxa de entrega
6. Busca e aplica cupom de desconto
7. Cria entidade `Desconto`
8. Cria entidade `Taxa`
9. Persiste o pedido atualizado
10. Baixa de estoque falsa (apenas log)
11. Simula gateway de pagamento (`Thread.sleep` + `System.out`)
12. Loga dados sensiveis do cartao (numero, CVV, senha)
13. Envia email fake (`System.out`)
14. Cria `LogAuditoria`
15. Cria `EventoSistema`
16. Loga API keys e tokens no console

### 4. Violacoes

| Principio | Violacao |
|-----------|----------|
| SRP | Um unico metodo faz validacao, calculo, persistencia, gateway, email, auditoria |
| OCP | Qualquer alteracao no fluxo requer modificacao do metodo existente |
| DIP | Depende de implementacoes concretas dos repositorios e `System.out` |
| Seguranca | Loga numero de cartao, CVV, senha e tokens no console |
| Tratamento de erros | `try-catch(Exception)` retorna HTTP 200 para qualquer erro |

### 5. Persistencia

| Repository | Operacao |
|------------|----------|
| `PedidoRepository` | Busca e atualizacao do pedido |
| `ClienteRepository` | Busca do cliente |
| `CupomRepository` | Busca de cupom |
| `DescontoRepository` | Criacao de desconto |
| `TaxaRepository` | Criacao de taxa |
| `LogAuditoriaRepository` | Criacao de log |
| `EventoSistemaRepository` | Criacao de evento |

### 6. Resposta Final

**Sucesso — `200 OK` (inclusive em caso de erro):**

```json
{
  "id": 1,
  "status": "FINALIZADO",
  "valorTotal": 29.70,
  "cliente": { ... },
  "itens": [ ... ],
  "pagamento": { ... }
}
```

---

## Historico de Alteracoes

| Data | Versao | Descricao |
|------|--------|-----------|
| 2026-06-01 | 1.0.0 | Criacao inicial: CRUD clientes e checkout de pedido |
