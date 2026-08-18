# Plan Tasks in dated My Day

Status: ready-for-agent
Type: AFK
User stories: 17–24

## Parent

[Personal Planning MVP PRD](../PRD.md)

## What to build

Deliver dated My Day planning from Task Pool. Adding a Task creates a Day Entry referencing the same Task. A Task has at most one active current or future My Day placement. A new date starts empty, with no automatic rollover. My Day shows unweighted Day Progress as completed Day Entries divided by every Task planned for that date.

## Acceptance criteria

- [ ] Opening the app can show My Day for the current date.
- [ ] A new date starts with no automatically moved Tasks.
- [ ] An active Task can be added from Task Pool to a chosen My Day.
- [ ] Planning creates a Day Entry and does not copy the Task.
- [ ] Task edits and Subtask progress are identical from Task Pool, My Day, and Task details.
- [ ] A Task cannot have more than one active current or future My Day placement.
- [ ] My Day displays completed Tasks out of all Tasks planned for the date.
- [ ] Day Progress is unweighted.
- [ ] Day Entries and Day Progress survive restart.
- [ ] Importance, Effort, capacity, and recommendation behavior are absent from this MVP slice.

## Blocked by

- [02 - Create and edit locally persisted Tasks](02-create-edit-local-tasks.md)

