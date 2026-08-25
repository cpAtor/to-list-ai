# Current ChatGPT Channel boundary for Personal Planning

Researched 2026-08-19 against current OpenAI documentation and the authoritative MCP specification.

## Decision

A ChatGPT plugin backed by a remote MCP server can be a first-class Personal Planning Channel for the complete typed daily loop on supported ChatGPT surfaces. The Planning Core should expose narrowly scoped read and write tools, return both structured results and truthful text, and keep durable state, Change Receipts, and Undo semantics server-side. An optional MCP App UI can enhance scanning and focused actions, but the text/tool path must remain complete.

This does **not** make ChatGPT the only interface: Voice currently cannot use apps, custom-app availability differs sharply between private development and public distribution, and actual model selection, tool-call sequencing, approval prompts, and UI behavior require prototype tests.

## Capability boundary

| Personal Planning need | Finding | Classification |
|---|---|---|
| Read Task Pool, My Day, Day Entries, Timeline, and task detail | MCP tools accept JSON-schema inputs and may return schema-validated `structuredContent`; OpenAI asks tools to also return enough text to finish without UI. Stable IDs support follow-up calls. | Documented support |
| Capture, update, complete, move, archive, plan My Day, and manage Subtasks | Custom MCP apps can expose write/modify tools. Each operation can be a deterministic Planning Core command with server-side authorization and validation. | Documented platform support; exact tool selection needs prototype validation |
| Multi-change atomicity | One MCP tool can accept a batch command and the Planning Core can commit or reject it atomically. MCP does not itself provide transaction semantics. | Supported by our server design, not guaranteed by ChatGPT/MCP |
| Change Receipt | A mutation result can return a typed receipt in `structuredContent` plus a concise text receipt. An optional inline card can render it. | Documented primitives; receipt contract is ours |
| Undo | Expose a dedicated write tool taking an opaque receipt/change ID; enforce eligibility and idempotency in the Planning Core. ChatGPT has no documented generic undo guarantee for external writes. | Supported by our server design; conversational reliability needs prototype validation |
| Rich UI | MCP Apps UI can receive tool input/results, call tools, send follow-up messages, and render inline cards, carousels, fullscreen, or picture-in-picture experiences. UI is optional and widget state is not durable business storage. | Documented support |
| Text fallback | Tool results can include `content` for the model and `structuredContent`; OpenAI explicitly says results should complete the workflow without a component. | Documented support and required design baseline |
| Voice | OpenAI states Voice mode currently does not support apps. | Unsupported; use typed ChatGPT or PWA |
| Account linking | Authenticated MCP servers use OAuth 2.1 conforming to MCP authorization. ChatGPT attaches the resulting bearer token; the MCP server must verify signature, issuer, audience/resource, expiry, and scopes. | Documented support |
| Google sign-in / SSO | The authorization server may itself authenticate the user with Google, but ChatGPT still connects to the Planning service through the MCP OAuth flow. OpenAI recommends an established identity provider but does not prescribe one. | Architecturally supported; provider choice belongs after HLD |
| Revocation and reconnect | Users can disconnect apps; tokens/scopes and server-side grants remain the Planning service's responsibility. Refresh-token support is needed for durable connectivity. | Documented support; lifecycle behavior needs integration tests |

## Tool contract implications

The first contract should separate reads from writes and describe behavior truthfully with `readOnlyHint`, `destructiveHint`, and `openWorldHint`. These annotations influence host confirmation and safety behavior but do not replace server authorization or validation. A practical first set is:

- reads: `get_my_day`, `list_task_pool`, `get_task`, `get_timeline`;
- writes: `capture_task`, `update_task`, `plan_my_day`, `complete_task`, `move_task`, `manage_subtasks`, `undo_change`;
- optionally one atomic `apply_planning_changes` command for requests containing multiple related mutations.

Every write result should include a stable change ID, affected entity IDs, normalized effects, timestamp/version, whether undo is available, and a concise human-readable receipt. Reads and writes must be authorized against the resolved Planner Account; ChatGPT-provided identifiers are never sufficient authorization.

