# Complete, move, and return Tasks

Status: ready-for-agent
Type: AFK
User stories: 25–31, 34–35, 38, 54, 56

## Parent

[Personal Planning MVP PRD](../PRD.md)

## What to build

Allow direct manual and assistant actions to complete a Task on its current My Day, move it to another My Day, or return it to Task Pool. Preserve one Task identity and partial Subtask progress. The earlier Day Entry records the outcome, destination, and any supplied reason. A date that passes with an unresolved Planned entry records Not completed without rolling the Task forward.

## Acceptance criteria

- [ ] A Task can be completed directly from My Day when its completion invariants are satisfied.
- [ ] Completion records Completed on the actual date and updates Day Progress.
- [ ] An unfinished Task can move to another date through manual or assistant action.
- [ ] Moving creates a destination Day Entry for the same Task identity.
- [ ] The source Day Entry remains and records Moved to another day plus destination.
- [ ] Completed Subtasks and Task Progress follow the Task after movement.
- [ ] Moving does not automatically alter Target Date or Deadline.
- [ ] A Task can return to Task Pool without an active planned date.
- [ ] The source Day Entry records Returned to Task Pool.
- [ ] A supplied outcome reason is preserved; manual reason entry remains optional.
- [ ] A Planned Day Entry becomes Not completed after its date passes without another outcome.
- [ ] Completing the Task later does not rewrite an earlier Not completed outcome.
- [ ] Movement and return do not remove the source entry from the Day Progress denominator.
- [ ] Manual actions apply immediately without an assistant receipt.

## Blocked by

- [05 - Apply conversational Task and Subtask updates](05-conversational-task-subtask-updates.md)
- [06 - Plan Tasks in dated My Day](06-plan-dated-my-day.md)

