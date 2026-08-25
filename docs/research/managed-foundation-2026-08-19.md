# Managed foundation for multi-channel Personal Planning

**Decision date:** 2026-08-19  
**Question:** What is the smallest practical managed foundation for Google-preferred PWA sign-in, ChatGPT OAuth account linking, revocable Channel Authorization, isolated Planner Account data, transactional/versioned writes, recovery, API/PWA hosting, secrets, observability, and later Channels?

## Recommendation

> **Decision update after research:** Personal-use validation must cost zero and remain available while the developer PC is off. Therefore begin with hosted **Supabase Free + Cloudflare Pages Free + Grafana Cloud Free**, using local self-hosting only for development. Grafana retains privacy-minimized application logs beyond Supabase Free's one-day platform-log window; it does not replace unavailable Supabase internal log drains. First-interaction latency has no published Free-plan SLA and must be measured in the compatibility spike. Upgrade before external users are invited or when the data becomes irreplaceable. The capability analysis and paid production recommendation below remain upgrade-path evidence.

Use **Supabase Pro as the identity, authorization-token, Postgres, API-runtime, secrets, and basic-observability foundation**, plus **Cloudflare Pages for the static PWA**.

- **Identity:** Supabase Auth, with Google enabled as the preferred social provider. A user may later link another sign-in method to the same identity.
- **ChatGPT account linking:** Supabase Auth OAuth 2.1 Server, using authorization-code + PKCE, refresh tokens, asymmetric signing keys, and a custom consent page hosted with the PWA.
- **Channel Authorization:** one OAuth client per Channel/environment; validate JWT issuer, audience, expiry, subject, and `client_id` at the API. Store an application-owned authorization record for each Planner Account + Channel, including status and permissions. Enforce it in the Planning Core on every operation. Supabase's OAuth grant revocation is the token-level kill switch.
- **Planning Core/API:** Supabase Edge Functions initially. Keep one provider-neutral command/query interface and put writes in Postgres functions/transactions so a domain change, Timeline Events, Change Receipt, version check, and idempotency record commit atomically.
- **Data:** Supabase Postgres. Every account-owned row carries `planner_account_id`; use foreign keys, unique constraints, expected-version predicates, and RLS as defense in depth. Do not let browsers or Channel adapters use a service-role/secret key.
- **PWA:** static assets on Cloudflare Pages. The browser authenticates with Supabase Auth, but calls the Planning Core rather than writing domain tables directly.
- **Recovery:** Supabase Pro daily backups (7-day retention) for the first production stage. Turn on 7-day PITR before the app holds irreplaceable user data or before broader launch; this changes the minimum Supabase cost materially.
- **Operations:** Supabase logs/metrics for the MVP, structured application logs with correlation IDs, and alerts/error tracking added before external users. Export logs later if retention or alerting becomes inadequate.

This is the fewest-moving-parts option that already joins Google login, OAuth for an MCP/ChatGPT Channel, per-client claims, revocation, Postgres, server code, secrets, and logs. The recommendation is **conditional**, however: Supabase OAuth 2.1 Server is currently public beta, and its standard scopes do not represent planning permissions. Before committing, run a short compatibility spike against the actual ChatGPT app/account-linking flow. If that fails, keep Supabase for Postgres and move authorization-server duties to Auth0.

## Why this fits the HLD

