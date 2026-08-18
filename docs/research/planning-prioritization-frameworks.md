# Research: Planning and prioritization for a personal My Day planner

**Research date:** 2026-08-17  
**Scope:** First-party or high-trust sources only. This note evaluates planning and prioritization methods for a personal day planner that can be updated conversationally but must also expose the resulting state, rationale, blockers, and history in a normal Android UI.

## Executive conclusion

No single framework is a good default for every level of this product. A low-burden My Day experience should combine a few deliberately narrow jobs:

1. **Hard constraints first:** show fixed commitments, real deadlines, available capacity, and dependency/blocker state.
2. **One lightweight choice:** help the user select the next meaningful action rather than asking them to numerically rank everything.
3. **Fit the action to the moment:** use a coarse effort/time band and, optionally, an energy/context fit.
4. **Keep the reasoning visible:** show why an item was surfaced, what was deferred, what is blocked, and what changed after a voice update.

This is a product design inference, not a claim that any source prescribes this exact combination. The sources support the component ideas independently: Eisenhower distinguishes urgency from importance; impact/effort methods expose trade-offs; Sunsama demonstrates capacity-aware daily planning; Asana models dependency order; and GTD reduces work to clearly defined next actions supported by regular review.

For an MVP, avoid making the user score every task. Store only the fields needed to make the recommendation explainable: `status`, `next_action`, optional `importance`, optional **real** deadline, optional effort band, `blocked_by`/`blocking`, and the user’s current available capacity. Preserve a short decision/change record so a voice update can be inspected and corrected.

## At-a-glance comparison

| Method | Required inputs | Produced recommendation/order | Hidden assumptions | Main failure mode | MVP treatment |
|---|---|---|---|---|---|
| Urgent/important (Eisenhower-inspired) | Urgency, importance, and the user’s definition of both | Do now, schedule, delegate, or drop/avoid — the four action buckets are a common design interpretation | Urgency and importance can be judged separately; the user has enough information to judge them | Everything becomes “urgent”; importance is confused with personal guilt or external pressure | Keep two optional flags and use them only as a tie-breaker; do not force four-quadrant classification |
| Impact/effort matrix | Expected impact/outcome and relative effort | Quick wins, major bets, fill-ins, or costly low-value work | Impact can be estimated; effort is comparable across items | False precision and attractive-but-nonessential “quick wins” crowd out commitments | Use for backlog/project review, not as the sole daily sorter; allow coarse low/medium/high values |
| RICE | Reach, impact, confidence, effort | A numeric score for comparing initiatives | Reach and confidence are meaningful for a personal task; estimates are comparable | Score theater, subjective numbers, and ignoring dependencies | Exclude from daily MVP; possibly use later for a large project/idea backlog |
| Capacity/timeboxing | Available work time, task estimates, calendar/commitments, and a deferral rule | A feasible day plan, workload warning, and a place for overflow | Estimates are good enough; not all free time should be filled; capacity changes | Overcommitment, brittle plans, and “planning” replacing work | Use optional time bands, a daily capacity budget, and explicit defer/overflow actions |
| Dependencies/blockers | `blocked_by`, `blocking`, completion/state changes, and optionally due-date changes | An actionable order or a waiting state with the predecessor/unblocker | Relationships are maintained; a blocked task cannot be advanced directly | Stale or hidden dependencies; blocked work still appears as actionable | Add simple links and a visible “blocked by” explanation; do not build a full project network first |
| GTD next action + review | Desired outcome/project, a concrete next action, context, and periodic review | The next physically actionable step, organized for the current context | Projects can be clarified; the next action is small enough to start | Vague “next actions,” review burden, and lists that become another obligation | Make `next_action` first-class; offer a one-tap “smallest next step”; keep review lightweight and optional |

## 1. Urgent versus important: an Eisenhower-inspired filter

### Confirmed source facts

