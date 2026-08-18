# Apply conversational Task and Subtask updates

Status: ready-for-agent
Type: AFK
User stories: 41–44, 51–59

## Parent

[Personal Planning MVP PRD](../PRD.md)

## What to build

Extend the external assistant contract across Task Status, Subtasks, Target Date, Deadline, explanations, and decisions. Each meaningful mutation appends Task Timeline evidence. Spoken updates retain a concise summary and collapsed original transcription. Ambiguous requests ask for clarification without mutation, and multi-change requests apply atomically.

## Acceptance criteria

- [ ] The assistant can change Task Status, Target Date, and Deadline when explicitly requested.
- [ ] The assistant can add, edit, complete, reopen, and archive a Subtask.
- [ ] The same Task Progress and completion invariants apply to manual and assistant actions.
- [ ] The assistant can record a supplied explanation or decision without inventing one.
- [ ] Meaningful changes append chronological Timeline Events.
- [ ] A conversational Timeline Event retains a concise summary and original transcription.
- [ ] Original transcription is collapsed by default in Task details and can be revealed.
- [ ] An ambiguous Task target returns a clarification requirement and makes no change.
- [ ] A partially ambiguous multi-change request makes no partial change.
- [ ] A valid multi-change request commits all changes atomically and reports each one externally.
- [ ] Contract tests do not depend on a live Gemini session.

## Blocked by

- [03 - Create and update a Task through the external assistant](03-assistant-create-update-task.md)
- [04 - Manage Task Status, Subtasks, and Task Progress](04-task-status-subtasks-progress.md)

