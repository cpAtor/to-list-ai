# Manage Task Status, Subtasks, and Task Progress

Status: ready-for-agent
Type: AFK
User stories: 8–16

## Parent

[Personal Planning MVP PRD](../PRD.md)

## What to build

Add a complete Task-detail slice for manual use. A Task has Open, In Progress, Blocked, or Completed status; can contain active or archived Subtasks; and derives Task Progress from completed active Subtasks. The completion rules must prevent a Task with unfinished active Subtasks from being marked Completed.

## Acceptance criteria

- [ ] Task details shows current Task Status, dates, and Subtasks.
- [ ] Task Status supports Open, In Progress, Blocked, and Completed.
- [ ] A Subtask can be added, edited, completed, reopened, and archived.
- [ ] Archived Subtasks are excluded from the active progress denominator without being destroyed.
- [ ] Completing the first active Subtask moves an Open Task to In Progress.
- [ ] Task Progress equals completed active Subtasks divided by active Subtasks.
- [ ] Blocking a Task preserves its existing Task Progress.
- [ ] A Task with active Subtasks cannot become Completed until all are complete.
- [ ] A Task without Subtasks can be completed directly and shows no invented percentage.
- [ ] State and progress survive process restart.

## Blocked by

- [02 - Create and edit locally persisted Tasks](02-create-edit-local-tasks.md)

