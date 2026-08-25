# Select the managed identity, authorization, data, and hosting foundation

Status: closed
Label: wayfinder:research
Mode: AFK
Assignee: research-agent-managed-foundation
Parent: [Find the provider-independent Personal Planning MVP](../wayfinder-map.md)

## Blocked by

- [Choose the high-level system design](02-choose-high-level-system-design.md)

## Question

Given the chosen HLD, which managed solution or small combination of solutions provides the easiest secure path for PWA sign-in, preferably with Google, ChatGPT OAuth account linking, scoped and revocable Channel authorization, isolated Planner Account data, backups, and later extension to other Channels?

## Resolution

Start with **hosted Supabase Free, Cloudflare Pages Free, and Grafana Cloud Free**, conditionally. The personal-use system must remain available while the developer PC is off and must incur no infrastructure cost before external traffic exists. A local self-hosted Supabase stack is development-only.

- Supabase Auth provides Google-first PWA sign-in and its OAuth 2.1 Server is the initial candidate for ChatGPT account linking.
- Application-owned `IdentityBinding` and `ChannelAuthorization` records remain authoritative. Supabase OAuth currently has no custom planning scopes, so the Planning Core must validate the OAuth client and enforce Channel permissions on every operation; RLS is defense in depth, not the domain authorization model.
- Supabase Edge Functions initially host the stateless Channel Adapters and Planning Core. Keep domain code runtime-neutral so it can move if Deno/runtime limits appear.
- Supabase Postgres holds isolated Planner Account data and atomic, version-checked writes. Cloudflare Pages hosts the static PWA, whose browser calls the Planning Core rather than domain tables directly.
- Supabase Free has no managed backup guarantee and may pause after inactivity. During private personal validation, use deliberate manual exports and accept the documented free-tier availability boundary. Upgrade to Supabase Pro before inviting another person or when the planning data becomes irreplaceable; decide PITR separately because it is a material add-on cost.
- Supabase Free retains platform logs for only one day and does not include Log Drains. Emit privacy-minimized application logs directly to Grafana Cloud Free for its current 14-day retention; Supabase internal database/authentication logs remain limited to the platform's one-day window.
- Select the Mumbai database region and keep database-heavy functions in the same region. Supabase Free publishes no latency or availability SLA, so cold-start and complete ChatGPT first-interaction latency remain compatibility-spike evidence, not promised thresholds.

This selection is gated by a real compatibility spike because Supabase OAuth 2.1 Server is in public beta. If ChatGPT discovery, redirect, refresh, consent, or revocation behavior fails, retain Supabase Postgres and reconsider authorization-server duties through **Auth0** when a paid production boundary is justified. Use **Auth0 + Neon + Cloudflare** only if stronger authorization-server maturity and cheaper short-window PITR justify the additional control planes, integration work, and cost.

Primary-source evidence, current price boundaries, alternatives, risks, and the acceptance spike are recorded in [Managed foundation for multi-channel Personal Planning](../../../docs/research/managed-foundation-2026-08-19.md).
