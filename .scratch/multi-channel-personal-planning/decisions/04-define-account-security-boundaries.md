# Define Planner Account authorization and security boundaries

Status: closed
Label: wayfinder:grilling
Mode: HITL
Assignee: codex/root
Parent: [Find the provider-independent Personal Planning MVP](../wayfinder-map.md)

## Blocked by

- [Choose the high-level system design](02-choose-high-level-system-design.md)
- [Select the managed identity, authorization, data, and hosting foundation](03-select-managed-foundation.md)

## Question

What identity, consent, scope, token, revocation, account-isolation, audit, encryption, backup, export, deletion, and incident boundaries must every Planner Account and authorized Channel obey for the invite-only beta and later public use?

## Resolution

Apply production-grade Planner Account isolation from the first invite-only beta, even while only one person uses the system. Every Planning Operation and persistence query must derive its Planner Account from authenticated server-side identity and authorization context; no Channel-supplied account identifier is trusted.

- Each Channel installation receives its own revocable Channel Authorization with explicit daily-planning capabilities: read planning data, change planning data, and Undo. Export, account deletion, identity changes, credential management, and recovery remain PWA-only.
- OAuth consent identifies the Channel, requested capabilities, affected Planner Account, accessible data, and revocation path. The user authenticates to the PWA identity during linking. Equal email addresses never cause automatic identity merging; linking identities requires authentication to both.
- New operations stop immediately after revocation. Access tokens are short-lived, while server-side authorization is checked on every operation so revocation does not wait for token expiry.
- The Planning Core enforces authorization on every operation, persistence access is account-scoped, and Supabase RLS provides defense in depth. Unauthorized responses do not disclose whether another account or resource exists.
- Provider conversations, hidden prompts, and unrelated messages are not retained. Only structured planning changes and explanations deliberately supplied to a Planning Operation are stored and treated as potentially sensitive.
- Credentials are never exposed to the PWA or planning records. Store token verifiers or hashes where possible; encrypt refresh tokens and provider secrets using managed secret facilities.
- Require TLS in transit and managed encryption at rest. Do not promise field-level or end-to-end encryption without a later explicit threat-driven decision.
- Routine planning and Undo do not repeatedly require sign-in. Export, account deletion, identity changes, global Channel revocation, and owner-driven restore require recent PWA authentication.
- Only the Planner Account owner may initiate normal backup restoration. Exceptional operational recovery is least-privileged and recorded as a Security Event.
- Account deletion disables access immediately, offers export before confirmation, permits recovery for 30 days, then permanently deletes account data and backups according to a documented schedule.
- Security Events cover sign-in, authorization grant and revocation, rejected cross-account access, export, deletion, and exceptional administrative activity without storing provider conversations or sensitive operation bodies.
- Routine developer inspection of planning data is forbidden. Exceptional support access is justified, time-limited, least-privileged, and recorded as a Security Event.
- Suspected compromise triggers affected-Channel revocation, session termination, secret rotation where relevant, preservation of minimal investigation evidence, prompt notification of affected users, and documented recovery actions.
- Apply rate limits, request-size limits, mutation idempotency keys, and generic authorization failures to every Channel.
