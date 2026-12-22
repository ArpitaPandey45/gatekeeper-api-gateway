# gatekeeper-api-gateway
GateKeeper is a Java Spring Boot 3.4.1 API gateway enforcing API-key authentication and distributed rate limiting, backed by MySQL 8.4 for key persistence and Redis TTL counters. Exposes /api/keys and /api/proxy/ping (200/429) with a built-in index.html console at localhost:8080. 

# GateKeeper API Gateway

A Spring Boot API gateway and rate-limiting demo using **Java**, **Spring Boot 3.4.1**, **JPA/Hibernate**, **MySQL 8.4**, **Redis**, and a simple browser dashboard (`src/main/resources/static/index.html`).

## Features
- Generate API keys with a per-minute limit (`POST /api/keys?limit=5`)
- Validate `X-API-Key` against MySQL (`api_keys` table)
- Enforce per-minute rate limits with Redis (`429 Too Many Requests` when exceeded)
- Test UI at `http://localhost:8080/`

## Run Locally
1. Start MySQL 8.4 and Redis (e.g., via Docker).
2. Configure `src/main/resources/application.yml` (keep real passwords out of Git).
3. Run `GateKeeperApplication.java` from Eclipse.
4. Open `http://localhost:8080/`.
