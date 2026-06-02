# Ultimate Bad Coffee API

> API REST Spring Boot 3.2 construida intencionalmente com dezenas de anti-patterns arquiteturais, de seguranca e de persistencia — um "museu de horrores" da engenharia de software para fins educacionais e de demonstracao.

[![Java](https://img.shields.io/badge/Java-21-blue?style=flat-square)](https://www.java.com/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-6DB33F?style=flat-square)](https://spring.io/projects/spring-boot)
[![License](https://img.shields.io/badge/license-MIT-green?style=flat-square)](./LICENSE)

---

## Sobre o Projeto

O **Ultimate Bad Coffee API** e um playground educacional que implementa propositalmente as piores praticas de desenvolvimento para que engenheiros de software possam identifica-las, compreende-las e evita-las em projetos reais.

Com 39 entidades JPA, 80+ endpoints em um unico controller de 1376 linhas, dados sensiveis vazados em logs, ausencia total de autenticacao e tratamento de erros que retorna HTTP 200 para qualquer excecao — cada aspecto deste projeto foi cuidadosamente projetado para violar principios SOLID, boas praticas de seguranca e convencoes da comunidade Spring.

**Diferencial:** Ao contrario de projetos bem construidos, este codigo e um catalogo vivo de erros reais encontrados em sistemas de producao, permitindo que times pratiquem code review, refactoring e identificacao de vulnerabilidades em um ambiente controlado.

---

## Stack & Arquitetura

| Camada | Tecnologia |
|--------|------------|
| Runtime | Java 21 (configurado como Java 17 no Maven) |
| Framework | Spring Boot 3.2.0 |
| Banco de dados | H2 in-memory (create-drop) |
| ORM | Hibernate 6.3 + JPA (Jakarta) |
| Build | Maven 3.9.6 (com Maven Wrapper) |
| Serializacao | Jackson (via Spring Boot Starter Web) |
| Testes | Nenhum (intencional) |
| Autenticacao | Nenhuma (intencional) |

> Padrao arquitetural: **Nenhum** — mistura intencional de MVC, Service Layer e logica no controller.

---

## Estrutura de Pastas

```
src/main/java/com/example/ultimatebadcoffee/
├── entity/          # 39 entidades JPA herdando BaseEntity (com campoLivre1-3)
├── enums/           # 10 enums de dominio
├── repository/      # 38 repositorios Spring Data JPA
├── service/
│   └── PedidoServiceRuim.java     # 542 linhas, metodo unico de 280+ linhas
├── controller/
│   ├── MonstroController.java     # 1376 linhas, ~80 endpoints
│   └── BaseControllerRuim.java    # Metodos genericos fazCoisa()
├── dto/             # 6 DTOs quase identicos as entidades, uso inconsistente
└── util/
    └── GlobalUtils.java           # 158 linhas de metodos estaticos acoplados

src/main/resources/
├── application.properties         # Propriedades duplicadas e contraditorias
└── data.sql                       # 352 linhas, IDs explicitos, seed data

docs/
├── system-feature-flows.md
└── data-model.md
```

---

## Como Rodar

### Pre-requisitos

- Java 17+ (configurado via Maven)
- Maven 3.9.6 (ou usar o Maven Wrapper incluso)

### Setup

```bash
# Compilar o projeto
mvn clean package -DskipTests

# Executar a API
java -jar target/ultimate-bad-coffee-api-0.0.1-SNAPSHOT.jar --server.port=8081
```

A API estara disponivel em `http://localhost:8081`.

> Nao ha necessidade de configurar banco de dados — o H2 em memoria e automatico com create-drop. Todos os seeds sao carregados via data.sql.

---

## API — Endpoints Principais

| Metodo | Rota | Descricao |
|--------|------|-----------|
| GET/POST/PUT/DELETE | `/api/clientes` | CRUD clientes (senha em texto plano) |
| GET/POST/PUT/DELETE | `/api/produtos` | CRUD produtos |
| GET/POST | `/api/categorias` | Categorias de produto |
| GET/POST/PUT | `/api/estoques` | Controle de estoque |
| GET/POST/PUT/DELETE | `/api/pedidos` | CRUD pedidos |
| POST | `/api/pedidos/{id}/checkout` | Checkout completo (22 passos no metodo unico) |
| POST | `/api/pedidos/{id}/avaliacao` | Avaliar pedido |
| GET | `/api/pedidos/{id}/detalhes-lazy` | Detalhes com LazyInitializationException |
| POST | `/api/pedidos/{id}/pagamento-inseguro` | Pagamento logando dados de cartao |
| GET | `/api/debug/dump` | Dump de dados internos (sem autenticacao) |
| GET | `/api/debug/stacktrace` | Stack trace interno exposto |
| GET | `/api/modo-caos` | Modo caos com Thread + synchronized + parallelStream |
| DELETE | `/api/perigo/apagar-varios` | Remove registros sem confirmacao |
| GET/POST/PUT/DELETE | `/api/qualquer-coisa` | Endpoint coringa |

> Collection Postman disponivel em `./ultimate-bad-coffee-api.postman_collection.json`.

---

## Anti-Patterns Catalogados

### Arquiteturais
- Controller unico com 80+ endpoints (MonstroController, 1376 linhas)
- Service de metodo unico com 280+ linhas (fazerTudoDoPedido)
- Acesso direto ao repository no controller sem camada de servico
- Injecao de dependencia por campo (`@Autowired private`)

### Persistencia (JPA/Hibernate)
- `FetchType.EAGER` na maioria dos relacionamentos (N+1 queries)
- `@JsonIgnore` parcial e inconsistente
- `LazyInitializationException` via OSIV
- `BaseEntity` com campos genericos `campoLivre1`, `campoLivre2`, `campoLivre3`

### Seguranca
- Credenciais hardcoded na classe main (admin:123456)
- `System.out.println` de dados sensiveis (CPF, senha, numero cartao, CVV, salario)
- Endpoint `/debug/dump` expoe dados internos sem autenticacao
- Senha em texto plano armazenada e trafegada
- Chaves de API e tokens expostos

### Tratamento de Erros
- HTTP 200 em todas as requisicoes (`try-catch(Exception)` retorna 200 sempre)
- `e.printStackTrace()` sem tratamento adequado
- Sem `@ControllerAdvice`, sem `@Transactional`

### Configuracao
- Propriedades duplicadas no `application.properties`
- Propriedades contraditorias (`server.port` duplicado com valor diferente)
- Senhas e chaves expostas no arquivo de configuracao

### Qualidade
- Zero testes (intencional)
- DTOs quase identicos as entidades, uso inconsistente
- `data.sql` com IDs explicitos e reset manual de sequencias

---

## Documentacao Tecnica

| Documento | Descricao |
|-----------|-----------|
| [Fluxos de Funcionalidades](./docs/system-feature-flows.md) | Fluxo interno de cada feature e arquitetura |
| [Modelo de Dados](./docs/data-model.md) | Entidades, campos, enums e relacionamentos |
| [Backlog](./backlog.md) | Status de desenvolvimento e itens pendentes |

---

## Status do Projeto

```
[x] v0.0.1 — Criacao de 39+ entidades JPA (2026-06-01)
[x] v0.0.1 — 80+ endpoints no MonstroController (2026-06-01)
[x] v0.0.1 — Compilacao e execucao bem-sucedidas (2026-06-01)
[ ] v0.1.0 — Expansao para 50+ entidades (pendente)
[ ] v0.1.0 — Anti-patterns avancados (cache eterno, ThreadLocal leak, SQL injection)
```

---

## Contribuindo

Este e um projeto educacional. Contribuicoes que adicionem novos anti-patterns ou melhorem a documentacao sao bem-vindas.

1. Fork o repositorio
2. Crie uma branch: `git checkout -b feature/novo-anti-pattern`
3. Commit: `git commit -m 'feat: adiciona anti-pattern de [nome]'`
4. Push: `git push origin feature/novo-anti-pattern`
5. Abra um Pull Request

---

## Licenca

Distribuido sob a licenca MIT. Veja [LICENSE](./LICENSE) para mais informacoes.
