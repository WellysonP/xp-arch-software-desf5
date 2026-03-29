# xp-bootcamp-desf5

API REST desenvolvida com **Quarkus 3.x** e **Java 25** para gerenciamento de clientes, produtos e pedidos. O projeto foi construído com foco em boas práticas arquiteturais e preparado para uma futura migração para microsserviços.

---

## Tecnologias

| Tecnologia | Uso |
|---|---|
| Quarkus 3.x + Java 25 | Framework principal |
| PostgreSQL 17 | Banco de dados relacional |
| Hibernate ORM + Panache | Mapeamento objeto-relacional |
| Flyway | Versionamento e migração do banco |
| MapStruct 1.5.2 | Mapeamento entre camadas (gerado em tempo de compilação) |
| Jakarta CDI (Quarkus Arc) | Injeção de dependência |
| Jakarta Validation | Validação de entrada |
| Jakarta REST | Endpoints HTTP |
| SmallRye OpenAPI | Documentação automática da API |
| SmallRye Health | Health check da aplicação |

---

## Como Rodar

### Sem Docker (ambiente local)

**Pré-requisitos:** Java 25 e PostgreSQL rodando localmente.

Configure as variáveis de ambiente antes de iniciar:

```bash
export DB_URL=jdbc:postgresql://localhost:5432/xp-bootcamp-desf5
export DB_USERNAME=desf5
export DB_PASSWORD=desf5
```

Inicie a aplicação em modo de desenvolvimento (com live reload):

```bash
./gradlew quarkusDev
```

Ou compile e execute o JAR:

```bash
./gradlew build
java -jar build/quarkus-app/quarkus-run.jar
```

---

### Com Docker (docker-compose)

Sobe a aplicação e o banco de dados PostgreSQL juntos, sem nenhuma configuração adicional:

```bash
docker-compose up --build
```

O `docker-compose.yml` já define todas as variáveis de ambiente e conecta os serviços na rede `desf5-network`. O `Dockerfile` utiliza build multi-stage: a primeira etapa compila o projeto com JDK 25 e a segunda gera uma imagem de runtime enxuta baseada em UBI9, rodando com usuário não-root.

---

### Acessar a aplicação

A aplicação estará disponivel em:
```bash
http://localhost:8080
```



---

## Estrutura de Pastas

O projeto é organizado em módulos de domínio dentro de `src/main/java/br/com/wellyson/`. Cada módulo segue a mesma estrutura interna:

```
src/main/java/br/com/wellyson/
├── clients/                        # Domínio de clientes
│   ├── domain/
│   │   ├── models/                 # Entidade de domínio pura (sem anotações de framework)
│   │   └── enums/                  # Enums de domínio (ex: ClientStatus)
│   ├── application/
│   │   ├── commands/               # Java Records imutáveis com os dados de entrada
│   │   ├── ports/
│   │   │   ├── in/                 # Interfaces de casos de uso (contratos de entrada)
│   │   │   └── out/                # Interfaces de repositório (contratos de saída)
│   │   └── services/               # Implementações dos casos de uso
│   ├── adapters/
│   │   ├── in/rest/
│   │   │   ├── dtos/               # DTOs de Request e Response exclusivos da camada HTTP
│   │   │   └── ClientResource.java # Controller REST
│   │   └── out/persistence/
│   │       ├── entities/           # Entidades JPA mapeadas para o banco
│   │       ├── enums/              # Enums de persistência (espelham os enums de domínio)
│   │       └── repositories/       # Implementações Panache dos ports de saída
│   └── mappers/                    # Interfaces MapStruct (command, dto, entity)
│
├── orders/                         # Domínio de pedidos (estrutura idêntica)
├── products/                       # Domínio de produtos (estrutura idêntica)
│
├── shared/
│   ├── dtos/                       # PageRequest, PageResult, PagedResponseDTO, ErrorResponse
│   └── exceptions/                 # GlobalExceptionMapper (tratamento centralizado de erros)
│
├── health/                         # Health check customizado da aplicação
└── infrastructure/
    └── configs/
        └── RestApplication.java    # Define o base path /api para todos os endpoints
```

