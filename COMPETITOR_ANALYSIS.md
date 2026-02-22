# Fresha-Inspired Competitor Benchmark (BeautyStore)

This document converts the reference competitor direction (`https://www.fresha.com/`) and your confirmed requirements into an actionable implementation benchmark.

## Scope and assumptions

- Target: multi-salon capable SaaS from day one.
- Stack: React frontend + Spring Boot backend (MySQL + Spring Data JPA).
- MVP excludes online card payment checkout.
- Provider integrations must remain pluggable (strategy/port-adapter style).

## Feature benchmark matrix

Legend:
- **Must** = required in MVP
- **Should** = next release after MVP
- **Later** = roadmap item

| Capability | Competitive expectation (Fresha-style) | Priority | BeautyStore implementation target |
|---|---|---|---|
| Services catalog | Category, duration, price, details visible publicly | Must | Public APIs + customer UI listing services per tenant |
| Staff profiles | Staff member info and service mapping | Must | Staff CRUD + assign services + display in booking flow |
| Availability calendar | Staff working hours, breaks, exceptions, holidays | Must | Availability engine with rules + conflict-safe booking |
| Online booking | Book by selecting service, staff, date/time | Must | Guest-first booking API + customer booking UI |
| Guest checkout | Minimal friction booking without mandatory signup | Must | Name + phone/email capture with OTP-ready design |
| CRM contacts | Centralized customer profile with contact/history | Must | Customer module, visit history, notes, preferences |
| Reviews visibility | Trust indicators from Google reviews/ratings | Must | Read-only Google reviews integration via provider abstraction |
| Offers/promotions | Active campaign visibility to improve conversion | Must | Offer management + active offers display widgets |
| Product catalog | Display and sell products with pricing | Must | Product catalog + cart/order flow (no online payment) |
| Notifications | Booking confirmation/reminder and campaign outreach | Must | Email(SMTP)+WhatsApp(Meta) via pluggable providers |
| Multi-tenant controls | Isolation by salon and configurable branding | Must | `tenant_id` scoped entities + tenant context resolution |
| RBAC backoffice | Admin/staff role boundaries | Must | JWT + RBAC for admin dashboard APIs |
| Waitlist | Capture demand for unavailable slots | Should | Waitlist table + auto-notify on cancellation |
| Package/membership | Bundled sessions and subscriptions | Should | Package ledger + redemption APIs |
| Loyalty/referrals | Retention mechanics | Later | Points/referral campaign subsystem |
| Native mobile app | Owner/staff/customer native journeys | Later | Keep API-first design and design system tokens ready |

## Gap status vs current repository

Current codebase status:

- Layered backend foundation exists (presentation, service, domain, data access, infrastructure).
- Basic service-offering CRUD path and reviews/provider scaffolding exists.

Major gaps to close:

1. Tenant context middleware (header/subdomain/token) and strict query scoping.
2. Staff, schedules, availability, and booking transaction rules.
3. CRM entities, APIs, and customer timeline.
4. Product + offers modules with customer storefront pages.
5. Notification workflows triggered from booking/offer events.
6. Auth/JWT + RBAC end-to-end.
7. React frontend customer booking + admin dashboard screens.

## Non-functional expectations (competitive parity)

- Slot booking should be race-safe and idempotent.
- Tenant data must be isolated at API + repository level.
- API contracts versioned under `/api/v1`.
- Integrations isolated by ports/adapters for replaceability.
- Mobile-responsive web UX now; native-ready API contract stability.
