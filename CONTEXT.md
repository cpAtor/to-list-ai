# Personal Planning

This context describes a personal planning system that helps one person decide what to do today and keep the plan aligned with what actually happens.

## Language

**Planner Account**:
The private ownership boundary containing one person's Personal Planning data and the external Channels they have authorized. A Planner Account is not shared with other people.
_Avoid_: Workspace, tenant, shared planner

**Channel**:
An authorized way for a person to view or change the same Planner Account, either manually or through an external AI provider. Channels may offer different presentation and interaction capabilities, but they do not change the meaning of planning operations.
_Avoid_: Separate app state, provider-specific planner

**Planning Core**:
The sole authority that validates and commits changes to Personal Planning data for every Channel. It owns planning rules, atomic changes, Timeline Events, Change Receipts, and Undo; Channels do not reproduce those responsibilities.
_Avoid_: Backend adapter, ChatGPT backend, PWA backend

**Channel Adapter**:
The provider-specific boundary that translates a Channel interaction into provider-neutral Planning Operations and presents the resulting data or Change Receipt using that Channel's capabilities. It holds no authoritative planning state or planning rules.
_Avoid_: Planning Core, separate planner

**Planning Operation**:
A versioned, provider-neutral query or command exposed by the Planning Core and used consistently by every Channel. It returns a truthful structured outcome without partial writes. The Planning Core authorizes each operation against its Planner Account rather than trusting the Channel itself.
_Avoid_: Provider action, UI event, direct database operation

**Agent Result**:
A compact structured outcome designed to give a Channel's language model only the information needed to understand what happened and choose its next action. It may contain operation-specific data, stable error codes, and machine references; the user-facing Channel decides which of those details to show.
_Avoid_: Full record dump, user-facing transcript

**Batch Operation**:
A single request containing multiple typed Planning Operations that either all commit or none commit. It is a constrained planning command, not a general-purpose programming language.
_Avoid_: Script, workflow engine

**Channel Authorization**:
The revocable permission for one verified external identity and Channel to access a specific Planner Account through explicitly granted capabilities. Daily planning capabilities may include reading planning data, changing planning data, and Undo; account administration and recovery remain outside an AI Channel Authorization. A Channel Authorization identifies the permitted account boundary; an account identifier supplied by a Channel does not.
_Avoid_: Trusted channel, database access, shared login

**Security Event**:
A minimal account-protection record of authentication, Channel Authorization, export, deletion, rejected cross-account access, or exceptional administrative activity. It contains enough evidence to investigate and recover from misuse without retaining provider conversations or sensitive planning-operation bodies.
_Avoid_: Conversation log, Task Timeline Event, full request log

**Account Export**:
A versioned, portable copy of one Planner Account's planning data that the owner can request through the PWA. It includes recoverable planning history but never credentials, tokens, provider conversations, or internal operational logs.
_Avoid_: Backup, database dump

**Backup Snapshot**:
A recovery copy of Planner Account data held for restoration under the documented retention schedule. It is an operational recovery mechanism, not the owner's portable export.
_Avoid_: Account Export, archive

**Channel Capability**:
An interaction feature supported by a Channel, such as rich presentation, voice, or conversational Undo. A supported Channel Capability is used by that Channel; when it is unavailable, the Channel falls back to typed planning operations and truthful text results.
_Avoid_: Optional feature to ignore, universal provider feature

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
A human-readable, Planner Account-owned summary of applied changes, with a way to undo them. It remains visible and undoable from any authorized Channel, subject to current authorization and conflict checks.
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
