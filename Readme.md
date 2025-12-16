# Interview Scheduling System

## Overview
This project is a Spring Boot based interview scheduling system that allows candidates to view available interview slots, book a slot, and reschedule interviews. The system is designed with clean architecture principles and includes pagination, exception handling, UI integration, and testing.

## Tech Stack
- Java 17
- Spring Boot
- MySQL
- Spring Data JPA
- Hibernate
- JUnit 5
- HTML, CSS, JavaScript (Basic UI)

## Features
- Generate interview slots for the next two weeks
- View available interview slots
- Book interview slots with concurrency handling
- Update (reschedule) booked slots
- Cursor-based pagination for slot listing
- Global exception handling
- Basic UI with debouncing to prevent duplicate requests
- JUnit test cases for service layer
- Clean architecture and separation of concerns

## API Endpoints
- `POST /api/slots/generate` – Generate slots
- `GET /api/slots` – List all slots
- `GET /api/slots/cursor` – Cursor-based pagination
- `POST /api/slots/book/{slotId}` – Book a slot
- `PUT /api/slots/update` – Update booked slot

## How to Run
1. Install MySQL and create database `interview_scheduler`
2. Update database credentials in `application.properties`
3. Run the Spring Boot application
4. Access UI at: `http://localhost:8080/index.html`

## Testing
- Run `SlotServiceTest` for service-level testing
- Tests use transactional rollback to maintain isolation

## Screenshots
Screenshots of API testing, UI, and JUnit tests are available in the `/screenshots` folder.
