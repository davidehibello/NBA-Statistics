# NBA Statistics

A Spring Boot application for NBA player statistics, backed by PostgreSQL.

## Requirements

- Java 25
- PostgreSQL

## Configuration

The application connects by default to `jdbc:postgresql://localhost:5432/nba_stats`
as user `postgres`. Set `DB_URL` and `DB_USERNAME` to override those values, and
set `DB_PASSWORD` to the password for your PostgreSQL user.

## Run and test

```sh
export DB_PASSWORD='your-local-database-password'
./mvnw spring-boot:run
```

Run the test suite with:

```sh
./mvnw test
```
