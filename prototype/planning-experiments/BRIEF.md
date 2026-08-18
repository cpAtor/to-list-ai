# Shared brief: planning-flow prototypes

## Question

How should one person move Tasks from the Task Pool into My Day when urgency comes from dates, Importance is personal, and Effort may be unknown?

These are throwaway, mobile-first UI experiments. They answer a design question; they are not production foundations.

## Product truths every variant must preserve

- The Android app is the visible source of truth; assistant actions affect the same state as manual actions.
- The user chooses My Day. The interface may clarify trade-offs but must not silently choose Tasks.
- A Task can have an optional Target Date, a consequential Deadline, optional Low/Medium/High Importance, and unknown Effort.
- Unknown values never block Task creation or planning.
- Adding or moving Tasks applies immediately and produces a Change Receipt with Undo.
- My Day progress is unweighted.
- The experience must remain usable in a low-energy moment.

Read `CONTEXT.md` for canonical terminology. Do not use Pursuit, commitment, to-do, backlog, priority score, or inferred importance as substitutes for the glossary terms.

## Identical sample Tasks

Use all six:

1. **Sketch the My Day planning flow** — Target Date: today; no Deadline; Importance: High; Effort: Unknown.
2. **Reply to Arun about the project** — Deadline: today at 4 PM; Importance: Medium; Effort: Unknown.
3. **Research Gemini app integration** — Target Date: tomorrow; Importance: High; Effort: Unknown.
4. **Book dentist appointment** — Target Date: Friday; Importance: Medium; Effort: Unknown.
5. **Organize project notes** — no date; Importance: Unset; Effort: Unknown.
6. **Walk for twenty minutes** — Target Date: today; Importance: Medium; Effort: Unknown.

## Required user journey

Each variant must let the user:

1. Enter planning from the Task Pool.
2. Understand what is time-sensitive and whether that comes from a Target Date or Deadline.
3. Inspect or change Importance without being forced to score every Task.
4. Leave Effort unknown if the variant supports Effort.
5. Select and deselect candidate Tasks.
6. Add the selection to My Day.
7. See the resulting My Day and a clear Change Receipt.
8. Undo the applied planning change.

All state is in memory. Surface the relevant current state after actions.

## Independent approaches

### A — No-effort planning

Do not ask for or visualize Effort. Use date-derived time pressure and optional user-controlled Importance. Explore whether the user can plan confidently without an Effort model.

### B — Guided coarse-effort planning

Use a step-by-step or conversational planning flow. Offer a small nonnumeric Effort vocabulary, but make Unknown prominent and valid. Minimize how many judgments the user must make.

### C — Capacity-oriented day building

Treat planning as assembling a day that feels feasible. Use a light/normal/heavy day or session-based capacity concept while allowing Effort to remain Unknown. Do not turn capacity into a productivity score.

The three approaches must be structurally different, not recolored versions of one layout.

## Success criteria

- The user can explain why a Task looks time-sensitive.
- The user can express personal Importance without tedious scoring.
- Unknown Effort does not block planning.
- Adding Tasks to My Day feels reversible and comprehensible.
- The resulting My Day and applied changes are visibly inspectable.
- The flow reduces decisions during a low-energy moment rather than becoming another system to maintain.

## Deliverables and ownership

Each owner writes only its assigned files:

- `variants/<letter>.html` — standalone interactive prototype, clearly marked throwaway.
- `variants/<letter>-findings.md` — assumptions, what the variant is testing, likely strengths, likely failure modes, and what feedback to seek from the user.

The main agent owns the later comparison route/switcher and any shared files. Do not edit the earlier `prototype/planning-flow-prototype/` draft.
