# GitHub Copilot Instructions for BeautyStore (Java + Spring Boot)

These instructions are optimized for Copilot **code suggestions** and **PR/code reviews** in this repository.

## 1) Architecture and boundaries (mandatory)
- Follow strict layered architecture:
  - `presentation.api` → web layer only (controllers, request/response DTOs, validation, status mapping).
  - `service` → use-case orchestration, business rules, transaction boundaries.
  - `domain.model` / `domain.port` → business concepts and interfaces, framework-agnostic.
  - `dataaccess` → JPA entities, Spring Data repositories, adapter implementations.
  - `infrastructure` → external providers (Meta WhatsApp, SMTP, Google Reviews) behind domain ports.
- Do not bypass layers:
  - Controllers must not access JPA repositories/entities directly.
  - Services should depend on domain ports, not infrastructure implementations.
  - Infrastructure must not contain core business rules.
- Preserve pluggable provider design (strategy pattern): swapping provider should require configuration change, not service logic rewrite.

## 2) Multi-tenant rules (mandatory)
- Every tenant-scoped business operation must be tenant-filtered.
- Use tenant context (`X-Tenant-Id` / `TenantContext`) consistently.
- Reject cross-tenant access; never trust client payload tenant over authenticated tenant.
- For new entities, include tenant ownership (`tenant_id`) and tenant-safe unique constraints.

## 3) Security rules (mandatory)
- Keep stateless JWT authentication.
- Enforce RBAC with clear role checks (`ADMIN`, `STAFF`) at API/service boundaries.
- Never log secrets, tokens, raw passwords, or provider credentials.
- Store passwords as hashes only (`PasswordEncoder`), never plaintext.
- Validate all externally provided input with Bean Validation.

## 4) API design standards
- Use `/api/v1/...` route versioning.
- Keep controller DTOs explicit; do not expose JPA entities in API responses.
- Return meaningful HTTP status codes:
  - `200` success reads
  - `201` create
  - `400` validation/domain precondition errors
  - `401` auth failure
  - `403` authorization / tenant mismatch
  - `404` resource not found
- Add/extend centralized exception handling (`@RestControllerAdvice`) instead of ad-hoc error responses.

## 5) Spring Data JPA + MySQL portability
- Prefer Spring Data JPA abstractions and avoid database-specific SQL unless unavoidable.
- Keep DB vendor configurable from properties/env.
- Define indexes/constraints for tenant + business keys.
- Avoid N+1 query patterns; use fetch strategies/query methods intentionally.

## 6) Code quality expectations
- Java 21 compatible.
- Prefer constructor injection; avoid field injection.
- Keep classes focused and small; extract mappers/helpers when logic grows.
- Use immutable DTOs/records where practical.
- Add JavaDoc/comments only where intent is non-obvious.
- Do not add try/catch around imports (project rule).

## 7) Testing requirements for Copilot suggestions
When proposing changes, also propose tests:
- Unit tests for service-layer business rules.
- MVC/integration tests for security, tenant enforcement, and API contracts.
- Cover positive + negative cases (auth failure, tenant mismatch, validation errors).
- Use H2 test config only for tests; production remains MySQL-configured.

## 8) Feature-specific guidance for this product
- Booking/scheduling features must enforce conflict-safe slot logic.
- CRM and offers modules must remain tenant-isolated.
- Notification/review integrations must use provider interfaces (`NotificationProviderPort`, `ReviewsProviderPort`) and remain replaceable.
- Guest booking is allowed (name + mobile/email) without forcing signup.

## 9) PR review checklist for Copilot
During code review, flag if any item fails:
1. Layer boundary violation.
2. Missing tenant scoping.
3. Missing/weak auth or RBAC enforcement.
4. Leaking entity internals in API.
5. Hard-coded provider choice in business logic.
6. Missing validation/error mapping.
7. Missing or insufficient tests for changed behavior.
8. Sensitive data exposure in logs/config.

## 10) Preferred change style
- Keep changes incremental and milestone-aligned.
- Update README/planning docs when behavior or milestone status materially changes.
- Preserve backwards compatibility for existing endpoints unless a breaking change is explicitly planned.