### Papel de cada componente

| Componente | Responsabilidade |
|---|---|
| `domain/models/` | Entidades de negócio puras. Contêm validações e métodos de fábrica (ex: `client.create(...)`, `order.cancel()`). Sem nenhuma anotação de framework. |
| `domain/enums/` | Enums que representam estados de negócio (ex: `ATIVO`, `INATIVO`, `PENDING`, `CANCELLED`). |
| `application/commands/` | Java Records que carregam os dados de entrada para os serviços. São imutáveis e tipados. |
| `application/ports/in/` | Interfaces que definem os contratos dos casos de uso (ex: `CreateClientUseCase`, `CancelOrderUseCase`). |
| `application/ports/out/` | Interfaces que definem os contratos dos repositórios (ex: `ClientRepositoryPort`). |
| `application/services/` | Implementam os ports de entrada. Orquestram a lógica de negócio chamando o domínio e os ports de saída. Anotados com `@ApplicationScoped` e `@Transactional`. |
| `adapters/in/rest/` | Controllers REST (recursos HTTP). Recebem requests, delegam para os casos de uso e retornam responses. |
| `adapters/in/rest/dtos/` | DTOs de Request (entrada validada) e Response (saída formatada). Vivem no adapter porque são contratos da API HTTP, não do domínio. |
| `adapters/out/persistence/entities/` | Entidades JPA com anotações do Hibernate (ex: `@Entity`, `@Table`, `@Column`). Mapeadas para as tabelas do banco. |
| `adapters/out/persistence/repositories/` | Implementam os ports de saída estendendo `PanacheRepository`. Traduzem entre o modelo de domínio e as entidades JPA. |
| `mappers/` | Interfaces MapStruct geradas em tempo de compilação. Cada módulo tem três mappers: `CommandMapper` (Request → Command), `DtoMapper` (Domain → Response DTO) e `EntityMapper` (Entity ↔ Domain). |
| `shared/` | Utilitários transversais: paginação (`PageRequest`, `PageResult`, `PagedResponseDTO`) e tratamento global de erros HTTP. |

---

## Decisões Arquiteturais

### Arquitetura Hexagonal (Ports & Adapters)

A aplicação segue a arquitetura hexagonal, onde o núcleo de negócio (domínio + aplicação) é completamente isolado de detalhes de infraestrutura como banco de dados, HTTP e frameworks.

```
[ REST Controller ] ──► [ Port IN (Use Case) ] ──► [ Service ]
                                                         │
                                              [ Port OUT (Repository) ]
                                                         │
                                              [ Panache Repository ] ──► [ PostgreSQL ]
```

![Arquitetura Hexagonal](src/main/resources/META-INF/resources/arch-hexagonal.png)

**Por quê usar hexagonal:**
- O domínio de negócio não sabe que existe um banco de dados ou uma API REST. Ele apenas expõe contratos (interfaces) e implementa regras.
- Qualquer adaptador pode ser trocado sem tocar no domínio: REST pode virar gRPC, PostgreSQL pode virar MongoDB, tudo sem alterar os serviços de aplicação.
- Facilita testes unitários: os serviços podem ser testados com repositórios falsos que implementam os mesmos ports de saída.

---

### Domínios Isolados — Preparação para Microsserviços

Os três módulos (`clients`, `products`, `orders`) **não têm nenhuma dependência direta entre si**. Cada um roda hexagonal de forma independente e não conhece as classes internas dos outros.

O ponto mais crítico está no módulo `orders`: o pedido precisa referenciar um cliente e seus itens precisam referenciar produtos, mas **essa referência é feita apenas pelo ID**:

```java
// Order.java — domínio de pedidos
public class Order {
    private Long clientId;        // apenas o ID, sem referência ao módulo clients
    private List<OrderItem> items;
}

// OrderItem.java
public class OrderItem {
    private Long productId;       // apenas o ID, sem referência ao módulo products
    private Integer quantity;
    private BigDecimal unitPrice;
}
```

