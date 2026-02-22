# Beautystore

Multi-tenant salon platform built with Spring Boot (backend) and React (frontend).

## Confirmed architecture decisions

- Multi-salon capable from day one (`tenant_id` on core entities).
- Backend uses **Spring Boot + Spring Data JPA**.
- MVP database is **MySQL** via configuration (`application.yml`), so the DB vendor can be changed with datasource properties.
- JWT + RBAC for authenticated admin/staff flows implemented for secured write APIs.
- Guest booking supported with name + mobile/email (implementation pending).
- External integrations are pluggable using strategy-style abstractions:
  - WhatsApp provider (Meta Cloud API default)
  - Email provider (SMTP default)
  - Reviews provider (Google default)

## Backend architecture (layered)

The backend now follows clear layer boundaries:

- **Presentation/Web API**: REST controllers and request/response contracts (`presentation.api`).
- **Service layer**: application orchestration and use-case logic (`service`).
- **Domain layer**: business models + ports/interfaces (`domain.model`, `domain.port`).
- **Data access layer**: JPA entities, Spring Data repositories, and adapters implementing domain ports (`dataaccess`).
- **Infrastructure layer**: external provider implementations (Meta WhatsApp, SMTP, Google Reviews) (`infrastructure`).

## Current backend bootstrap

`backend/` includes:

- Spring Boot application starter.
- Layered Service Offering flow end-to-end:
  - `POST /api/v1/service-offerings`
  - `GET /api/v1/service-offerings`
- Reviews API endpoint:
  - `GET /api/v1/reviews?placeId=...`
- Provider abstractions and default implementations selected by configuration.

## Run backend

```bash
cd backend
mvn spring-boot:run
```

## Test backend

```bash
cd backend
mvn test
```

## Next implementation slices

1. Staff schedules/availability APIs.
2. Booking conflict-safe slot reservation and guest booking APIs.
3. CRM + products + offers modules.
4. React frontend for customer and admin flows.



## Copilot review workflow

For every backend change PR:

1. Open the PR on GitHub.
2. Request **GitHub Copilot review** from the reviewers panel.
3. Address Copilot comments (or reply with rationale when not applying).
4. Ensure `.github/copilot-instructions.md` rules are satisfied before merge.

A PR template checklist is included at `.github/pull_request_template.md` to standardize this process.

## Product planning artifacts

- Baseline marker for current handoff state: `BASELINE.md`
- Competitor benchmark and feature parity checklist: `COMPETITOR_ANALYSIS.md`
- Implementation backlog mapped to benchmark items: `IMPLEMENTATION_BACKLOG.md`


## Delivery status snapshot

- ✅ Architecture baseline created for layered Spring Boot backend (`presentation`, `service`, `domain`, `dataaccess`, `infrastructure`).
- ✅ Fresha-inspired benchmark and milestone backlog documented.
- ✅ M1 foundation started: tenant header resolution and JWT login/RBAC protection for write endpoints.
- 🔜 Next code milestone: staff schedules and booking APIs on top of tenant-aware auth foundation.