| HLD need | Proposed component | Decision-relevant evidence |
|---|---|---|
| Google-first PWA sign-in | Supabase Auth | Supabase officially supports Google login for web and native apps. [Google login docs](https://supabase.com/docs/guides/auth/social-login/auth-google) |
| ChatGPT OAuth linking | Supabase OAuth 2.1 Server | It exposes OAuth/OIDC discovery, authorization, token and JWKS endpoints; supports authorization code + PKCE, refresh tokens, and dynamic client registration for MCP clients. [OAuth server overview](https://supabase.com/docs/guides/auth/oauth-server), [setup](https://supabase.com/docs/guides/auth/oauth-server/getting-started) |
| Scoped/revocable Channels | Core authorization table + OAuth `client_id` | Supabase tokens include `client_id`, which can drive RLS or server policy. Revoking a grant deletes the client's sessions and invalidates refresh tokens. [Token security](https://supabase.com/docs/guides/auth/oauth-server/token-security), [OAuth flows and revocation](https://supabase.com/docs/guides/auth/oauth-server/oauth-flows) |
| Account-isolated data | Postgres constraints + RLS | Supabase provides a full Postgres database; RLS can automatically police row access. The Data API can be disabled if all domain access goes through server code. [Database](https://supabase.com/docs/guides/database/overview), [secure data](https://supabase.com/docs/guides/database/secure-data) |
| Atomic writes and versioning | Postgres transaction/function | Full Postgres supports transactions, constraints and conditional updates. Versioning and idempotency are application schema responsibilities, not a vendor toggle. |
| API runtime | Supabase Edge Functions | Managed TypeScript/Deno functions sit behind an edge gateway, can validate JWTs, access Postgres and secrets, and emit logs/metrics. Cold starts remain possible; heavy jobs belong elsewhere. [Edge Functions](https://supabase.com/docs/guides/functions) |
| Secrets | Supabase project secrets | Edge Function secrets are available as environment variables; secret/service keys bypass RLS and must never enter the browser. [Function secrets](https://supabase.com/docs/guides/functions/secrets), [secure data](https://supabase.com/docs/guides/database/secure-data) |
| PWA hosting | Cloudflare Pages | Static routes can remain free/unmetered while function routes consume Workers quota; Pages supports custom domains and preview deployments. [Pages limits and routing](https://developers.cloudflare.com/pages/platform/limits/), [routing](https://developers.cloudflare.com/pages/functions/routing/) |
| Basic observability | Supabase Logs Explorer | Supabase exposes API, database, function, Postgres, Realtime and storage log sources; Pro currently retains logs for 7 days. [Logs](https://supabase.com/docs/guides/monitoring-and-debugging/logs), [pricing](https://supabase.com/pricing) |
| Backups/PITR | Supabase backups add-on | Pro includes daily backups retained 7 days. PITR is a separate add-on: 7/14/28 days are approximately $100/$200/$400 monthly, and a restore makes the project unavailable during restoration. [Backups](https://supabase.com/docs/guides/platform/backups), [pricing](https://supabase.com/pricing) |

## Important authorization distinction

Do not equate OAuth scopes with planning permissions.

Supabase's OAuth server currently supports only `openid`, `email`, `profile`, and `phone`. Its documentation explicitly says these scopes affect identity-token/UserInfo fields, while OAuth access tokens otherwise have the same user-data access as normal sessions; custom scopes are not currently supported. Database/API access must therefore be constrained by `client_id` and application policy. [OAuth flows](https://supabase.com/docs/guides/auth/oauth-server/oauth-flows)

For this product:

1. OAuth proves the person authorized a particular Channel and provides a revocable token.
2. `ChannelAuthorization` records what that Channel may do for the Planner Account (for example, read plan, create task, reschedule, undo).
3. The Planning Core—not ChatGPT, the adapter, or RLS alone—checks the requested operation against that record.
4. RLS independently ensures that a compromised query cannot cross Planner Account boundaries.

This also preserves future portability: a later Channel becomes another OAuth client/adapter and another Channel Authorization, without reshaping domain tables.

## ChatGPT-specific constraints to validate

OpenAI's current product surface is moving and plan-dependent:

- ChatGPT Apps use MCP and can connect to an existing backend. OpenAI describes the Apps SDK as preview. [OpenAI Apps SDK overview](https://help.openai.com/en/articles/12515353-build-with-the-apps-sdk)
- Current custom MCP app/developer-mode availability described by OpenAI is for Business and Enterprise/Edu on ChatGPT web, under workspace-admin controls. OAuth providers need refresh-token configuration for maintained connectivity. [Developer mode and MCP apps](https://help.openai.com/en/articles/12584461-developer-mode-and-full-mcp-connectors-in-chatgpt-beta)
- A custom GPT Action is a separate route: OAuth requires client ID/secret, authorization URL, token URL, scopes, and the ChatGPT-provided callback URL. Apps and Actions cannot both be enabled on one GPT. [Configuring GPT Actions](https://help.openai.com/en/articles/9442513)

Therefore the spike must test the exact intended channel (Apps SDK/MCP versus GPT Action), ChatGPT plan, dynamic-client behavior, discovery paths, redirect registration, refresh-token rotation, reconnect, and revoke. Do not treat a standards checklist alone as proof of compatibility.

## Cost and plan boundary (current on 2026-08-19)

- Supabase Free is suitable for a prototype: 500 MB database, 50,000 MAU and two active projects, but it pauses after one inactive week and has no automatic backups or PITR.
- Supabase Pro starts at **$25/month**; the included compute credit covers one Micro instance. It currently includes 100,000 MAU, 8 GB database disk, daily backups retained 7 days, and 7-day log retention.
- Supabase PITR is **not included** in Pro. Seven-day PITR is approximately **$100/month per project**, making a production project with PITR roughly **$125/month before other add-ons/overages**.
- Supabase OAuth 2.1 Server is **beta and free during beta**; future price and compatibility can change.
- Cloudflare Pages is adequate for the static PWA on the Free plan (500 builds/month and up to 100 custom domains per project are documented). Avoid Pages Functions unless needed; API logic already lives in Supabase.

Prices are snapshot facts, not architectural guarantees. Re-check immediately before purchase. Sources: [Supabase pricing](https://supabase.com/pricing), [Supabase OAuth setup](https://supabase.com/docs/guides/auth/oauth-server/getting-started), [Cloudflare Pages limits](https://developers.cloudflare.com/pages/platform/limits/).

## Alternatives

### Alternative A: Auth0 + Neon Postgres + Cloudflare Workers/Pages

Choose this if the Supabase OAuth beta fails the ChatGPT spike or fine-grained OAuth scopes must be expressed at the authorization-server layer now.

**Strengths**

- Auth0 officially documents MCP-server authorization and treats an MCP server as an API with its existing scopes/access-control model; Google is available as a social connection. [Auth0 MCP authorization](https://auth0.com/ai/docs/mcp/get-started/authorization-for-your-mcp-server), [social login](https://auth0.com/docs/api/authentication/login)
- Auth0 Free currently lists up to 25,000 monthly active users, social connections, one custom domain and agentic-AI workflows. Paid B2C Essentials currently starts at $35/month for 500 MAU. [Auth0 pricing](https://auth0.com/pricing)
- Neon is full serverless Postgres with inexpensive recovery: Free has a 6-hour restore window; Launch has configurable restore history up to 7 days and a typical small intermittent workload around $15/month. [Neon pricing](https://neon.com/pricing)
- Cloudflare Pages/Workers can host the PWA and API and provide encrypted secret bindings and metrics. [Pages Functions](https://developers.cloudflare.com/pages/functions/), [bindings](https://developers.cloudflare.com/pages/functions/bindings/), [metrics](https://developers.cloudflare.com/pages/functions/metrics/)

**Costs/risks**

- Three control planes, three IAM/secrets/logging models, and more integration code.
- Planner Account mapping, token claims, database isolation, migrations, backups, and correlation across logs become our responsibility.
- Cloudflare Pages Function live logs are not stored; durable logs require another mechanism. [Pages logging](https://developers.cloudflare.com/pages/functions/debugging-and-logging/)

**Assessment:** stronger stable authorization-server seam and much cheaper short-window PITR, but materially higher operational and integration complexity. It is the fallback, not the smallest start.

### Alternative B: Google-native Firebase Auth/App Hosting + Cloud Run + Cloud SQL

Choose this if one-cloud governance and mature Google operations matter more than minimum cost/complexity.

**Strengths**

- Firebase Authentication directly supports Google sign-in and integrates with custom backends using OAuth/OIDC standards. [Firebase Auth](https://firebase.google.com/docs/auth), [Google sign-in](https://firebase.google.com/docs/auth/web/google-signin)
- Firebase App Hosting builds with Cloud Build, serves on Cloud Run behind Google Cloud Load Balancing/CDN, uses Secret Manager, and integrates logs/metrics. It requires the Blaze plan. [App Hosting](https://firebase.google.com/docs/app-hosting)
- Cloud Run automatically sends request, container and system logs to Cloud Logging. [Cloud Run logging](https://docs.cloud.google.com/run/docs/logging)
- Cloud SQL for PostgreSQL provides PITR, including recovery of deleted instances. [Cloud SQL PITR](https://docs.cloud.google.com/sql/docs/postgres/backup-recovery/pitr)

**Costs/risks**

- Firebase Auth is an app authentication service, not evidence here of a ready-made OAuth authorization server for ChatGPT. A separate authorization server/gateway (or Auth0) would still be needed.
- Cloud SQL is provisioned infrastructure with separate CPU, memory, storage, networking and HA charges; it is heavier than the expected personal-planner workload. [Cloud SQL pricing](https://cloud.google.com/sql/pricing)
- More IAM, network, deployment, database, and recovery configuration than Supabase.

**Assessment:** credible scale/governance destination, but not the smallest practical MVP foundation.

## Explicit risks and mitigations

| Risk | Consequence | Mitigation / exit trigger |
|---|---|---|
| Supabase OAuth server is public beta | Breaking behavior, future pricing, or ChatGPT incompatibility | Run the ChatGPT OAuth spike first; isolate token validation and Channel Authorization behind an internal interface; fall back to Auth0 without moving Postgres. |
| No custom OAuth scopes | Consent cannot honestly encode planning permissions through scopes alone | Show Channel-level consent; store fine-grained permissions in `ChannelAuthorization`; enforce in the core and with `client_id`-aware RLS. |
| Service/secret key bypasses RLS | A leaked or overly broad backend credential exposes all accounts | Never ship it to clients; prefer user-scoped JWT database access; minimize/admin-audit privileged paths; use server-side account predicates even with RLS. |
| Edge Function/runtime coupling | Deno limits or long-running work could outgrow it | Keep core domain code runtime-neutral and database access behind a module; move API container to Cloud Run/Workers later without changing contracts. |
| PITR price cliff | Required recovery raises baseline from about $25 to about $125/month | Begin with Pro daily backups only if loss tolerance permits; explicitly set an activation threshold. Consider Neon if 7-day PITR is required immediately and cost dominates. |
| Short log retention/basic alerting | Incidents may be invisible or unauditable | Emit structured, privacy-minimized logs and correlation IDs; add log drain/error tracking before public use. |
| Vendor auth identity becomes domain identity | Migration becomes difficult | Keep `PlannerAccount` ID independent of Supabase `auth.users.id`; maintain an `IdentityBinding(provider, subject, planner_account_id)` mapping. |
| ChatGPT availability/plan changes | The primary Channel may not reach all intended users | Keep the PWA fully functional and the Planning Operations contract provider-neutral; verify current OpenAI plan eligibility before launch. |

## Acceptance spike before locking the decision

Time-box this to a thin vertical slice; it is evidence gathering, not product implementation.

1. Create separate development OAuth clients and asymmetric signing keys.
2. Sign into the PWA with Google and bind the external subject to a Planner Account.
3. Connect the intended ChatGPT Channel, complete consent, obtain/refresh a token, and call one read-only MCP/tool operation.
4. Verify the API rejects a wrong issuer/audience, expired token, unknown `client_id`, revoked Channel Authorization, and another Planner Account's identifier.
5. Revoke the OAuth grant and verify both the refresh token and next API call fail; reconnect successfully.
6. Execute one idempotent, version-checked write that atomically creates its Timeline Event and Change Receipt; prove retry does not duplicate and stale version does not overwrite.
7. Restore a disposable database/project backup and record recovery time and downtime.

**Go** if all seven pass and beta risk is acceptable. **Fallback to Auth0 + Supabase Postgres** if ChatGPT OAuth/discovery, refresh, revocation, or required consent semantics fail. Reconsider **Neon** only if the PITR price cliff outweighs the extra integration surface.

## Decision in one sentence

Start with **Cloudflare Pages → Supabase Auth/OAuth → Supabase Edge Functions → Supabase Postgres**, keep authorization and domain identity application-owned, and make a successful real ChatGPT OAuth/revocation spike the gate for accepting Supabase's beta authorization server.
