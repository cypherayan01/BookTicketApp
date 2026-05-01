# BookTicketApp

A microservices-based ticket booking system built with Spring Boot, Kafka, and PostgreSQL — designed as a hands-on learning project for distributed systems patterns.

## Tech Stack

- **Java 21**, **Spring Boot 3.3**
- **Gradle 8.10** with Kotlin DSL
- **PostgreSQL 16** (database-per-service)
- **Apache Kafka** (KRaft mode, no Zookeeper)
- **Redis** (distributed locks + caching)
- **Flyway** for schema migrations
- **MapStruct** + **Lombok**
- **Testcontainers** for integration tests
- **OpenAPI / Swagger** for API docs

## Phase 0 — What's Implemented

This is the foundation. Right now you have:

- ✅ Multi-module Gradle project (root + `common-lib` + `show-service`)
- ✅ `show-service` with full CRUD for **Shows** and **Venues**
- ✅ Bean Validation + global exception handler
- ✅ Flyway migrations with seed data
- ✅ OpenAPI / Swagger UI
- ✅ Spring Boot Actuator (health, metrics, prometheus)
- ✅ Testcontainers integration test
- ✅ Docker Compose with Postgres, Kafka, Redis, Kafka UI

## Project Structure

```
BookTicketApp/
├── settings.gradle.kts       # declares all subprojects
├── build.gradle.kts          # shared config for all modules
├── gradlew, gradlew.bat      # Gradle wrapper scripts
├── gradle/wrapper/           # wrapper jar + properties
├── docker-compose.yml        # local infra
├── infra/postgres/init/      # per-service DB creation
├── common-lib/
│   └── build.gradle.kts      # plain library, no Spring Boot plugin
└── show-service/
    └── build.gradle.kts      # Spring Boot service
```

Future phases will add: `booking-service`, `payment-service`, `notification-service`, `api-gateway`, `eureka-server`.

## Running Locally

### 1. Start infrastructure

```bash
docker compose up -d
```

This starts:
- Postgres on `localhost:5432` (creates `show_db`, `booking_db`, `payment_db`, `notification_db`)
- Kafka on `localhost:9094` (external) / `kafka:9092` (internal)
- Kafka UI on `http://localhost:8080`
- Redis on `localhost:6379`

### 2. Build everything

```bash
./gradlew build -x test
```

(On Windows: `gradlew.bat build -x test`)

The wrapper auto-downloads Gradle 8.10.2 the first time.

### 3. Run show-service

```bash
./gradlew :show-service:bootRun
```

Service comes up on `http://localhost:8081`.

### 4. Try it out

| URL | What |
|---|---|
| `http://localhost:8081/swagger-ui.html` | Interactive API docs |
| `http://localhost:8081/api/v1/shows` | List seeded shows |
| `http://localhost:8081/api/v1/venues` | List seeded venues |
| `http://localhost:8081/actuator/health` | Health check |

### 5. Run tests

```bash
./gradlew test
```

Testcontainers will spin up a real Postgres for the integration test.

## Common Gradle commands

| Command | What it does |
|---|---|
| `./gradlew build` | Build everything |
| `./gradlew :show-service:bootRun` | Run a specific module |
| `./gradlew :show-service:test` | Test only show-service |
| `./gradlew clean` | Delete all build outputs |
| `./gradlew dependencies` | Show dependency tree |
| `./gradlew tasks` | List all available tasks |

## Roadmap

| Phase | Focus | Concept Learned |
|---|---|---|
| 0 ✅ | Foundation, show-service CRUD | Project structure, Flyway, Testcontainers |
| 1 | show-service polish | Validation, OpenAPI, pagination |
| 2 | booking-service + locking | JPA optimistic & pessimistic locks |
| 3 | Kafka integration | Event-driven architecture |
| 4 | payment-service | Idempotency, webhooks, HMAC |
| 5 | Saga pattern | Outbox, compensation |
| 6 | Redis | Distributed locks, caching |
| 7 | API Gateway + Eureka | Service discovery |
| 8 | Observability | Metrics, tracing, logging |
| 9 | Resilience | Circuit breakers, retries |
| 10 | Testing + CI/CD | Testcontainers, GitHub Actions |
