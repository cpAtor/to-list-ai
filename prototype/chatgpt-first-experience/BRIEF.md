# ChatGPT-first experience prototype

> Three throwaway cross-surface UI variants, switchable via `?variant=A|B|C`.

## Question

What should the complete daily Personal Planning journey feel like primarily inside ChatGPT, and when should rich in-chat UI, text, voice, deep links, or the responsive PWA carry each interaction?

## Assumptions under test

- ChatGPT is the primary Channel for typed daily planning.
- Truthful text results are the baseline; rich UI and assistant-side Undo are optional capabilities.
- ChatGPT Voice is not assumed to support the Channel, so voice users need typed ChatGPT or the PWA.
- The responsive PWA is the complete manual fallback and owns administration, export, recovery, and account settings.
- The prototype uses stubbed state only. It must not imply that a UI action is a production Planning Operation.

## Shared journey

Capture a Task, inspect the Task Pool, plan My Day, update Subtasks, complete or move a Task, and Undo a recent change. The visible state should make the Planner Account, My Day, Task Timeline, and Change Receipt boundaries understandable.

## Variants

- **A — Conversation-first:** typed ChatGPT is the main surface; text is sufficient for every daily action.
- **B — Rich result:** ChatGPT remains the interaction surface, but applied changes return a compact rich result with optional Undo and PWA deep links.
- **C — Progressive handoff:** ChatGPT handles quick commands while the PWA becomes the deliberate surface for inspection, history, and unsupported capabilities.

This is a design probe, not a capability claim. Validate provider behavior separately before implementation planning.

## Iteration note

The first pass was too dashboard-like and did not make ChatGPT interaction the primary surface. The current pass puts a visible user/assistant transcript and composer at the center of every variant; rich results are assistant-message attachments, and PWA access appears only as a deliberate assistant handoff.
