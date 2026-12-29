# GamePortalApp architecture

These diagrams describe the current repository. The Angular frontend is mentioned
in the README but is not included in this repository; it is shown as a client
container. Google OAuth2 is not currently implemented.

## C4 — System context

![C4 system context](docs/images/C4_systemcontext.png)

## C4 — Container

![C4 containers](docs/images/C4_Containers.png)

## C4 — Backend components

![C4 backend components](docs/images/C4_backend_components.png)

## Short ADRs

### ADR-001: Expose application features through REST controllers

- **Status:** Accepted
- **Context:** The application separates HTTP endpoints from game, comment, and account use cases.
- **Decision:** Use Spring MVC controllers with JSON DTOs, backed by application/domain services and repositories.
- **Consequences:** HTTP contracts remain separate from persistence entities. API contract tests and validation should be added as endpoints evolve.

### ADR-002: Use PostgreSQL with Spring Data JPA

- **Status:** Accepted
- **Context:** Games, comments, accounts, and roles are relational data with entity relationships and repository-based access.
- **Decision:** Persist application data in PostgreSQL and use Spring Data JPA repositories.
- **Consequences:** JPA simplifies persistence and mapping. The current configuration uses `ddl-auto: update`; schema changes are not yet managed through versioned migrations.

### ADR-003: Use stateless JWT bearer authentication

- **Status:** Accepted
- **Context:** The API authenticates local credentials and subsequent requests carry a bearer token; the security chain is configured as stateless.
- **Decision:** Issue a signed JWT after local login and verify it in a request filter; use token roles for authorization.
- **Consequences:** The client must protect and send the token on protected requests. The current RSA key pair is generated at application startup, so a restart invalidates previously issued tokens. Google OAuth2 is not present in the current request flow.

### ADR-004: Import catalog data from MMOBomb on a schedule

- **Status:** Accepted
- **Context:** The local catalog needs game data from an external provider.
- **Decision:** Fetch basic records and details from MMOBomb, persist new games, and run the fetcher periodically when the scheduler is enabled.
- **Consequences:** Imported data depends on an external API and network availability; the local database allows application reads without fetching on every user request.

### ADR-005: Bootstrap the administrator from deployment configuration

- **Status:** Accepted
- **Context:** An administrator account is needed to use protected game-management operations.
- **Decision:** Create the initial admin account at application startup from configured credentials, hashing the password before persistence.
- **Consequences:** Credentials must be supplied through deployment secrets, not committed to source. Existing accounts are not overwritten on later starts.

## Current authorization note

`SecurityConfig` explicitly requires `ADMIN` for `GET /api/v1/admin/**`. The
admin `POST`, `PUT`, `PATCH`, and `DELETE` routes currently fall through to
`.anyRequest().authenticated()`, so they require authentication but are not
explicitly restricted to the `ADMIN` role by the shown route rules. The
transport is deployment-dependent; configure TLS at the application or
reverse-proxy boundary for non-local environments.