No banco de dados, as tabelas `orders` e `order_items` **não possuem foreign keys** apontando para `clients` ou `products`. Isso é intencional.

**Por quê:** Quando o projeto for migrado para microsserviços, cada módulo pode se tornar um serviço independente com seu próprio banco de dados sem necessidade de refatoração profunda. O desacoplamento já está garantido desde o início.

---

### Padrão Command

As requests HTTP **nunca chegam diretamente** aos serviços de aplicação. Antes disso, são convertidas em **Commands** — Java Records imutáveis que representam a intenção do chamador:

```
CreateClientRequest (DTO HTTP)
        │
        ▼  ClientCommandMapper
CreateClientCommand (Record imutável)
        │
        ▼
CreateClientUseCase.execute(command)
```

**Por quê usar Commands:**
- Desacopla o formato da API (que pode mudar — campos, validações, versão) da assinatura dos casos de uso (que deve ser estável).
- Os serviços de aplicação nunca dependem de tipos da camada REST.
- Commands são imutáveis (Records), garantindo que os dados não sejam alterados no caminho.

---

### DTOs na Camada de Adapter

Os DTOs de Request e Response ficam em `adapters/in/rest/dtos/`, não no domínio nem na camada de aplicação.

**Por quê:** DTOs são contratos da API HTTP — são um detalhe de infraestrutura. Se a API mudar (novos campos, renomeações, versioning), apenas o adapter e seus mappers precisam ser alterados. O domínio permanece intacto.

O fluxo completo de dados é:

```
Request DTO  →(CommandMapper)→  Command  →(Service)→  Domain Model  →(DtoMapper)→  Response DTO
```

![Fluxo Transacional — Ciclo de Vida de uma Requisição](src/main/resources/META-INF/resources/fluxo-resposta.png)

---

### Injeção de Dependência com Jakarta CDI

A injeção de dependência é feita via **Quarkus Arc** (implementação Jakarta CDI). As anotações principais são:

- `@ApplicationScoped` — define o bean com ciclo de vida singleton (uma instância por aplicação). Usado em services, repositories e mappers.
- `@Inject` — injeta uma dependência. Usado para injetar use cases nos controllers, ports nos services e mappers em todos os pontos de conversão.

Os mappers do MapStruct são configurados com `componentModel = "jakarta"`, o que faz com que sejam gerados como beans CDI e possam ser injetados normalmente com `@Inject`, sem nenhuma configuração extra.

A inversão de dependência é garantida pelo CDI: o controller injeta uma interface (`CreateClientUseCase`), o Quarkus resolve automaticamente a implementação concreta (`CreateClientService`) em tempo de inicialização.

---

### Migrations com Versionamento Semântico

As migrations do Flyway seguem o padrão de **versionamento semântico** (`MAJOR.MINOR.PATCH`):

```
V1.0.0___CRIAR_SCHEMA_DESF5.sql          ← criação do schema
V1.1.0___CRIAR_TABELA_CLIENTS.sql        ← nova tabela (MINOR)
V1.1.1___SEED_CLIENTS.sql                ← dados iniciais (PATCH)
V1.2.0___CRIAR_TABELA_PRODUCTS.sql
V1.2.1___SEED_PRODUCTS.sql
V1.3.0___CRIAR_TABELA_ORDERS.sql
V1.3.1___SEED_ORDERS.sql
```

A convenção adotada é:
- **MAJOR** — mudanças estruturais no schema (novo schema, reestruturações grandes)
- **MINOR** — novas tabelas ou colunas
- **PATCH** — seeds de dados ou ajustes pontuais

---

## Autenticação

A autenticação **não está implementada** nesta versão. A dependência `smallrye-jwt` já está presente no projeto e a estrutura está preparada para receber proteção nos endpoints.

Quando necessário, a autenticação pode ser adicionada integrando o **Keycloak via Docker** como provedor de identidade, emitindo tokens JWT validados pelo Quarkus via SmallRye JWT — sem alterações significativas na lógica de negócio existente.
