# Re-choose the first Channel surface given consumer-plan gates

Status: open
Label: wayfinder:grilling
Mode: HITL
Assignee: opencode/ox-alpha
Parent: [Find the provider-independent Personal Planning MVP](../wayfinder-map.md)

## Blocked by

(none)

## Question

The settled ChatGPT-first Channel boundary (decision 01) assumed the developer could privately prove the full write loop, but that proof requires ChatGPT Business/Enterprise/Edu — and the developer's accounts are: ChatGPT personal, and Google AI Pro (India), where Gemini Spark custom MCP apps are US-only gated. Which first-Channel posture should this effort adopt — upgrade to a ChatGPT Business seat, prove the provider-independent foundation now and defer all Channel-mediated write proof, or redraw the primary Channel (e.g., Claude consumer custom connectors, whose write access on free/personal plans is unverified) — and what does that choice change in the destination's "ChatGPT-first" wording?

## Comments

### 2026-08-24 — opencode/ox-alpha

#### Probe plan: does Spark custom-MCP work from India?

The developer reports the *Connected Apps → Custom apps* option IS visible inside Gemini Spark in India — third-party "US-only" claims may be stale. Visible ≠ working, so resolve empirically before any destination redraw.

**Probe**: deploy a throwaway OAuth MCP echo server (Cloudflare Workers free tier, `@cloudflare/workers-oauth-provider` — OAuth 2.1 + dynamic client registration + PKCE), then the human connects it from Spark and exercises a write-shaped tool call.

**Evidence needed to answer yes**: authorization completes (Spark calls `/token` after callback — the known Aug-2026 forum bug must NOT reproduce), the app saves under Connected Apps, and an MCP write tool executes with truthful text results.

**Outcome branches**: yes → primary Channel stays consumer-tier, wording of "ChatGPT-first" goes to grilling; no → fall back to the Business-seat / foundation-only / Claude options.

Asset: `spark-probe/` directory next to this ticket.

### 2026-08-24 — opencode/ox-alpha

#### Probe server built (prototype)

- `spark-probe/` now contains the throwaway OAuth MCP echo server: Cloudflare Worker, pnpm, `@cloudflare/workers-oauth-provider` (OAuth 2.1, dynamic client registration, consent page) wrapping an `agents` McpAgent with write-shaped `echo_write` and read-back `echo_read`.
- Verified locally: `pnpm install && npx tsc -p tsconfig.json` passes and `pnpm dev` serves on localhost.
- Deploy + connect steps are human-only from here: see `spark-probe/README.md`. The evidence checklist there (register → consent → `/token` fires after callback → app persists → write executes truthfully) decides between the "consumer-tier stays primary" and fallback branches.
- Ticket stays open until the human runs the probe and reports the evidence.
