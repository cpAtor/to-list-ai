# End-of-day prototype brief

> Three throwaway UI variants of the end-of-day flow, switchable via `?variant=A|B|C` on one local comparison page.

## Question

How should the user close today honestly and decide what happens next to unfinished work, without automatic rollover or a punitive feeling?

## Required scenario

Show a dated My Day containing:

- Two Completed Tasks that remain recorded today.
- One In Progress Task with partial progress.
- One Blocked Task with a visible blocker.
- One Open Task that was never started.

The prototype must let the user:

1. Review Day Progress and what actually happened.
2. Make an explicit choice for every unfinished Task: move to a chosen future day, return to Task Pool, or Archive.
3. Keep Completed Tasks on today.
4. Preview the resulting closed day and future plan before applying.
5. Apply the batch immediately from the preview and receive a Change Receipt with Undo.
6. See movement recorded in each affected Task Timeline.

## Shared constraints

- Mobile-first, single-file HTML, in-memory state only.
- No automatic rollover and no default assumption that tomorrow is correct.
- Moving a Task to another day removes it from today; Completed Tasks remain on completion day.
- Archive is recoverable, not deletion.
- The flow should acknowledge reality without scoring, shaming, streak loss, or celebratory pressure.
- Styling is throwaway; test sequence, choice burden, and information hierarchy.

## Variants

- **A — Triage queue:** decide one unfinished Task at a time, then review the complete plan. Refined direction: use clearly distinct outcome groups rather than a flat button grid. Primary outcomes are Schedule, Return to Task Pool, and Close Task; Archive is a quieter secondary action. Only after Schedule is chosen reveal quick dates such as Tomorrow, Day after tomorrow, Next week, and Pick date. The Timeline is never a destination; it records the result automatically. The review groups Tasks by outcome: Completed on the closing day, Scheduled for another day, Returned to Task Pool, and Archived. Label the closing-day record explicitly so it cannot be confused with a destination. Manual in-app planning produces a final day summary, not a Change Receipt; Change Receipts belong only to external assistant changes. Preserve the full-day summary and end with grounded achievement without scores or forced celebration.

### Variant A simplification correction

Do not combine reflection, Task editing, and rescheduling into one mandatory review. Split the experience into two moments:

1. **Review Tuesday:** a read-oriented factual record of everything planned, clearly distinguishing Completed, partial progress, Blocked, and not started. Day Progress is fixed as Completed Tasks divided by all Tasks planned for Tuesday; moving Tasks later never changes Tuesday's denominator. Individual Subtask progress is shown separately.
2. **Plan what's next (optional):** only after the review, let the user resolve any unfinished Tasks through the triage queue. The user may leave this step without resolving every Task. Scheduling/movement choices do not rewrite Tuesday's result.

The review must remain visually simple and must not group Tasks by future destination. Any destination preview belongs only inside the optional planning step.

### Variant A final correction

Replace the separate review concept entirely. The desired flow begins in the normal **My Day** view:

1. My Day always has one simple Day Progress bar at the top: closed Tasks out of all Tasks in that day. Avoid explanatory text.
2. Below it is the ordinary Task list with compact metadata and completion ticks; closed Tasks are subdued and struck through rather than celebrated loudly.
3. A quiet **End Day** action appears after the user's configured end-of-day time (use 5:00 PM in the prototype). It is available but not visually dominant.
4. End Day presents only unfinished Tasks, one at a time. For each, choose exactly one outcome: Move to Next Day, Move to Task List, Archive because it is no longer needed, or Close because it was completed.
5. After every unfinished Task has an outcome, show a simple confirmation view shaped like the My Day list. Highlight what was completed and label the selected outcome for every other Task. Do not show a progress bar or analytical review sections here.
6. The user says **Okay** once; only then is the batch applied. This is an ordinary manual confirmation, not a Change Receipt. Before Okay, choices remain editable.
7. After Okay, return directly to **My Day — Tuesday**. Do not show Applied, success, receipt, or final-summary interstitial. Tuesday is now the durable day record: completed Tasks appear closed; moved, returned, or archived Tasks remain visible with their outcome and recorded reason.

Do not add Subtask editing, date pickers, destination group dashboards, achievement copy, historical analysis, or Timeline UI to this End Day interaction. Those can exist elsewhere in the product but are not part of this prototype question.

### Companion external-assistant channel

The same End Day operation also has an external-assistant entry path. While My Day is visible, the user may invoke Gemini through the Android OS shortcut and naturally describe what happened and what should happen to unfinished Tasks. Gemini performs the same outcome choices, asks a concise follow-up only when necessary, and reports externally what it changed. The underlying My Day then refreshes. This is not an AI control inside the app: do not add an assistant button, chat, or receipt to My Day. Manual and assistant flows are two channels into the same state change.
- **B — Whole-day board:** see today and destination columns together; move Tasks directly, then preview.
- **C — Reflection then exceptions:** begin with a short factual day summary, propose returning unfinished work to the Task Pool, and require explicit edits only for Tasks going elsewhere.

## Evaluation

- Is it clear that nothing rolls over automatically?
- Can every unfinished Task be resolved with low effort?
- Does the preview make mistakes and overcommitment visible?
- Do Blocked and merely unfinished Tasks feel meaningfully different?
- Is the closed-day record understandable after changes are applied or undone?
