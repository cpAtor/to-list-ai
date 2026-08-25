# Prove the managed foundation compatibility

Status: open
Label: wayfinder:task
Mode: HITL
Assignee: opencode/ox-alpha
Parent: [Find the provider-independent Personal Planning MVP](../wayfinder-map.md)

## Blocked by

- [Define Planner Account authorization and security boundaries](04-define-account-security-boundaries.md)
- [Define the provider-neutral Channel contract](06-define-provider-neutral-channel-contract.md)
- [Set production data safety and account lifecycle requirements](07-set-data-safety-and-account-lifecycle.md)

## Question

Can the proposed hosted Supabase Free, Cloudflare Pages Free, and Grafana Cloud Free foundation satisfy the settled ChatGPT OAuth, Channel Authorization, account-isolation, atomic-write, idempotency, version-conflict, revocation, recovery, application-log-retention, and first-interaction usability requirements in a thin real compatibility spike; or must the runtime, data, logging, or authorization-server component change before implementation planning?

## Comments

### 2026-08-20 — codex/root

#### Local preflight

- The settled blockers — managed foundation, security boundaries, Channel contract, and data safety — are all closed.
- The repository contains the research and architecture decisions, but no Supabase project configuration, migrations, Edge Functions, PWA package, Cloudflare Pages configuration, Grafana configuration, or compatibility test harness.
- Available local tools are Node `v22.23.2`, npm `10.9.8`, and curl `7.88.1`. Supabase CLI, Deno, Docker, and Wrangler are not installed.
- No hosted credentials, OAuth client, ChatGPT workspace access, or deployed runtime is available in this session. No runtime or integration test was therefore run.

#### Compatibility-spike checklist

1. Human: choose the exact ChatGPT surface for the spike — the settled route is a remote authenticated MCP app — and provide an eligible Business or Enterprise/Edu ChatGPT web workspace with the required developer-mode/admin access. Record the workspace and app environment; do not use production credentials.
2. Human: create an isolated Supabase development project in the selected Mumbai region. Enable Google sign-in using a separately owned Google Cloud OAuth web client, configure the project Site URL and exact redirect URLs, and retain the client secret only in the eventual platform secret store.
3. Human: enable Supabase Authentication → OAuth Server, select an asymmetric JWT signing algorithm, configure the authorization path once the PWA route exists, and register a separate development OAuth client using the exact ChatGPT callback. Store the client secret outside the repository. The official setup documents expose discovery, authorization, token, and JWKS endpoints and require exact redirect matches: [Supabase OAuth 2.1 setup](https://supabase.com/docs/guides/auth/oauth-server/getting-started).
4. Agent, after the runtime exists: deploy the thin vertical slice — Google sign-in and `IdentityBinding`, one MCP read operation, token validation, application-owned `ChannelAuthorization`, account-derived Core access, and privacy-minimized application logging. The Channel must not supply or select a Planner Account identifier.
5. Human + agent: connect the intended ChatGPT app, complete consent, obtain a token through authorization-code + PKCE, refresh it, call the read operation, reconnect, and record first-interaction/cold-start latency. ChatGPT custom MCP apps are remote and web-only; write testing requires the eligible workspace path documented in the settled research: [OpenAI developer mode and MCP apps](https://help.openai.com/en/articles/12584461-developer-mode-and-full-mcp-connectors-in-chatgpt-beta).
6. Agent: run negative authorization probes for wrong issuer, wrong audience, expired token, unknown `client_id`, revoked `ChannelAuthorization`, and a malicious account-id field. Verify the account-id field is ignored/rejected and cannot select another Planner Account; verify generic unauthorized responses and no direct browser/database access.
7. Agent: run the transactional probe: one version-checked mutation creates its Timeline Event and Change Receipt; retry with the same idempotency key returns the same result without duplication; a stale expected version produces a conflict without overwriting.
8. Human + agent: revoke the OAuth grant and the application authorization, then verify refresh and the next API call fail immediately; reconnect and verify a new authorization works. Confirm Grafana receives only privacy-minimized application logs with the intended retention, using a least-privileged ingestion credential after the runtime's log protocol is selected.
9. Human + agent: because Supabase Free has no managed backup guarantee, export a disposable test project and restore it into a disposable target, recording recovery time, downtime, and data integrity. Before inviting another person or storing irreplaceable data, repeat the recovery decision on the backup-capable paid posture; Supabase documents regular free-tier exports and downtime during restore in [Database Backups](https://supabase.com/docs/guides/platform/backups).

#### Current disposition

The acceptance question is not resolved. The required evidence depends on human-only account provisioning, ChatGPT workspace access, external OAuth credentials, and a not-yet-built runtime/test harness. The ticket remains open and must not be marked closed until the probes above produce evidence. If Supabase OAuth discovery, redirect, refresh, consent, or revocation fails, retain Supabase Postgres and evaluate the recorded Auth0 authorization-server fallback.

### 2026-08-24 — opencode/ox-alpha

#### Parked pending a Channel-surface decision

- Claimed this ticket, then discovered a blocker upstream of the spike: the developer's ChatGPT account is **personal**, and decision 01 requires Business/Enterprise/Edu for private full-write proof.
- Researched Gemini Spark as an alternative: Google AI Pro grants Spark, but **custom apps for Spark are documented US + English only**, and an unresolved OAuth bug (token exchange never fires after callback, Aug 2026) makes it unverifiable today regardless. Developer is in **India** — gate does not open.
- Consequence: no consumer AI Channel available to this developer can host the full-write spike. Ticket 09 cannot produce its evidence until the first Channel surface is re-chosen.
- Created [Re-choose the first Channel surface given consumer-plan gates](10-rechoose-first-channel-surface.md) (grilling) to settle it. This ticket stays open and claimed; work resumes once that decision closes.
