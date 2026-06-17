# Piggy Bank API

[![Java](https://img.shields.io/badge/Java-25-%23ED8B00?logo=openjdk)](https://openjdk.org/projects/jdk/25/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.6-%236DB33F?logo=springboot)](https://spring.io/projects/spring-boot)
[![Gradle](https://img.shields.io/badge/Gradle-8.x-%2302303A?logo=gradle)](https://gradle.org/)
[![Checkstyle](https://img.shields.io/badge/Checkstyle-Google%20Style-brightgreen)](https://checkstyle.sourceforge.io/)
[![License](https://img.shields.io/badge/License-Apache%202.0-blue)](https://www.apache.org/licenses/LICENSE-2.0)

> RESTful API for managing financial transactions with real-time sliding window statistics.
>
> This project is an implementation of the [Itaú Unibanco Programming Challenge](https://github.com/rafaellins-itau/desafio-itau-vaga-99-junior).

## Technology Stack

| Category         | Technology                        | Version       |
| ---------------- | --------------------------------- | ------------- |
| Language         | Java (OpenJDK)                    | 25.0.2        |
| Framework        | Spring Boot                       | 4.0.6         |
| Build Tool       | Gradle                            | 8.x+          |
| Validation       | Jakarta Bean Validation           | —             |
| API Docs         | SpringDoc OpenAPI                 | 2.8.6         |
| Static Analysis  | Checkstyle (Google Java Style)    | 10.21.0       |
| Testing          | JUnit Platform + Spring Boot Test | —             |
| Containerization | Docker (eclipse-temurin)          | 25-jre/25-jdk |

## Architecture

A layered REST API with in-memory storage — no database.

```mermaid
graph TD
    Client["Client"]

    subgraph Controller["Controller Layer"]
        TC["TransacaoController<br/>POST /transacao<br/>DELETE /transacao"]
        EC["EstatisticaController<br/>GET /estatistica"]
    end

    subgraph Service["Service Layer"]
        Srv["TransacaoService"]
    end

    subgraph Models["Models"]
        T["Transacao DTO<br/>(valor, dataHora)"]
        E["Estatistica DTO<br/>(count, sum, avg, min, max)"]
    end

    subgraph Error["Error Handling"]
        GEH["GlobalExceptionHandler<br/>400 / 422 / 500"]
    end

    Client -->|POST /transacao| TC
    Client -->|DELETE /transacao| TC
    Client -->|GET /estatistica| EC
    TC -->|"@Valid"| Srv
    EC --> Srv
    Srv -->|reads/writes| T
    Srv -->|computes N-second window| E
    TC -.->|validation error| GEH
    EC -.->|unexpected error| GEH
```

### Endpoints

| Method   | Path           | Description                                 | Status        |
| -------- | -------------- | ------------------------------------------- | ------------- |
| `POST`   | `/transacao`   | Create a new transaction                    | `201 Created` |
| `DELETE` | `/transacao`   | Clear all transactions                      | `200 OK`      |
| `GET`    | `/estatistica` | Get rolling statistics (default 60s window) | `200 OK`      |

### API Documentation

Swagger UI is available at http://localhost:8080/swagger-ui.html when the application is running.

## Getting Started

### Prerequisites

- **JDK 25** (or Docker as alternative)
- **Gradle** (bundled via `gradlew`)

### Run with Gradle

```bash
./gradlew bootRun
```

### Run with Docker

```bash
docker compose up --build
```

The API starts at `http://localhost:8080`.

### Build & Test

```bash
./gradlew build              # build + checkstyle + test
./gradlew test               # run tests only
./gradlew checkstyleMain     # run checkstyle only
```

## Key Features

- **Transaction Management** — Create and clear financial transactions via REST
- **Configurable Rolling Statistics** — On-the-fly computation of count, sum, average, min, max using `DoubleSummaryStatistics` over a configurable time window (default 60s)
- **Declarative Validation** — Jakarta Bean Validation (`@NotNull`, `@DecimalMin`, `@PastOrPresent`) on `Transacao` fields
- **Standardized Error Responses** — RFC 7807 `ProblemDetail` for validation (422), bad request (400), and server errors (500)
- **Externalized Configuration** — Statistics window adjustable via `app.estatistica.window-seconds`
- **In-Memory Ephemeral Storage** — No database; data persists only during runtime
- **API Documentation** — Swagger UI via SpringDoc OpenAPI 2.8.6
- **Hot Reload** — Spring DevTools with automatic restart and LiveReload

## Development Workflow

The project follows a straightforward workflow on the `main` branch:

1. **Code** — Write features following Google Java Style
2. **Verify** — `./gradlew check` runs Checkstyle + tests
3. **Run** — `./gradlew bootRun` with DevTools for hot reload
4. **Test** — Manual testing via `foo.http` (IntelliJ HTTP client) or `curl`

### Validation Rules

Transactions are validated at the controller level via `@Valid`:

| Field        | Rule                      | Error Code |
| ------------ | ------------------------- | ---------- |
| `valor`      | Must not be `null`        | `422`      |
| `valor`      | Must be ≥ 0.00            | `422`      |
| `dataHora`   | Must not be `null`        | `422`      |
| `dataHora`   | Must not be in the future | `422`      |
| Request body | Must be readable JSON     | `400`      |

## Configuration

The statistics window is configurable via `application.properties` or an environment variable:

| Property                         | Default | Description                                     |
| -------------------------------- | ------- | ----------------------------------------------- |
| `app.estatistica.window-seconds` | `60`    | Time window (in seconds) for rolling statistics |

```bash
# Override via environment variable
export APP_ESTATISTICA_WINDOW_SECONDS=120
./gradlew bootRun
```

## Coding Standards

This project enforces **Google Java Style** via Checkstyle (severity: warning).

Run Checkstyle:
```bash
./gradlew checkstyleMain
./gradlew checkstyleTest
```

## Testing

```bash
./gradlew test
```

Test output uses the **mocha** theme via the `test-logger` plugin.

## Contributing

1. Ensure your code passes Checkstyle (`./gradlew check`)
2. Add tests following the existing patterns:
   - Pure unit tests for service logic (`TransacaoServiceTest`)
   - MockMvc tests for controller behavior (`TransacaoControllerTest`)
3. Match the code exemplars: constructor injection, SLF4J logging, Swagger annotations, `ProblemDetail` error responses
4. Use `foo.http` for manual endpoint testing during development

## License

This project is built on Spring Boot, which is licensed under Apache 2.0. A formal license file should be added for project-specific terms.

---

### Quick Reference

```bash
# Start the server
./gradlew bootRun
# or
docker compose up --build

# Test an endpoint (via foo.http or curl)
curl -X POST http://localhost:8080/transacao \
  -H "Content-Type: application/json" \
  -d '{"valor": 100.50, "dataHora": "2026-06-09T12:00:00-03:00"}'

curl http://localhost:8080/estatistica

curl -X DELETE http://localhost:8080/transacao

# View API docs
open http://localhost:8080/swagger-ui.html
```
