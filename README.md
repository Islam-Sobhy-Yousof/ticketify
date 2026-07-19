# Ticketify

An event ticketing platform where users can browse and purchase tickets, organizers can create and manage events, and staff can validate tickets at the door via QR code scanning. Secured with Keycloak and built with a role-based access model across three distinct user types.

## Overview

Organizers create events and control their visibility by publishing or archiving them. Users browse published events and purchase tickets, each of which is issued with a unique QR code. At the event, staff scan attendee QR codes through the frontend to validate entry. Authentication and authorization are handled by Keycloak, with roles determining what each type of user can see and do.

## Roles

- **User** — browses published events, purchases tickets, and receives a QR code for each ticket
- **Organizer** — creates events and controls their state (published or archived)
- **Staff** — scans and validates QR codes at the event

## Features

- Event creation and lifecycle management (published / archived) for organizers
- Ticket purchasing for users, restricted to published events
- Unique QR code generation per ticket
- QR code scanning and validation for staff
- Role-based access control enforced through Keycloak-issued JWTs
- React frontend for browsing events, purchasing tickets, and scanning QR codes

## Tech Stack

- **Backend**: Java, Spring Boot
- **Security**: Spring Security, OAuth2 Resource Server, Keycloak (JWT)
- **Persistence**: Spring Data JPA, PostgreSQL
- **Object Mapping**: MapStruct
- **QR Code Generation**: ZXing
- **Frontend**: React
- **Build**: Maven
- **Containerization**: Docker Compose

## Architecture

The backend exposes a REST API under `/api/v1`, secured as an OAuth2 resource server validating JWTs issued by Keycloak. Keycloak manages user identity and role assignment, with the API enforcing access rules based on the roles present in each token. The React frontend consumes this API, handling event browsing, ticket purchasing, QR code display, and QR code scanning for staff.

## Local Development

Infrastructure is defined in Docker Compose:

- **PostgreSQL** — application database, available on port `5444`
- **Adminer** — database management UI, available at `http://localhost:8888`
- **Keycloak** — identity and access management, available at `http://localhost:9090`

Start the infrastructure:

```
docker-compose up -d
```

On first run, configure a Keycloak realm named `ticketify` with the appropriate client and roles (`user`, `organizer`, `staff`), matching the issuer URI configured in the application.

Then run the backend:

```
./mvnw spring-boot:run
```

## Configuration

Key configuration lives in `application.properties`:

- Database connection to PostgreSQL on port `5444`
- API base path set to `/api/v1`
- Keycloak issuer URI pointing to the `ticketify` realm
- QR code dimensions configurable via `app.event.qr-code.width` and `app.event.qr-code.height`
