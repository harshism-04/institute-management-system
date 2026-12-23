# Institute Management System

A production-oriented Institute Management REST API built using Java, Spring Boot and PostgreSQL.

The project aims to provide a secure, maintainable and scalable backend for managing institute operations, including students, teachers, academic structures, attendance, timetables and notifications.

## Tech Stack

- Java 21
- Spring Boot 4.x
- Maven
- Spring Data JPA
- Hibernate
- PostgreSQL
- Spring Security
- JWT Authentication
- JUnit 5 and Mockito
- Docker
- GitHub Actions

## Architecture

The application follows a modular monolithic architecture with layered separation of responsibilities.

- Controller Layer – REST endpoints and HTTP communication.
- Service Layer – Business logic and application rules.
- Repository Layer – Data access and persistence.
- Entity Layer – Database models.
- DTO Layer – API request and response models.
- Configuration Layer – Application and infrastructure configuration.

## Planned Modules

- [ ] Authentication and Authorization
- [ ] User Management
- [ ] Student Management
- [ ] Teacher Management
- [ ] Department and Course Management
- [ ] Enrollment Management
- [ ] Attendance Management
- [ ] Timetable Management
- [ ] Notice and Notification Management
- [ ] Document Management
- [ ] Dashboard and Reporting

## Engineering Practices

- Interface-based service abstractions where appropriate.
- SOLID principles and design patterns.
- DTO-based API communication.
- Centralized exception handling.
- Request validation.
- Transaction management.
- Database constraints and indexing.
- Unit and integration testing.
- Secure configuration and environment variables.
- API documentation.
- Docker-based deployment.
- Continuous integration.

## Getting Started

### Prerequisites

- JDK 21
- Maven
- PostgreSQL
- IntelliJ IDEA (recommended)

### Setup

1. Clone the repository.
2. Configure PostgreSQL.
3. Update the local database configuration.
4. Run the application using Maven or IntelliJ.

### Run

``` bash
./mvnw spring-boot:run
```

On Windows:

``` bash
mvnw.cmd spring-boot:run
```

## Project Status

Currently under active development. Modules and documentation will be updated as implementation progresses.

## License

To be decided.