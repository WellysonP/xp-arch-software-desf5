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

This is a Quarkus 3.34.1 microservice using **Hexagonal Architecture (Ports & Adapters)**. Each domain module under `src/main/java/br/com/wellyson/` follows this structure:

```
<module>/
├── domain/
│   ├── models/       # Pure domain entities (no framework annotations)
│   ├── enums/
│   └── services/
├── application/
│   ├── dtos/         # Input/output DTOs
│   ├── ports/
│   │   ├── in/       # Use case interfaces (input ports)
│   │   └── out/      # Repository/external service interfaces (output ports)
│   └── usecases/     # Business logic implementing input ports
├── adapters/
│   ├── in/           # REST controllers (Quarkus REST)
│   └── out/
│       ├── persistence/   # Panache repositories implementing output ports
│       └── restclient/    # External REST clients
└── mappers/          # MapStruct mappers between domain models and DTOs
```

Current modules: `clients/`, `orders/` (placeholder), `products/` (placeholder).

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

Flyway migrations go in `src/main/resources/db/migration/`.

## Notes

- MapStruct annotation processing is configured in `build.gradle` — mappers are generated at compile time.
- Domain entities use constructor-based validation with Portuguese error messages (see `Client.java`).
