# Validate the complete Gemini MVP on a real device

Status: ready-for-agent
Type: HITL
User stories: 49–67

## Parent

[Personal Planning MVP PRD](../PRD.md)

## What to build

Validate the complete product differentiator on supported real Android hardware. Exercise OS-level Gemini invocation while the app is closed, another screen is visible, and the app is foregrounded where supported. Verify every required assistant action, ambiguity behavior, atomicity, external reporting, Undo, persisted app state, and refresh. Record the supported release boundary honestly.

## Acceptance criteria

- [ ] The tested device, Android version, Gemini version/account requirements, permissions, language, and region are recorded.
- [ ] OS-level invocation works while the app is closed or another screen is visible.
- [ ] The assistant can create and update a Task.
- [ ] The assistant can change Task Status, Target Date, and Deadline.
- [ ] The assistant can add, update, complete, and archive a Subtask.
- [ ] The assistant can add or move a Task to My Day, return it to Task Pool, complete it, and archive it.
- [ ] The assistant preserves supplied explanations and spoken context.
- [ ] Ambiguous targets and actions trigger clarification without mutation.
- [ ] Multi-change requests are atomic and report every applied change.
- [ ] Text/voice output distinguishes success from failure and works without rich cards.
- [ ] Assistant Undo reverses the intended change and appends history.
- [ ] Opening the app after external actions shows identical persisted state.
- [ ] Foreground state refreshes after an external action where the selected platform supports it.
- [ ] Rich-card, Open Task, and assistant-side button availability are recorded as optional capabilities, not falsified as universal support.
- [ ] Any unsupported required action blocks MVP completion or is explicitly returned for product-scope reconsideration.

## Blocked by

- [05 - Apply conversational Task and Subtask updates](05-conversational-task-subtask-updates.md)
- [07 - Complete, move, and return Tasks](07-complete-move-return-tasks.md)
- [08 - Archive, find, and restore Tasks](08-archive-find-restore-tasks.md)
- [09 - Correct and undo changes](09-correct-undo-changes.md)
- [10 - Export and restore all local data](10-export-restore-local-data.md)
- [12 - Apply the approved visual design and accessibility](12-apply-design-accessibility.md)
