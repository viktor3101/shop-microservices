# Shop Microservices

A learning project for building a microservice backend with **Kotlin** and **Spring Boot**.
It starts as a small online shop: a Backend-for-Frontend (BFF) serves a simple web page and
talks to a product service, which stores its data in PostgreSQL.

## Architecture

```mermaid
flowchart LR
    Browser -->|HTTP :8080| BFF
    BFF -->|REST :8081| PS[product-service]
    PS -->|JDBC :5432| DB[(PostgreSQL)]
```

- **BFF (Backend for Frontend)** serves the web page and exposes `/api/...` endpoints for it.
  It calls the other services and has no database of its own.
- **product-service** owns all product data. It is the only service that talks to the products database.
- **PostgreSQL** runs in Docker.

Each service is a separate Spring Boot application with its own port, and they communicate only over HTTP.

## Tech stack

- Kotlin, Java 25
- Spring Boot 4 (Web MVC, Data JPA, RestClient)
- PostgreSQL 17
- Docker / Docker Compose
- Gradle (Kotlin DSL)

## Services

| Service           | Port | Description                                    |
|-------------------|------|------------------------------------------------|
| `bff`             | 8080 | Web page and API for the frontend              |
| `product-service` | 8081 | Product REST API (controller → service → repository) |
| `product-db`      | 5432 | PostgreSQL database for product-service        |

## API

### product-service (`localhost:8081`)

| Method | Endpoint                        | Description                    |
|--------|---------------------------------|--------------------------------|
| GET    | `/products`                     | List all products              |
| GET    | `/products?category={category}` | Filter by category (case-insensitive) |
| GET    | `/products/{id}`                | Get one product (404 if not found) |
| POST   | `/products`                     | Create a product (201 Created) |

### BFF (`localhost:8080`)

| Method | Endpoint        | Description                                 |
|--------|-----------------|---------------------------------------------|
| GET    | `/`             | Shop web page                               |
| GET    | `/api/products` | List products (proxied to product-service)  |
| POST   | `/api/products` | Create a product (proxied to product-service) |

Example request body for creating a product:

```json
{
  "name": "Salmon steak",
  "price": 9.0,
  "category": "food"
}
```

## Running locally

### Prerequisites

- JDK 25
- Docker Desktop

### 1. Start the database

From the project root:

```bash
docker compose up -d
```

### 2. Start the services

Start `product-service` first, then `bff`, either from IntelliJ or from the terminal:

```bash
cd product-service
./gradlew bootRun
```

```bash
cd bff
./gradlew bootRun
```

### 3. Open the shop

Go to [http://localhost:8080](http://localhost:8080).

> **Note (Windows):** if product-service fails with
> `invalid value for parameter "TimeZone": "Europe/Kiev"`, run it with the VM option
> `-Duser.timezone=UTC`. Some Windows systems still report an old timezone name that
> PostgreSQL no longer accepts.

## Project structure

```
shop/
├── compose.yaml          # PostgreSQL (more services later)
├── bff/
│   └── src/main/
│       ├── kotlin/.../bff/
│       │   ├── client/       # HTTP clients for other services
│       │   ├── controller/   # /api endpoints for the page
│       │   └── model/        # DTOs matching other services' JSON
│       └── resources/static/ # index.html
└── product-service/
    ├── requests.http     # manual API tests (IntelliJ HTTP client)
    └── src/main/kotlin/.../productservice/
        ├── controller/   # HTTP layer
        ├── service/      # business logic
        ├── repository/   # Spring Data JPA
        ├── model/        # JPA entity
        └── dto/          # request objects
```

## Roadmap

- [ ] Input validation in product-service
- [ ] Update and delete products (PUT / DELETE)
- [ ] Order service
- [ ] Notification service with Kafka
- [ ] Run all services in Docker Compose
- [ ] API gateway
- [ ] Tests (JUnit, MockK)