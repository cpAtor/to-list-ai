# Personal Planning

This context describes a personal planning system that helps one person decide what to do today and keep the plan aligned with what actually happens.

## Language

**Task**:
A unit of intended work that can be planned, updated, completed, or removed. A task may contain subtasks.
_Avoid_: Pursuit, commitment, to-do

**Subtask**:
A smaller unit of work within a task whose completion contributes to the task's progress.
_Avoid_: Child task

**Task Pool**:
The active Tasks available to be considered when planning a day. Archived Tasks are excluded.
_Avoid_: Backlog

**My Day**:
The durable dated collection of Day Entries for Tasks planned on a particular day. It preserves what happened on that date even when a Task continues elsewhere.
_Avoid_: Today list, daily backlog

**Day Entry**:
The dated record connecting one Task to one My Day, including its outcome and any supplied reason. Moving a Task preserves the earlier Day Entry while the same Task continues through a new Day Entry; it never creates a copy of the Task.
_Avoid_: Task copy, daily task

**Day Outcome**:
What happened to a Task on one My Day: Planned, Completed, Moved to another day, Returned to Task Pool, Archived, or Not completed. It describes dated history rather than the Task's current work state.
_Avoid_: Task Status, result score

**Task Progress**:
The proportion of a Task's active Subtasks that are complete. A Task with Subtasks can be completed only after every active Subtask is complete; a Task without Subtasks is either open or complete.
_Avoid_: Manually entered percentage

**Day Progress**:
The unweighted proportion of a My Day's Day Entries whose Tasks were completed on that date. Moving, returning, or archiving a Task does not remove its Day Entry from the denominator.
_Avoid_: Productivity score

**Task Timeline**:
The chronological history of what happened to a Task, including planning, progress, decisions, status changes, movement between days, and archival.
_Avoid_: Journal, activity feed

**Timeline Event**:
One meaningful occurrence in a Task Timeline. Once recorded it remains part of the history; an Undo or correction creates another Timeline Event. A conversational event may retain its transcription and summary while keeping those details collapsed by default.
_Avoid_: Progress journal entry, status note

**Plan Change**:
An intentional revision to planned work after new information or changed circumstances reveal that the existing plan no longer fits.
_Avoid_: Replanning event

**Change Receipt**:
A human-readable summary of changes the assistant applied, with a way to undo them.
_Avoid_: Confirmation screen, audit log

**Archived Task**:
A Task hidden from normal planning views but retained so its history can be recovered, searched, or consulted.
_Avoid_: Deleted task, trashed task

**Task Status**:
The Task's current work state: Open, In Progress, Blocked, or Completed. Completing the first Subtask moves an Open Task to In Progress; Blocked preserves any existing Task Progress.
_Avoid_: Visibility state

**Importance**:
The user's optional judgment of how much a Task matters, expressed as Low, Medium, or High. The assistant may propose Importance, but only visibly and subject to the user's correction.
_Avoid_: Priority score, inferred importance

**Effort**:
The optional qualitative estimate of work a Task may require: Unknown, Light, Moderate, or Heavy. It may be revised by the user or assistant and informs capacity without preventing a Task from being planned.
_Avoid_: Effort score, mandatory estimate

**Target Date**:
The preferred date for completing a Task. It expresses intent and may move when the plan changes.
_Avoid_: Soft deadline

**Deadline**:
The date by which a Task must be completed to avoid a real consequence.
_Avoid_: Target date, due date
