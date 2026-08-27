# Product Service — Three-Tier Spring Boot Microservice

A runnable example of a three-tier microservice built with **Spring Boot 3**, **Spring MVC (REST)**, and **Spring Data JPA**, backed by an in-memory **H2** database (no external DB setup required).

## Architecture (three tiers)

```
┌───────────────────────────────────────────┐
│  1. Presentation / API layer               │
│     controller/  dto/  exception/          │
│     - ProductController (REST endpoints)   │
│     - ProductRequest / ProductResponse DTOs│
│     - GlobalExceptionHandler               │
└───────────────────┬─────────────────────────┘
                     │ calls
┌───────────────────▼─────────────────────────┐
│  2. Application / Domain layer               │
│     service/                                 │
│     - ProductService (interface / contract)  │
│     - ProductServiceImpl (business logic)    │
└───────────────────┬─────────────────────────┘
                     │ calls
┌───────────────────▼─────────────────────────┐
│  3. Data layer                               │
│     repository/  entity/                     │
│     - ProductRepository (Spring Data JPA)    │
│     - Product (JPA entity / table mapping)   │
└───────────────────┬─────────────────────────┘
                     │
                  H2 (in-memory)
```

Each layer only depends on the layer directly beneath it — the controller never touches the repository directly, and the repository knows nothing about HTTP.

## Project layout

```
product-service/
├── pom.xml
├── src/main/java/com/example/productservice/
│   ├── ProductServiceApplication.java     # main() entry point
│   ├── controller/
│   │   ├── ProductController.java         # REST API (presentation layer)
│   │   └── HomeController.java
│   ├── service/
│   │   ├── ProductService.java            # domain contract
│   │   └── impl/ProductServiceImpl.java   # business logic
│   ├── repository/
│   │   └── ProductRepository.java         # Spring Data JPA (data layer)
│   ├── entity/
│   │   └── Product.java                   # JPA entity
│   ├── dto/
│   │   ├── ProductRequest.java
│   │   ├── ProductResponse.java
│   │   └── ApiError.java
│   ├── exception/
│   │   ├── ResourceNotFoundException.java
│   │   ├── DuplicateResourceException.java
│   │   └── GlobalExceptionHandler.java
│   └── config/
│       └── WebConfig.java                 # CORS
├── src/main/resources/
│   ├── application.yml
│   └── data.sql                           # seed data
└── src/test/java/...ProductControllerIntegrationTest.java
```

## Prerequisites

- Java 17+
- Maven 3.8+ (or use the included `mvnw` wrapper if you add one — plain `mvn` works fine too)

## Run it

```bash
cd product-service
mvn spring-boot:run
```

Or build a jar and run it:

```bash
mvn clean package
java -jar target/product-service.jar
```

The app starts on **http://localhost:8080**. Five sample products are seeded automatically on startup (see `data.sql`).

- H2 console: http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:productdb`
  - User: `sa`, Password: *(blank)*
- Health check: http://localhost:8080/actuator/health

## API Reference

Base path: `/api/v1/products`

| Method | Path                          | Description                                   |
|--------|-------------------------------|------------------------------------------------|
| POST   | `/api/v1/products`            | Create a product                                |
| GET    | `/api/v1/products`             | List all products                               |
| GET    | `/api/v1/products?name=x`      | Search by name (partial, case-insensitive)      |
| GET    | `/api/v1/products?category=x`  | Filter by category                              |
| GET    | `/api/v1/products?minPrice=&maxPrice=` | Filter by price range                   |
| GET    | `/api/v1/products/{id}`        | Get a single product                            |
| PUT    | `/api/v1/products/{id}`        | Update a product                                |
| PATCH  | `/api/v1/products/{id}/stock`  | Adjust stock quantity (`{"delta": -5}`)         |
| DELETE | `/api/v1/products/{id}`        | Delete a product                                |

### Example requests

Create a product:
```bash
curl -X POST http://localhost:8080/api/v1/products \
  -H "Content-Type: application/json" \
  -d '{
        "name": "USB-C Charger",
        "description": "65W GaN fast charger",
        "price": 34.99,
        "quantity": 100,
        "category": "Electronics"
      }'
```

List all products:
```bash
curl http://localhost:8080/api/v1/products
```

Get one product:
```bash
curl http://localhost:8080/api/v1/products/1
```

Update a product:
```bash
curl -X PUT http://localhost:8080/api/v1/products/1 \
  -H "Content-Type: application/json" \
  -d '{
        "name": "Wireless Mouse Pro",
        "description": "Ergonomic 2.4GHz wireless mouse with USB receiver",
        "price": 22.99,
        "quantity": 140,
        "category": "Electronics"
      }'
```

Adjust stock (e.g. after an order is placed):
```bash
curl -X PATCH http://localhost:8080/api/v1/products/1/stock \
  -H "Content-Type: application/json" \
  -d '{"delta": -3}'
```

Delete a product:
```bash
curl -X DELETE http://localhost:8080/api/v1/products/1
```

### Error format

All errors are returned as JSON:
```json
{
  "timestamp": "2026-08-26T10:15:30",
  "status": 404,
  "error": "Not Found",
  "message": "Product not found with id 42",
  "path": "/api/v1/products/42",
  "details": null
}
```

## Run tests

```bash
mvn test
```

## Notes / extending this project

- **Swap H2 for a real database**: change the `spring.datasource.*` properties in `application.yml` to point at PostgreSQL/MySQL and add the corresponding driver dependency to `pom.xml`. `ddl-auto: update` will keep the schema in sync during development (use Flyway/Liquibase for production).
- **Add an Order service**: follow the exact same three-tier pattern (`entity.Order`, `repository.OrderRepository`, `service.OrderService`/`OrderServiceImpl`, `controller.OrderController`), and have the Order service call the Product service over REST (via `RestClient`/`WebClient`) to check stock and adjust it via the `PATCH /stock` endpoint already exposed here — a natural next step toward a true microservices setup.
- **Containerize**: add a `Dockerfile` (`FROM eclipse-temurin:17-jre`, `COPY target/product-service.jar app.jar`, `ENTRYPOINT ["java","-jar","/app.jar"]`) to deploy this as a container.
