# GameHub – Game Portal Application

A web application for browsing and managing video game information. The project provides a REST API backend and a frontend interface for accessing game data, managing user accounts, and interacting with the gaming community.

The application is developed as a personal project to practice backend development with Java and Spring Boot, REST API design, authentication, database management, and frontend integration.

## Screenshots

### Frontend

<!-- Add screenshots of the frontend application here -->

| Game List | Game Details |
|---|---|
| ![Game List](docs/images/frontend-game-list.png) | ![Game Details](docs/images/frontend-game-details.png) |

| Login | User Comments |
|---|---|
| ![Login](docs/images/frontend-login.png) | ![Comments](docs/images/frontend-comments.png) |

### Backend

<!-- Add screenshots showing backend functionality -->

| Swagger UI – API Documentation | Example API Response |
|---|---|
| ![Swagger UI](docs/images/backend-swagger.png) | ![API Response](docs/images/backend-api-response.png) |

## Features

### Game Management
- Retrieve and display video game information.
- Import game data from the external [MMOBomb API](https://www.mmobomb.com/api1/games).
- Store game information in a local PostgreSQL database.
- Automatically synchronize game data using a scheduled task (every 24 hours).
- Store additional information such as game descriptions, publishers, and system requirements.

### User Management and Security
- User registration and authentication.
- JWT-based authentication.
- Role-based authorization using Spring Security.
- Separate USER and ADMIN roles.
- Protected REST API endpoints.

### Community Features
- Add comments to games.
- Retrieve comments associated with games.

### Administration
- Dedicated administrative REST API endpoints.
- Access to administrative functionality restricted by user roles.

## Technology Stack

### Backend
- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- JWT (JSON Web Token)
- PostgreSQL
- MapStruct
- Lombok
- Springdoc OpenAPI / Swagger

### Frontend
- Angular 19

### Tools and Environment
- Maven
- Docker
- Docker Compose
- Git / GitHub

## Architecture

The application follows a client-server architecture:

- **Frontend** – provides the user interface and communicates with the backend through REST API endpoints.
- **Backend** – handles business logic, authentication, authorization, game data management, and external API integration.
- **Database** – stores application data in PostgreSQL.
- **External API** – provides video game data imported and synchronized by the backend.

<!-- Optional: Add an application architecture diagram -->
<!-- ![Application Architecture](docs/images/application-architecture.png) -->

## Getting Started

### Prerequisites

- Java 17
- Maven
- PostgreSQL
- Docker and Docker Compose (optional)

### Configuration

Before running the backend, configure the required application properties, including:

- PostgreSQL connection details
- JWT configuration
- External API settings

Please check application.yml to add necessary environment variables. 

### Running the Backend

```bash
git clone https://github.com/AdamRopiak/GamePortalApp.git
cd GamePortalApp
```

```bash
mvn clean install
mvn spring-boot:run
```
### Database
Database is running on docker, please check docker-compose.yml and application.yml to check database connection.

### API Documentation

The backend uses Springdoc OpenAPI to provide interactive API documentation.

http://localhost:8080/swagger-ui/index.html#/

## Tests

The project includes unit tests for selected application components.

### Domain
- comments module - testing adding and selecting comments
- game module - testing saving, deleting, updatig and selecting games entries
- userloginandregister module - testing user registration 

### Infrastructure
- gamefetcher module - testing saving fetched games from external apli

## Planned Features / Roadmap

The application is continuously being developed. The following list contains planned improvements and features.

### Planned
- [ ] Game likes / favourites.
- [ ] Extend game search and filtering capabilities.
- [ ] Improve game recommendations.
- [ ] Expand automated test coverage.
- [ ] Add integration tests.
- [ ] Improve frontend functionality and user experience.

### Completed
- [x] REST API backend.
- [x] User registration and authentication.
- [x] JWT-based security.
- [x] Role-based authorization (USER / ADMIN).
- [x] Integration with the external MMOBomb API.
- [x] Scheduled game data synchronization.
- [x] PostgreSQL database integration.
- [x] Game commenting functionality.
- [x] Administrative endpoints.

## Project Status

The project is under active development. New features, improvements, and tests are being added incrementally.

## Author

**Adam Ropiak**

- GitHub: [github.com/AdamRopiak](https://github.com/AdamRopiak)