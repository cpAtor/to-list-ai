# Decide how the new direction supersedes the Android MVP

Status: closed
Label: wayfinder:grilling
Mode: HITL
Assignee: codex/root
Parent: [Find the provider-independent Personal Planning MVP](../wayfinder-map.md)

## Blocked by

- [Choose the high-level system design](02-choose-high-level-system-design.md)
- [Define Planner Account authorization and security boundaries](04-define-account-security-boundaries.md)
- [Prototype the ChatGPT-first experience and PWA fallback](05-prototype-chatgpt-first-experience.md)
- [Define the provider-neutral Channel contract](06-define-provider-neutral-channel-contract.md)
- [Set production data safety and account lifecycle requirements](07-set-data-safety-and-account-lifecycle.md)

## Question

Which existing Personal Planning PRD decisions and tickets remain authoritative, which are replaced by the hosted multi-Channel direction, and how should the Android/Gemini proof and negative evidence be retained without leaving two competing implementation plans?

## Resolution

The hosted multi-Channel Wayfinder map, `CONTEXT.md`, and its closed decisions are the only active product direction. The legacy Android PRD, issue sequence, debug environment, and Android-specific probe files are obsolete and have been removed from the repository; they must not be revived as a competing implementation plan.

- Preserve the settled domain behavior and vocabulary: Task Pool, My Day, Day Entries, Subtasks, Task Timeline, archive, Change Receipts, Undo, atomicity, and clarification for ambiguity.
- Supersede the native Android-first product, local-first source of truth, accountless operation, Gemini MVP completion criterion, Android invocation critical path, and the old Android implementation order.
- Native Android remains a possible later Channel Adapter after the hosted MVP, but it does not constrain the first MVP specification.
- Retain only the Android/Gemini evidence already captured in the active research and prototype documents where it informs future capability decisions. No legacy PRD or ticket is an active source.
