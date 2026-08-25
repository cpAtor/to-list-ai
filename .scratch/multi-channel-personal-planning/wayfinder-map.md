# Find the provider-independent Personal Planning MVP

Status: open
Label: wayfinder:map
Assignee: unassigned

## Destination

A provider-independent Personal Planning MVP specification, ready to split into implementation tickets, for a hosted product whose first-class experience is ChatGPT and whose complete manual fallback is a responsive PWA.

## Notes

- Domain: preserve the settled Task Pool, My Day, Day Entry, Task Timeline, Change Receipt, Undo, archive, and planning-history behaviour unless multi-device use forces a deliberate change.
- Ownership: each person has one private Planner Account; collaboration and shared planners are outside this effort.
- Source of truth: one hosted Planning Core serves every authorized Channel.
- First Channels: ChatGPT is the primary experience; the responsive PWA provides complete manual control, history, settings, export, recovery, and fallback.
- AI boundary: intelligence and billing stay with the user's chosen AI provider. The Planning Core exposes deterministic operations and does not require users to supply AI API keys.
- Capability rule: every AI Channel must support typed operations and truthful text results. It must also use richer Channel Capabilities when its provider supports them.
- Daily ChatGPT loop: capture, inspect, update, plan My Day, complete, move, manage Subtasks, and Undo. Administrative and recovery operations may remain PWA-first.
- Safety: apply unambiguous changes immediately with a Change Receipt and Undo; clarify ambiguous requests; apply multi-change requests atomically.
- Privacy: retain structured planning changes and deliberately supplied explanations, not entire provider conversations by default.
- Identity: choose the easiest secure and extensible managed approach after the HLD. Google sign-in is preferred, but no provider has been selected.
- Security: the specification must cover account isolation, encryption, authorization, revocation, backups, export, account deletion, auditability, and credential handling.
- Launch boundary: invite-only multi-user beta first; private ChatGPT installation first while remaining suitable for later public submission.
- Deferred Channels: Claude, Gemini, Perplexity, local agents, and native Android are not first-MVP implementations, but the design must permit later adapters.
- Connectivity: the first PWA may require connectivity; offline synchronization is deferred.
- Cost boundary: personal-use validation must remain hosted at zero infrastructure cost and work while the developer PC is off. Local self-hosting is development-only. Reassess paid production services before inviting another person or when the data becomes irreplaceable.
- Android/Gemini research and prototype findings may inform a future adapter, but the legacy Android product files and implementation path are removed from this effort.
- Out-of-scope product areas: collaboration, shared planners, payments, teams, and enterprise administration.
- Every grilling ticket uses `grilling` and `domain-modeling`. Use `wizard` for human-only provisioning or credential setup after a platform decision exists.

## Decisions so far

- [Establish the current ChatGPT Channel boundary](decisions/01-establish-chatgpt-channel-boundary.md) — Use authenticated remote MCP tools for the complete typed daily loop with server-owned receipts/undo and optional UI; Voice falls back, and private full-write proof requires Business or Enterprise/Edu.
- [Choose the high-level system design](decisions/02-choose-high-level-system-design.md) — Center every untrusted Channel Adapter on one authorized, provider-neutral Planning Core that alone owns isolated state, atomic operations, history, receipts, and Undo.
- [Select the managed identity, authorization, data, and hosting foundation](decisions/03-select-managed-foundation.md) — Start hosted at zero cost with Supabase Free, Cloudflare Pages Free, and Grafana Cloud Free; keep local self-hosting development-only and gate latency, paid readiness, and any Auth0 fallback on measured compatibility evidence.
- [Define Planner Account authorization and security boundaries](decisions/04-define-account-security-boundaries.md) — Enforce production-grade account isolation, explicitly scoped and instantly revocable Channel access, minimal private-data retention, protected lifecycle operations, and auditable exceptional access from the first beta.
- [Prototype the ChatGPT-first experience and PWA fallback](decisions/05-prototype-chatgpt-first-experience.md) — Select a conversation-first ChatGPT experience with truthful text as the baseline, compact receipts and Undo in assistant turns, and deliberate PWA handoffs for full history and administration.
- [Define the provider-neutral Channel contract](decisions/06-define-provider-neutral-channel-contract.md) — Use compact agent-friendly results over typed Planning Operations, atomic typed batches, adapter-owned presentation, and token-derived server-side account authorization.
- [Set production data safety and account lifecycle requirements](decisions/07-set-data-safety-and-account-lifecycle.md) — Make successful writes durable, separate portable exports from bounded recovery backups, retain structured history without provider conversations, and make retries idempotent with verified full-account restore.
- [Decide how the new direction supersedes the Android MVP](decisions/08-supersede-android-mvp-direction.md) — Make the hosted multi-Channel map the sole active plan, retain the domain behavior, remove obsolete Android files, and leave native Android as a possible later adapter.

## Not yet specified

- The exact build slices and dependency order cannot be specified until the downstream operational decisions are settled.
- Public ChatGPT submission and review work may become a separate decision or implementation stream after the current ChatGPT distribution boundary is known.
- The detailed operational model for deployment, monitoring, incident response, and cost control depends on the selected foundation.

## Out of scope

- Implementing the destination while wayfinding; this map produces decisions for a later specification and ticketing flow.
- Building more than the ChatGPT and PWA Channels in the first MVP.
- Offline synchronization in the first PWA.
- Collaboration, shared planners, payments, teams, and enterprise administration.