ChatGPT may ask for approval before writes based on app permissions, context, and risk, and may block especially risky actions. Therefore the earlier product rule "apply an unambiguous change immediately" can mean no **product-defined** confirmation dialog, but it cannot promise that ChatGPT will never show a host approval card.

## Authentication boundary

The current MCP authorization specification requires OAuth 2.1-style authorization-server discovery, protected-resource metadata, PKCE-capable flows, resource indicators/audience binding, and bearer-token validation for protected HTTP servers. OpenAI's implementation expects an OAuth 2.1-conforming MCP flow and recommends an established identity provider instead of custom auth.

Consequently, choosing Supabase, Auth0, Stytch, or another provider now would be premature. The HLD should first define the Planning Core's identity, tenant, scope, consent, and revocation boundaries. A later research ticket can compare managed providers against those requirements. Google can be the initial upstream login method without becoming the Planner Account's permanent identity model.

## Testing and distribution boundary

### Private testing

- ChatGPT Business and Enterprise/Edu currently have full MCP support, including write/modify actions, on ChatGPT web. Workspace admins/owners govern developer mode and publishing; Enterprise/Edu can further use RBAC.
- ChatGPT Pro can build/test Apps SDK apps and connect custom MCP in developer mode, but OpenAI's current developer-mode documentation limits Pro custom MCP to read/fetch permissions. It therefore cannot prove the complete write-heavy daily loop privately.
- OpenAI states MCP apps in this developer-mode path are web-only.
- Current official documentation does not establish private custom-MCP developer mode for Plus, Go, or Free.

Therefore the first end-to-end private prototype needs access to a Business or Enterprise/Edu workspace and an admin/owner. This is a human provisioning dependency and should use the project's `wizard` flow when execution begins.

### Public distribution

OpenAI documents a public plugin submission flow for MCP-only and MCP-plus-UI plugins: verified publisher identity, public production MCP URL, privacy/terms/support pages, accurate schemas and annotations, test cases, review, approval, and then publisher-controlled release to the universal Plugins Directory. Submission is not publication, and review timing is unspecified.

The directory is visible across plans, but OpenAI says actual install/invocation depends on the app, capability, plan, workspace, role, surface, and region. The current primary docs do **not** guarantee that this particular write-capable plugin will be usable by Free, Go, Plus, or Pro users after approval. Public consumer-plan availability must remain an explicit unknown until the submission/listing rules and a real approved listing can be tested.

## Required prototype validations

1. Whether ChatGPT reliably chooses the intended read/write tool across representative daily-loop phrasing.
2. Whether one atomic batch tool or several narrow calls produces safer, clearer multi-change behavior.
3. Exact host confirmation frequency for each write annotation and permission setting.
4. Whether a returned receipt remains understandable in text, inline UI, and later-turn references.
5. Whether conversational `undo` reliably passes the correct opaque change ID and handles stale/non-undoable receipts.
6. OAuth connection, refresh, revocation, account switching, scope escalation, and cross-account isolation.
7. UI availability and behavior on every targeted ChatGPT surface; developer mode is documented as web-only and Voice is unsupported.
8. Eligibility of a publicly approved write-capable plugin on each consumer subscription tier.

## Sources

- OpenAI, [Build an MCP server](https://developers.openai.com/plugins/build/mcp-server)
- OpenAI, [Authentication](https://developers.openai.com/plugins/build/auth)
- OpenAI, [Add UI to your MCP server](https://developers.openai.com/plugins/build/chatgpt-ui)
- OpenAI, [Developer mode and MCP apps in ChatGPT](https://help.openai.com/en/articles/12584461-developer-mode-and-full-mcp-connectors-in-chatgpt-beta)
- OpenAI, [Apps in ChatGPT](https://help.openai.com/en/articles/11487775-connectors-in)
- OpenAI, [Submit plugins](https://developers.openai.com/plugins/deploy/submission)
- Model Context Protocol, [Tools specification](https://modelcontextprotocol.io/specification/2025-11-25/server/tools)
- Model Context Protocol, [Authorization specification](https://modelcontextprotocol.io/specification/2025-11-25/basic/authorization)
