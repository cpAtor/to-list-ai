# Choose the high-level system design

Status: closed
Label: wayfinder:grilling
Mode: HITL
Assignee: codex/root
Parent: [Find the provider-independent Personal Planning MVP](../wayfinder-map.md)

## Blocked by

- [Establish the current ChatGPT Channel boundary](01-establish-chatgpt-channel-boundary.md)

## Question

What are the high-level boundaries, responsibilities, trust boundaries, data flows, and stable interfaces among the hosted Planning Core, Planner Account data, ChatGPT Channel, responsive PWA, authorization layer, and future Channels?

## Resolution

Use one hosted, provider-independent Planning Core as the sole authority for Personal Planning rules and durable state. Begin with a modular monolith: its domain and persistence boundaries are explicit, while logically separate Channel Adapters may share the initial deployment.

### Responsibilities and boundaries

- The Planning Core validates and atomically commits every change. It owns planning rules, Timeline Events, Change Receipts, Undo, concurrency checks, and truthful structured outcomes.
- Planner Account data is reachable only through the Planning Core's persistence boundary. Account isolation applies to every read and write; browsers, AI providers, and Channel Adapters never receive database credentials.
- ChatGPT uses a remote MCP Channel Adapter. The responsive PWA uses a web Channel Adapter/API. Future providers join through new adapters rather than provider-specific forks of the planning model.
- Channel Adapters translate provider protocols and presentation into provider-neutral Planning Operations. They contain no authoritative planning state or duplicated planning rules and remain stateless except for short-lived protocol/session mechanics.
- Managed identity will verify external identities, but the authorization boundary must independently resolve each verified identity and revocable Channel Authorization to exactly one Planner Account. Caller-supplied account identifiers are not trusted.

### Trust boundaries and data flow

ChatGPT, future AI providers, the PWA browser, and every Channel Adapter are untrusted callers outside the Planning Core trust boundary. Authentication establishes identity; server-side validation and authorization establish permission.

Every request follows this logical path and returns through the same route:

`Person -> Channel -> Channel Adapter -> Authorization -> Planning Core -> Persistence`

There is no direct Channel-to-database or Channel-to-Channel flow. Each operation exposes and returns only the minimum structured data required. Full provider conversations are not retained by default; only explicit Planning Operations and deliberately supplied explanations cross into the Planning Core.

### Stable interface requirements

- Every Channel uses a versioned, provider-neutral set of typed queries and commands. Provider-specific voice or rich UI stays at the adapter boundary.
- Correctness never depends on a rich Channel Capability: typed operations and truthful text results remain the universal fallback.
- Commands carry an idempotency key and expected version. A write either commits once with its changes, Timeline Events, and Change Receipt, or makes no change.
- Outcomes distinguish success, clarification required, authorization failure, version conflict, and safe operational failure.
- Server state is authoritative across Channels. The connected MVP refreshes on load and after mutations; stale commands fail visibly for refresh/retry. Real-time push and offline merging are deferred.
- Change Receipts belong to the Planner Account, not the originating Channel, and can be viewed or undone from any authorized Channel subject to current authorization and conflict checks.

Detailed operation schemas, authorization scopes, security controls, lifecycle guarantees, and provider/vendor selection remain decisions in their dedicated downstream tickets.
