# Define the provider-neutral Channel contract

Status: closed
Label: wayfinder:grilling
Mode: HITL
Assignee: codex/root
Parent: [Find the provider-independent Personal Planning MVP](../wayfinder-map.md)

## Blocked by

- [Establish the current ChatGPT Channel boundary](01-establish-chatgpt-channel-boundary.md)
- [Choose the high-level system design](02-choose-high-level-system-design.md)
- [Prototype the ChatGPT-first experience and PWA fallback](05-prototype-chatgpt-first-experience.md)

## Question

Which planning operations, structured results, clarification rules, capability declarations, receipts, Undo identifiers, errors, and authorization guarantees form the stable Channel contract, and which provider-specific enhancements belong outside it?

## Resolution

The stable contract is provider-neutral and operation-oriented. Every Channel uses the same Planning Operations and receives truthful structured outcomes; a Channel Adapter translates its interaction into those operations and projects the outcome into the Channel's presentation.

- The daily-loop surface covers Task Pool, My Day, Task Timeline, capture/create, update, complete, plan, move, return, archive, Subtask management, and Undo. Export, recovery, account administration, and settings remain PWA-first.
- Results use a compact, agent-friendly structure: a status, only the operation-specific data needed for the next decision, stable error codes where relevant, and a next action when clarification or recovery is required. ChatGPT receives this projection; the adapter renders user-friendly text and does not expose machine IDs by default.
- Ambiguous requests return clarification without writing. Multi-change requests are atomic: all operations validate and commit, or none do.
- Batch requests are a constrained list of typed operations, not a general-purpose DSL. Schema validation handles shape and types; the Planning Core handles semantic validation, ordering, authorization, conflicts, and atomic commit. Version-one batches do not add general expressions, loops, conditionals, or arbitrary dataflow.
- Applied mutations return a compact change summary, a machine-usable receipt reference, and Undo availability. Undo is itself a Planning Operation and remains subject to current authorization and conflict checks from any authorized Channel.
- Capabilities describe supported operations and interaction modes. Rich cards, buttons, voice, streaming, deep links, and other provider-specific presentation remain adapter concerns with typed/text fallback.
- The Planning Core derives the Planner Account from the authenticated token and server-side Channel Authorization. A Channel never supplies the account identifier. Authorization is checked on every operation, and errors do not disclose another account or resource.
