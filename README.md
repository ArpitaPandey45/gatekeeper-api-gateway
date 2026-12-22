# gatekeeper-api-gateway
GateKeeper is a Java Spring Boot 3.4.1 API gateway enforcing API-key authentication and distributed rate limiting, backed by MySQL 8.4 for key persistence and Redis TTL counters. Exposes /api/keys and /api/proxy/ping (200/429) with a built-in index.html console at localhost:8080. 
