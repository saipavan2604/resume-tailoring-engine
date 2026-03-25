# resume-tailoring-engine

Multi-module resume tailoring engine with Spring Boot, OAuth2 and Angular frontend.

## Modules
- `common` : shared DTOs and utilities.
- `auth-service` : OAuth2 authorization server.
- `profile-service` : Student profile CRUD & resume metadata.
- `jd-service` : Job description ingestion and parsing.
- `match-service` : Match scoring and keyword analysis.
- `generate-service` : Resume variant generation (DOCX/PDF).
- `core-service` : Orchestration and minimal health API.
- `api-gateway` : Spring Cloud Gateway as entry point.
- `web-frontend` : Angular UI placeholder.

## How to run
1. Build the full workspace from root:
   ```bash
   mvn -pl ,core-service,auth-service,profile-service,jd-service,match-service,generate-service,api-gateway -am spring-boot:run
   ```
2. Start each service individually from its folder when needed.

## System design
See `/docs/system-design.md` for detailed architecture, DB schema, API contract, and implementation plan.

