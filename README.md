# TaskFlow

A task management application built with Spring Boot, Java, MySQL, and a simple HTML/CSS/JavaScript frontend.

## Requirements
- Java 25
- MySQL 8+
- Maven (or the included Maven Wrapper)

## Run locally
1. Create a MySQL database named `todo_kec_system` (or let the JDBC URL create it).
2. Set environment variables `DB_USERNAME` and `DB_PASSWORD` for your MySQL account.
3. From the project root, run `mvnw.cmd spring-boot:run` on Windows or `./mvnw spring-boot:run` on macOS/Linux.
4. Open http://localhost:8081/.

The database password is intentionally not stored in this repository.