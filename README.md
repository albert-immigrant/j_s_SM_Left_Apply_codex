# Left Apply Service

Spring Boot service that tracks left applications using a state machine inspired by the referenced BPMN flow at `C:\Users\banala\Documents\__AI_Coding\Cursor\_j_s_Left Apply\src\main\resources\processes\leave-approval.bpmn20 copy 3.xml`. It supports submission, cancellation, two-stage supervisor reviews, and persisting the resulting state in MySQL.

## Requirements

- Java 17+
- Maven
- MySQL (schema `left_apply`)

## Getting started

1. Create the database:

   ```sql
   CREATE DATABASE left_apply CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```

2. Update `src/main/resources/application.yml` with your MySQL credentials.
3. Build and run:

   ```bash
   mvn spring-boot:run
   ```

## Key endpoints

- `POST /api/leaves` – apply for a left; body must include `applicant`, `startAt`, `endAt`, and `reason`.
- `POST /api/leaves/{id}/cancel` – cancel an open request before approval.
- `POST /api/leaves/{id}/l1` – L1 audit action (`pass`, `return`, `reject`).
- `POST /api/leaves/{id}/l2` – L2 audit action (`pass`, `return`, `reject`).

## State machine

- States: `APPLIED`, `L1_PENDING`, `L2_PENDING`, `APPROVED`, `REJECTED`, `CANCELLED`, `RETURNED`.
- Events match supervisor actions + cancel.
- Transitions mirror the BPMN diagram, enforcing gate checks before reaching `APPROVED`.

## Next steps

1. Add authentication/authorization for users and supervisors.
2. Wire actual MySQL credentials and run migrations.
3. Extend the state machine persistence layer for long-lived instances if needed.
