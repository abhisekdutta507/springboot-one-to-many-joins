# Store

A small Spring Boot REST API for managing users and their addresses.

## Tech stack

- Java 27 and Spring Boot
- Spring Data JPA with MySQL
- Flyway for database migrations
- MapStruct for entity-to-DTO mapping
- Lombok

## Endpoints

| Method | Path | Description |
| ------ | ---- | ----------- |
| GET | `/api/v1/users` | List all users |
| GET | `/api/v1/users/{id}` | Get a user by id |
| GET | `/api/v1/addresses` | List all addresses |
| GET | `/api/v1/addresses/{id}` | Get an address by id |

## API documentation

A Postman collection is available at [`docs/store-api.postman_collection.json`](docs/store-api.postman_collection.json) - import it into Postman to try the endpoints.

## Running locally

1. Set your MySQL credentials in `src/main/resources/application.yaml`.
2. Start the app:

   ```bash
   ./mvnw spring-boot:run
   ```

The app runs on port `3001`. Flyway creates the schema and tables on startup.