# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Commands

```bash
# Development (live reload)
./gradlew quarkusDev

# Build
./gradlew build

# Run tests
./gradlew test

# Run a single test class
./gradlew test --tests "br.com.wellyson.clients.ClassName"

# Native build (requires GraalVM)
./gradlew build -Dquarkus.package.type=native
```

## Architecture

This is a **Quarkus 3.x / Java 25** microservice using **Hexagonal Architecture (Ports & Adapters)**. Each domain module under `src/main/java/br/com/wellyson/` follows this structure:

```
<module>/
├── domain/
│   ├── models/       # Pure domain entities (no framework annotations, constructor validation)
│   └── enums/
├── application/
│   ├── commands/     # Java records used as input commands
│   ├── ports/
│   │   ├── in/       # Use case interfaces (input ports)
│   │   └── out/      # Repository/external service interfaces (output ports)
│   └── services/     # Business logic implementing input ports (@ApplicationScoped, @Transactional)
├── adapters/
│   ├── in/rest/      # REST controllers with request/response DTOs (Jakarta REST)
│   └── out/persistence/repositories/  # Panache repositories implementing output ports
└── mappers/          # MapStruct interfaces: domain↔entity, domain↔DTO, request↔command
```

Current modules: `clients/` (full), `orders/` (full), `products/` (placeholder), `shared/` (global error DTOs, pagination, exception mappers).

### Key Patterns

- **Commands** are Java records passed from controllers into services (not DTOs directly)
- **MapStruct mappers** are generated at compile time — there are separate mappers for entity↔domain, domain↔DTO, and request↔command conversions
- **Domain models** perform constructor-based validation with Portuguese error messages (see `Client.java`)
- **Global exception handling** in `shared/` provides consistent error responses across all modules
- **Pagination** is handled via shared DTOs in `shared/`

## Key Configuration

- REST base path: `/api`
- Swagger UI: `http://localhost:8080/docs`
- OpenAPI JSON: `http://localhost:8080/swagger`
- Health check: `http://localhost:8080/health`
- Quarkus Dev UI: `http://localhost:8080/q/dev/`

## Database

PostgreSQL is required — dev services are disabled. Configure via environment variables:

| Variable | Default |
|---|---|
| `DB_URL` | `jdbc:postgresql://localhost:5432/xp-bootcamp-desf5` |
| `DB_USERNAME` | `desf5` |
| `DB_PASSWORD` | `desf5` |

Flyway migrations go in `src/main/resources/db/migrations/` and run automatically on startup. Migration naming convention: `V1.0.0___DESCRIPTION.sql`.

## Docker

`docker-compose.yml` starts PostgreSQL 17 and the application together on `desf5-network`. The `Dockerfile` is a multi-stage build (builder: OpenJDK 25, runtime: UBI9 OpenJDK 25, non-root user 185).

## Security

SmallRye JWT is configured for authentication. The `keycloak/` directory contains Keycloak realm configuration for local development.
