# AgroFlow Platform

## Overview

AgroFlow Platform is a RESTful API that manages water availability in supply stations for Netafim. It allows clients to query water stations and register supply orders, keeping the business rules and data consistent.

## Authorship

- Private repository: `https://github.com/Bynickram02/eb7800u202415551`

## Author

- Nickolas Ramirez (u202415551)

## Tech Stack

- Java 27
- Spring Boot 4.2.0
- Spring Data JPA
- MySQL (schema `agroflow_irrigation_os`)
- Lombok
- springdoc OpenAPI

## Run

1. Start MySQL. The schema is created automatically.
2. Set `DATABASE_USER` and `DATABASE_PASSWORD` if they differ from `root` / `123456789`.
3. Run `mvn spring-boot:run`.



Swagger UI: `http://localhost:8080/swagger-ui/index.html`



en el terminal:

`./mvnw spring-boot:run`
or
`mvn spring-boot:run`
## Endpoints

- `GET /api/v1/water-stations`
- `POST /api/v1/supply-orders`

Error messages support English and Spanish through the `Accept-Language` header.