In a 1954 address, Dwight D. Eisenhower said: “I have two kinds of problems, the urgent and the important. The urgent are not important, and the important are never urgent.” The [American Presidency Project transcript](https://www.presidency.ucsb.edu/documents/address-the-second-assembly-the-world-council-churches-evanston-illinois) is the primary transcript for that statement. The [Eisenhower Presidential Library’s quotes page](https://www.eisenhowerlibrary.gov/eisenhowers/quotes) also records his later statement that “Plans are worthless, but planning is everything.”

The familiar four-quadrant rules — do, schedule, delegate, and eliminate — are a later management interpretation of separating urgency and importance. The cited speech does **not** by itself establish that exact matrix or those four rules, so the product should describe this as an “urgent/important filter,” not overclaim historical authorship.

### Inputs

- Is this time-sensitive now, or does it have a real consequence date?
- Does it materially advance a personally important outcome?
- Optional: why is it urgent or important (commitment, health, another person, project outcome)?

### Produced recommendation

The app can use the two judgments to produce a coarse action suggestion: act today, schedule deliberately, ask for help/delegate, or remove/park. That four-way output is a design inference inspired by the distinction, not a confirmed rule from Eisenhower’s speech.

### Hidden assumptions

- The user can tell the difference between “important to me” and “loud or emotionally urgent.”
- The app knows whether a deadline is real or merely an aspirational date.
- “Delegate” or “drop” is actually available to a personal user; often it is not.

### Failure modes

- If every item is marked urgent, the filter produces no prioritization.
- A user with low energy may interpret “important” as a moral judgment and feel worse when they cannot act.
- Quadrants hide effort, available time, and dependencies. An important task that is blocked is not necessarily today’s action.
- A synthetic due date can create false urgency and eventually erode trust.

### MVP simplification

Use `real_deadline` and `important` as optional fields, plus a visible reason. Do not require a quadrant for task creation. When an item is otherwise tied, surface the one with the nearer real deadline or higher importance. Treat “delegate/drop” as explicit user actions, not automatic recommendations.

## 2. Impact/effort methods

### Confirmed source facts

Atlassian’s [prioritization handbook](https://www.atlassian.com/software/jira/product-discovery/resources/handbook/prioritization) describes an impact-versus-effort matrix as a way to prioritize based on potential impact and required effort, identify quick wins and big bets, and structure a prioritization conversation. It also describes RICE as Reach, Impact, Confidence, and Effort, and warns that numeric ratings are subjective and require aligned definitions. The handbook recommends choosing a method appropriate to the situation and notes that more complex methods such as WSJF can be overkill for many teams.

Atlassian’s [prioritization matrix play](https://www.atlassian.com/team-playbook/plays/prioritization-matrix) asks participants to capture a work item’s description, expected outcome, effort, risks, and dependencies before placing it against urgency and impact. It advises recording and communicating the reasons behind decisions. Its suggested capacity percentages are team-specific guidance and should not be transferred to one individual as a universal rule.

The [Intercom RICE article](https://www.intercom.com/blog/rice-simple-prioritization-for-product-managers/) is the original first-party description of RICE from its product organization. It identifies Reach, Impact, Confidence, and Effort as the factors and explicitly notes that dependencies can force a lower-scoring project to happen first.

### Inputs and outputs

**Impact/effort matrix**

- Inputs: expected outcome/impact and relative effort, usually on coarse scales.
- Output: a visual ordering such as quick wins, big bets, lower-value fill-ins, and costly low-value items.

**RICE**

- Inputs: expected reach, impact, confidence in the estimates, and effort.
- Output: a comparative score, normally used to rank initiatives rather than tiny actions.

### Hidden assumptions

- Impact is predictable enough to compare across different work.
- Effort estimates use a shared scale and are not just a guess dressed as a number.
- Reach and confidence have useful meanings for the user’s personal life. For many personal tasks, “reach” is not a meaningful input.
- The ranking is allowed to be overridden by deadlines, dependencies, or values.

### Failure modes

- Numeric scores create false objectivity and add cognitive load at the exact moment the user needs help starting.
- High-impact work can remain permanently deferred because it is effortful, while quick wins consume attention.
- A matrix does not express sequence: a low-scoring prerequisite may have to happen before a high-scoring outcome.
- RICE is optimized for comparing a set of initiatives; applying it to every daily action turns capture into spreadsheet maintenance.

### MVP simplification

Use impact/effort only at the project or backlog level, with `low`, `medium`, and `high` values. Make both fields optional and explain them in plain language. Do not implement RICE scoring in My Day. If a later backlog view needs ranking, show the inputs and allow manual override; never hide the reason behind a single score.

## 3. Capacity-aware daily planning and timeboxing

### Confirmed source facts

[Sunsama’s planned and actual times guide](https://help.sunsama.com/docs/usage-guides/tasks/planned-and-actual-times/) describes assigning planned time to tasks, summing those estimates into a daily workload, tracking actual time, and warning when the planned workload exceeds a threshold.

Its [daily planning guide](https://help.sunsama.com/docs/usage-guides/daily-planning/) describes a guided routine that reflects on the previous day, adds tasks, checks predicted workload against a configured threshold, defers overcommitted work, and timeboxes tasks. Sunsama’s [account setup guide](https://help.sunsama.com/docs/getting-started/setting-up-your-account/) emphasizes choosing today’s essential tasks, estimating their planned times, and recognizing that not all available hours should be planned. Its [task basics guide](https://help.sunsama.com/docs/getting-started/basics/task-basics/) documents task notes, progress, planned time, actual time, subtasks, and channels.

These are product precedents, not evidence that one threshold or planning ritual is right for everyone. They do provide a concrete example of a personal planner treating capacity as a constraint rather than assuming that every free hour is available.

### Inputs

- Available capacity for the day, ideally after fixed commitments and breaks.
- Optional effort or duration estimate per task.
- Fixed events or hard deadlines.
- A rule for overflow: defer, split, renegotiate, or leave in backlog.
- Optional actual time, if the user wants learning from estimates.

### Produced recommendation

Produce a feasible “today” set and a workload indicator. If the set exceeds capacity, identify the overflow and offer a specific action: defer, reduce scope, split into a next action, or renegotiate a deadline. Timeboxing can turn a selected task into a bounded session, but it should not be presented as a promise that the work will finish.

### Hidden assumptions

- Duration estimates can be made without excessive friction.
- Capacity is not identical to calendar availability; interruptions, recovery, and basic needs matter.
- The user benefits from a warning rather than interpreting it as failure.
- Plans can change without the system treating the change as noncompliance.

### Failure modes

- Overly precise estimates make planning feel like time accounting.
- Filling the entire day leaves no room for uncertainty or low-energy periods.
- A missed estimate can become a self-worth signal instead of useful feedback.
- Automatically moving tasks can silently change commitments; the user needs to see what moved and why.

### MVP simplification

Use optional effort bands (`5–15 min`, `15–45 min`, `45+ min`) rather than minutes. Let the user set a broad daily capacity such as “light,” “normal,” or “high,” or skip it. Show a small set of recommended actions plus overflow; preserve the current plan until the user accepts a defer/split change. Actual-time tracking can wait until the user asks for it.

## 4. Dependencies and blockers

### Confirmed source facts

[Asana’s task-dependencies documentation](https://help.asana.com/s/article/task-dependencies?nocache=https%3A%2F%2Fhelp.asana.com%2Fs%2Farticle%2Ftask-dependencies%3Flanguage%3Dpl) defines dependencies as relationships that determine order: a task can be marked as blocked by another task or as blocking another task. It describes separate “Blocked by” and “Blocking” fields, multiple dependencies, and notifications or detail-pane indicators when a predecessor is completed or its due date changes.

Atlassian’s [prioritization matrix play](https://www.atlassian.com/team-playbook/plays/prioritization-matrix) also includes risks and dependencies among the information to capture before prioritizing work.

### Inputs

- A relationship: “this task is blocked by that task” or “this task blocks that task.”
- State of the predecessor and, if relevant, its date.
- The user’s available action while waiting: follow up, prepare, or switch to another task.

### Produced recommendation

Do not rank a blocked task as if it were immediately actionable. Show the predecessor, its state, and a next unblock action. If the predecessor is complete, surface the now-unblocked task. If a date or state changes, make the resulting recommendation change visible.

### Hidden assumptions

- The user will maintain the relationship or tell the app about it conversationally.
- Dependencies are relatively stable and simple enough to explain in one sentence.
- A dependency is a real constraint, not merely a preference or excuse to postpone.

### Failure modes

- Stale links create phantom blockers or hide genuinely blocked work.
- A chain of dependencies can make the daily view unreadable.
- A task may be blocked externally but still have useful preparation work; a binary “blocked” state can hide that distinction.

### MVP simplification

Support a small number of explicit links and a human-readable explanation: “Waiting for X.” Add `blocked_by`, `blocking`, and `waiting_next_step`; do not build automatic critical-path scheduling. In the detail view, distinguish “blocked,” “waiting,” and “preparation available.”

## 5. Low-energy fit: GTD’s next action and review loop

### Confirmed source facts

The official [Getting Things Done (GTD) overview](https://gettingthingsdone.com/insights/) describes five activities: Capture, Clarify, Organize, Reflect, and Engage. GTD’s official [next-actions and projects article](https://gettingthingsdone.com/2020/06/the-gtd-approach-to-linking-next-actions-and-projects/) explains that a project should have a clearly defined next action and that next actions can be organized by context rather than kept only as an undifferentiated project list. The official [Natural Planning Model article](https://gettingthingsdone.com/2024/11/the-natural-planning-model/) describes defining purpose/principles, envisioning the outcome, brainstorming, organizing, and identifying next actions.

The [GTD sample paper organizer](https://store.gettingthingsdone.com/wp-content/uploads/2025/04/GTD_Paper_Organizers_SAMPLE.pdf) presents review categories such as Next Actions, Waiting For, Someday/Maybe, Projects, and project support, and cautions that indiscriminate due dates can undermine trust. These sources describe a method, not a clinical intervention; “low-energy suitability” below is a product inference.

### Inputs

- The desired outcome or project, if the work is larger than one action.
- One concrete, observable next action.
- Optional context, such as phone, home, computer, or another person.
- A light review habit to notice stalled projects and missing next actions.

### Produced recommendation

Translate “work on X” into the smallest visible action that can be started now. When energy or context is low, show an action that fits rather than requiring the user to re-plan the entire project. During review, identify projects with no next action, waiting items that need follow-up, and completed work.

### Hidden assumptions

- “Next action” can be made concrete without doing the whole planning exercise first.
- The user can tolerate a periodic review; review itself can become a burden.
- Context labels help the user more than they add maintenance.

### Failure modes

- “Think about,” “make progress on,” and similar phrases are not executable next actions.
- A long next-action list still overwhelms a low-energy user.
- Context categories and weekly reviews can become a second system to maintain.
- The method does not itself choose among several valid next actions; values, deadlines, capacity, and dependencies are still needed.

### MVP simplification

Make `next_action` a first-class field and offer a voice/UI transformation from a vague update into a proposed smallest step. Keep context optional and use only a few user-defined contexts. A review can initially be a simple “stalled items” screen rather than a full weekly ritual. Never turn a missed review into a failure state.

## Recommended MVP composition (design inference)

The following is a proposed product shape derived from the source comparison; it is not a source-prescribed framework:

1. **Capture conversationally.** The user can say what happened, what changed, what is blocked, and what they intend next.
2. **Propose a structured change.** Extract only fields supported by the conversation: progress/evidence, current state, next action, deadline change, blocker, decision, or open question.
3. **Show the change before or immediately after applying it.** Present “Before → After,” the reason/quoted evidence, and an undo/edit action. This is essential for trust when voice changes the system.
4. **Build My Day from constraints.** Exclude completed and blocked items; respect real deadlines and dependency order; compare effort bands with today’s capacity.
5. **Use lightweight tie-breakers.** Use urgent/important flags and impact/effort only when multiple actions fit. Do not require numeric scores.
6. **Offer a smallest next action.** If the user says “I need to work on the project,” propose one concrete step and let them accept or revise it.
7. **Keep history inspectable.** Under each item, show the current commitment, progress/evidence, decisions, next steps, deadlines, blockers, and a chronological change history.

### Candidate recommendation order

When generating a My Day recommendation, the product could use this order:

1. Fixed commitments and real deadlines.
2. Unblocked prerequisites for important outcomes.
3. Actions that fit the user’s stated capacity and current energy/context.
4. Important work with meaningful progress potential.
5. Low-effort useful work as an optional confidence-building fallback.
6. Everything else stays visible in backlog/overflow with a clear reason.

The sixth-order algorithm and “confidence-building fallback” are product inferences. They should be tested with the user rather than presented as objective productivity truth.

## Confirmed facts versus design inferences

**Confirmed or directly documented:**

- Eisenhower’s cited distinction is urgency versus importance; the modern four-quadrant action rules are not established by the cited speech.
- Atlassian documents impact/effort prioritization, RICE factors, subjective scoring, dependencies/risks as prioritization inputs, and the need to communicate rationale.
- Intercom documents RICE and notes that dependencies can override score order.
- Sunsama documents planned/actual time, workload thresholds, daily planning, deferral, and timeboxing as product behavior.
- Asana documents explicit “blocked by” and “blocking” relationships and state/date updates.
- GTD documents capture/clarify/organize/reflect/engage, next actions, project outcomes, contexts, and review categories.

**Design inferences for this project:**

- Hard constraints should outrank soft scores in a personal My Day view.
- A voice update should produce a visible proposed/applied change record with undo/edit.
- Coarse effort bands and optional energy/context fit are preferable to mandatory numeric scoring for a low-energy MVP.
- Dependencies should produce a waiting state plus an unblock action, not merely a lower priority score.
- A compact list plus an inspectable item detail/history view is the appropriate normal Android UI companion to conversational updates.

## Open questions for product validation

- What is the smallest amount of information a user can provide by voice before a proposed change feels trustworthy?
- Should daily capacity be a time budget, a light/normal/heavy mode, or inferred from recent behavior with explicit confirmation?
- Does the user want the app to suggest a next action, or only record what they say?
- Which “real deadline” sources are authoritative: manually entered dates, calendar commitments, another person’s commitment, or all of these with different labels?
- How should the app represent useful preparation while a project is blocked?
- Does an energy tag help the user choose, or does it create another judgment they must make?

## Sources (all accessed 2026-08-17)

- [American Presidency Project — Address at the Second Assembly of the World Council of Churches (1954)](https://www.presidency.ucsb.edu/documents/address-the-second-assembly-the-world-council-churches-evanston-illinois)
- [Eisenhower Presidential Library — Eisenhower Quotes](https://www.eisenhowerlibrary.gov/eisenhowers/quotes)
- [Atlassian — Prioritization: A handbook](https://www.atlassian.com/software/jira/product-discovery/resources/handbook/prioritization)
- [Atlassian Team Playbook — Prioritization matrix](https://www.atlassian.com/team-playbook/plays/prioritization-matrix)
- [Intercom — RICE: Simple prioritization for product managers](https://www.intercom.com/blog/rice-simple-prioritization-for-product-managers/)
- [Sunsama Help — Planned and actual times](https://help.sunsama.com/docs/usage-guides/tasks/planned-and-actual-times/)
- [Sunsama Help — Daily planning](https://help.sunsama.com/docs/usage-guides/daily-planning/)
- [Sunsama Help — Setting up your account](https://help.sunsama.com/docs/getting-started/setting-up-your-account/)
- [Sunsama Help — Task basics](https://help.sunsama.com/docs/getting-started/basics/task-basics/)
- [Asana Help — Task dependencies](https://help.asana.com/s/article/task-dependencies?nocache=https%3A%2F%2Fhelp.asana.com%2Fs%2Farticle%2Ftask-dependencies%3Flanguage%3Dpl)
- [Getting Things Done — Insights](https://gettingthingsdone.com/insights/)
- [Getting Things Done — The GTD approach to linking next actions and projects](https://gettingthingsdone.com/2020/06/the-gtd-approach-to-linking-next-actions-and-projects/)
- [Getting Things Done — The Natural Planning Model](https://gettingthingsdone.com/2024/11/the-natural-planning-model/)
- [GTD Paper Organizers — Sample PDF](https://store.gettingthingsdone.com/wp-content/uploads/2025/04/GTD_Paper_Organizers_SAMPLE.pdf)
