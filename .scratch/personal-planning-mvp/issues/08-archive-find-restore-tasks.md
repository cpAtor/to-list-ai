# Archive, find, and restore Tasks

Status: ready-for-agent
Type: AFK
User stories: 32–33, 45–48, 55

## Parent

[Personal Planning MVP PRD](../PRD.md)

## What to build

Add recoverable archival through manual and assistant channels. Archived Tasks disappear from normal Task Pool and active planning while retaining Task identity, Day Entries, Subtasks, dates, spoken context, and Timeline. A hidden archive surface supports search and restoration, with recent and closely matching Tasks favored.

## Acceptance criteria

- [ ] A Task can be archived manually or through the external assistant.
- [ ] Archiving removes the Task from normal Task Pool and active planning views.
- [ ] A relevant active Day Entry records Archived and remains in the dated record.
- [ ] Archiving retains Task fields, Subtasks, Day Entries, Timeline, and spoken context.
- [ ] The archive can be opened from a secondary rather than primary planning path.
- [ ] Archived Tasks can be searched by meaningful text.
- [ ] Recent or closely matching archived Tasks are surfaced before weaker matches.
- [ ] An Archived Task can be restored to Task Pool without losing history.
- [ ] No permanent deletion or clear-trash operation is introduced.
- [ ] Archive state survives restart and produces Timeline Events.

## Blocked by

- [05 - Apply conversational Task and Subtask updates](05-conversational-task-subtask-updates.md)
- [06 - Plan Tasks in dated My Day](06-plan-dated-my-day.md)

