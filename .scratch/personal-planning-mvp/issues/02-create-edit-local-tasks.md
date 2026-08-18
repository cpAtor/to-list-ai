# Create and edit locally persisted Tasks

Status: ready-for-agent
Type: AFK
User stories: 1–7, 68

## Parent

[Personal Planning MVP PRD](../PRD.md)

## What to build

Deliver the first runnable Android application slice: Task Pool shows active Tasks; the user can create a Task with only a title, edit its title, set or clear an optional Target Date, and set or clear an optional Deadline. State persists locally across process death and device restart, and manual use works offline without an account.

## Acceptance criteria

- [ ] Opening the app shows Task Pool using the canonical domain language.
- [ ] A Task can be created with only a non-empty title.
- [ ] An existing Task title can be edited.
- [ ] Target Date can be independently set, changed, and cleared.
- [ ] Deadline can be independently set, changed, and cleared.
- [ ] Target Date and Deadline remain visibly and behaviorally distinct.
- [ ] Created and edited Tasks survive process restart.
- [ ] Manual Task Pool behavior works without network access or an account.
- [ ] Archived data is not yet exposed as destructive deletion.
- [ ] Screen-level and planning-behavior tests assert observable behavior rather than implementation structure.

## Blocked by

None - can start immediately

