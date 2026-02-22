# BeautyStore Implementation Backlog (Mapped to Competitor Benchmark)

## Milestone M1 — Tenant + Auth Foundation

### Backend
- [ ] Add tenant resolution filter/interceptor (from `X-Tenant-Id`, extensible to subdomain/JWT).
- [ ] Add JWT auth and role model (`ADMIN`, `STAFF`, optional `CUSTOMER`).
- [ ] Add centralized exception model + API error contract.
- [ ] Enforce tenant scoping in all repositories/services.

### Frontend
- [ ] Bootstrap React app shell (public + admin app sections).
- [ ] Add auth screens for admin/staff.

## Milestone M2 — Booking Core (Competitive must-have)

### Domain/Data model
- [ ] Staff profile
- [ ] Staff working hours
- [ ] Staff day-off/holiday exceptions
- [ ] Appointment entity
- [ ] Service-to-staff assignment

### Backend APIs
- [ ] Staff CRUD
- [ ] Availability query API
- [ ] Guest booking API (name + phone/email)
- [ ] Booking confirmation/cancellation endpoints

### Rules
- [ ] Prevent overlapping appointments per staff.
- [ ] Validate service duration against slot boundaries.
- [ ] Idempotency key support for booking requests.

### Frontend
- [ ] Booking journey pages: service -> staff -> slot -> customer details -> confirm.

## Milestone M3 — CRM + Catalog + Offers

### Backend
- [ ] CRM customer profile + notes + visit timeline
- [ ] Product catalog + inventory quantity
- [ ] Order module (MVP without online payments)
- [ ] Offers module (date range, eligibility, active flag)

### Frontend
- [ ] Public product catalog pages
- [ ] Offers/landing widgets
- [ ] Admin CRM dashboard (search/filter/export basic)

## Milestone M4 — Notifications + Integrations

### Backend
- [ ] Booking confirmation/reminder events -> NotificationService
- [ ] Broadcast offer campaign endpoint
- [ ] Meta WhatsApp provider implementation hardening
- [ ] SMTP templated emails
- [ ] Google Reviews provider with cache + fallback

### Cross-cutting
- [ ] Keep providers swappable by config only.
- [ ] Add provider health checks and operational logs.

## Milestone M5 — Quality + Release

- [ ] Unit tests for booking rules and provider routing.
- [ ] Integration tests for booking + CRM flows.
- [ ] Seed data scripts per tenant.
- [ ] Docker compose for local app+mysql.
- [ ] Deployment runbook.

## MVP Definition of Done

MVP is complete when these are production-usable for at least one tenant:

1. Services list with pricing
2. Google reviews display
3. Staff calendar/availability and direct booking
4. CRM customer capture and retrieval
5. Product catalog + order flow (no online payments)
6. Offers showcase
7. WhatsApp/email booking notifications + offer broadcast
