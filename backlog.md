# Backlog — Ultimate Bad Coffee API

> Registro vivo do progresso do projeto. Atualizado a cada mudanca de estado de uma funcionalidade.
> **Ultima atualizacao:** 2026-06-01

---

## Sobre o Projeto

API Spring Boot 3.2 intencionalmente mal projetada com 39+ entidades JPA para demonstracao educacional de anti-patterns arquiteturais, de seguranca e de persistencia.

**Versao atual:** `0.0.1-SNAPSHOT`
**Stack principal:** Java 21, Spring Boot 3.2.0, H2, Hibernate 6.3, Maven 3.9.6

---

## Legenda

| Simbolo | Significado |
|---------|-------------|
| `[ ]` | Pendente |
| `[~]` | Em andamento |
| `[x]` | Concluido |
| `P0` | Critico — bloqueia outras features |
| `P1` | Alta prioridade |
| `P2` | Media prioridade |
| `P3` | Melhoria / nice-to-have |

---

## Em Andamento

_(nenhum)_

---

## Pendentes

### P1 — Expansao de Entidades

- `[ ]` Adicionar mais entidades (atingir 50+)

### P1 — Novos Anti-Patterns

- `[ ]` Endpoint de cache que nunca expira
- `[ ]` Vazamento de memoria com ThreadLocal
- `[ ]` SQL injection via @Query com concatenacao

---

## Concluidas

- `[x]` Criacao de 39+ entidades JPA com BaseEntity (2026-06-01)
- `[x]` 10 enums de dominio (2026-06-01)
- `[x]` 38 repositorios JPA para todas as entidades (2026-06-01)
- `[x]` MonstroController com 80+ endpoints (2026-06-01)
- `[x]` PedidoServiceRuim.fazerTudoDoPedido() com 280+ linhas (2026-06-01)
- `[x]` data.sql com dados iniciais e IDs explicitos (2026-06-01)
- `[x]` Compilacao e execucao bem-sucedidas (2026-06-01)
- `[x]` Resposta de todos os endpoints sem StackOverflow (2026-06-01)
- `[x]` Documentacao inicial (README, backlog, docs) (2026-06-01)

---

## Notas & Decisoes Pendentes

_(nenhuma)_
