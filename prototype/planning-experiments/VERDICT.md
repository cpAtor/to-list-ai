# Planning-flow prototype verdict

## Question answered

How should the user choose Tasks from the Task Pool and add them to My Day when urgency comes from dates, Importance is personal, and Effort may be unknown?

## Selected direction

Use **guided Task-by-Task selection** as the base interaction.

As Tasks are selected, show a lightweight representation of the day's **capacity filling up**. At the final preview, show the proposed My Day in a form that helps the user reconsider the whole plan, remove Tasks, and confirm what fits.

## What was learned from the variants

- Keep the one-Task-at-a-time decision structure from Variant B.
- Incorporate capacity feedback from Variant C during selection rather than requiring a separate capacity-first workflow.
- Preserve Unknown Effort as valid; selecting a Task must not require a confident estimate.
- The final preview is a planning checkpoint, not merely a confirmation screen.
- The user remains the decision-maker; the app visualizes the consequences of their choices.

## Deliberately unresolved

- Visual styling
- Content hierarchy and placement
- Exact capacity representation
- Exact Effort vocabulary or estimation method
- Detailed interaction behavior and transitions

Those require a later focused design pass. None of the current throwaway styling is selected for production.

## MVP scope correction

The guided Effort and live-capacity direction remains a validated future planning interaction, but it is **deferred beyond the first usable version**. MVP planning is limited to manually adding or moving Tasks between Task Pool and My Day. Importance, Effort, capacity feedback, and prioritization diagrams must not block delivery of the core Task model, dated My Day history, or external Gemini control.
