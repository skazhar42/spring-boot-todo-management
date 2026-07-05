# Spring Boot Todo Management

A production-style React + Spring Boot Todo Management System built to learn Spring Boot from fundamentals to advanced enterprise concepts: Spring MVC and the servlet lifecycle, Spring Security, Data JPA, transactions, validation, AOP, events, scheduling, caching, testing, Docker, CI/CD, and observability (Actuator, Micrometer, Prometheus, Grafana).

The Todo domain is intentionally minimal — only two business APIs (create and list) — so the focus stays on Spring Boot internals, architecture, and idiomatic patterns rather than business logic. Authentication is session-based (Spring Session backed by Redis); authorization combines role-based rules (`USER` / `ADMIN`) with ownership-based rules (a user only sees their own todos; an admin sees all).

The project is being built phase by phase. **Phase 1** covers project scaffolding, session-based authentication, and role/ownership authorization.

## Stack

- **Backend**: Java 21, Spring Boot 3.4.x, Spring Security, Spring Data JPA, Spring Session (Redis), PostgreSQL, Maven
- **Frontend**: React, Vite
- **Infra**: Docker Compose (PostgreSQL + Redis for local development)

## Running locally

1. Start local infra:
   ```
   docker compose up -d
   ```
2. Run the backend (from `backend/`):
   ```
   ./mvnw spring-boot:run -Dspring-boot.run.profiles=local
   ```
   The API listens on `http://localhost:8080`. An admin account is seeded on first run from `app.admin.*` properties (see `application-local.yml`).
3. Run the frontend (from `frontend/`):
   ```
   npm install
   npm run dev
   ```
   The app is served on `http://localhost:5173`.

## Running backend tests

```
cd backend
./mvnw test
```

Integration tests spin up PostgreSQL and Redis via Testcontainers, so Docker must be running.
