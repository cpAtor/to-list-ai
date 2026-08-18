# PRD: Personal Planning MVP

Status: ready-for-agent

## Problem Statement

The user wants to keep promises to himself and make visible progress even when energy or motivation is low. Conventional to-do applications require too much deliberate maintenance: the user must open the right screen, translate what happened into fields, and repeatedly reorganize plans when reality changes. They also tend to preserve the current list without preserving a trustworthy explanation of what happened to the plan over time.

The desired product must work as a small, ordinary Android planning application while also being controllable through Gemini or another Android voice assistant. The user should be able to invoke the external assistant from the operating system, speak naturally about what was done, what changed, what became blocked, or where a Task should move, and have those changes applied to the same structured state shown in the app. Without this external-assistant integration, the product is not sufficiently differentiated from existing to-do applications.

The first usable version must stay deliberately small. It must not become a habit platform, productivity scoring system, long-term life planner, or automated prioritization engine. Its purpose is to maintain Tasks, choose what belongs in My Day, preserve an honest dated record, and make conversational updates trustworthy.

## Solution

Build a local-first Android application centered on three normal surfaces:

- **Task Pool** contains active Tasks available for planning.
- **My Day** is the durable dated collection of Day Entries for Tasks planned on a particular date.
- **Task details** shows the Task's current state, Subtasks, dates, progress, and Task Timeline.

The user can manually create and update Tasks, add or complete Subtasks, add a Task to My Day, close it, move it to another My Day, return it to Task Pool, or archive it. These actions happen directly and immediately, with a lightweight Undo affordance. There is no End Day mode, automatic rollover, or required daily review ceremony.

Each Task has one identity. Planning it for a date creates a Day Entry rather than a Task copy. A Day Entry preserves what happened on that date through a Day Outcome: Planned, Completed, Moved to another day, Returned to Task Pool, Archived, or Not completed. When a Task moves, the previous Day Entry remains in history and the same Task continues through a new Day Entry. Day Progress remains a simple, unweighted count of Tasks completed on that date divided by all Tasks planned for that date.

Gemini or another Android voice assistant is an external control channel into the same application operations. When a request is unambiguous, the assistant applies it immediately and reports what changed through text or voice. A rich assistant card with Undo and Open Task is preferred when the platform supports it; ordinary text and voice confirmation is the required fallback. If the target or action is ambiguous, the assistant asks a concise follow-up before applying anything. The app itself contains no assistant chat, microphone prompt, or assistant Change Receipt surface; it simply refreshes to show the resulting state and Timeline.

The MVP is complete only when at least one real external-assistant path works on a supported Android device while the app is closed or another screen is visible. Because current Gemini integration options are capability-constrained, this must be proven through an early technical spike and real-device acceptance tests rather than assumed from documentation.

## User Stories

1. As the user, I want to open Task Pool and see all active Tasks, so that I know what work is available without searching across multiple systems.
2. As the user, I want archived Tasks excluded from the normal Task Pool, so that inactive work does not create clutter.
3. As the user, I want to create a Task with only a title, so that capture remains easy when my energy is low.
4. As the user, I want to edit a Task's title, so that the wording can stay accurate as my understanding changes.
5. As the user, I want to give a Task an optional Target Date, so that I can express when I would prefer to finish it.
6. As the user, I want to give a Task an optional Deadline, so that a real consequence is not confused with a preferred date.
7. As the user, I want Target Date and Deadline to remain visibly distinct, so that moving a plan does not silently weaken a real constraint.
8. As the user, I want a Task to have Open, In Progress, Blocked, or Completed status, so that its current work state is clear.
9. As the user, I want to mark a Task Blocked without losing partial progress, so that waiting does not erase what I already accomplished.
10. As the user, I want to add Subtasks to a Task, so that larger work can be represented as concrete pieces.
11. As the user, I want to edit or archive a Subtask, so that Task structure can change without destroying history.
12. As the user, I want to complete Subtasks individually, so that partial progress becomes visible.
13. As the user, I want completing the first Subtask to move an Open Task to In Progress, so that status follows observable work.
14. As the user, I want Task Progress calculated from completed active Subtasks, so that I never have to invent a percentage.
15. As the user, I want a Task with active Subtasks to become Completed only after all of them are complete, so that completion remains trustworthy.
16. As the user, I want a Task without Subtasks to be completed directly, so that small Tasks remain simple.
17. As the user, I want to open today's My Day, so that I can see what I intended to do on this date.
18. As the user, I want a new date to show an empty My Day by default, so that yesterday's unfinished work does not roll over automatically.
19. As the user, I want to add an active Task from Task Pool to My Day, so that I can choose today's work manually.
20. As the user, I want a Task to have at most one active current or future My Day placement, so that the plan does not imply duplicate work.
21. As the user, I want adding a Task to another day to preserve the same Task identity, so that its Subtasks, dates, and Timeline remain continuous.
22. As the user, I want My Day to show a simple completed-out-of-planned progress indicator, so that I can see progress without a productivity score.
23. As the user, I want Day Progress to be unweighted, so that the MVP does not make unsupported judgments about value or effort.
24. As the user, I want moving, returning, or archiving a Task to leave the dated denominator unchanged, so that the historical plan is not rewritten.
25. As the user, I want to complete a Task directly from My Day, so that ordinary progress requires little interaction.
26. As the user, I want to move an unfinished Task directly to another My Day, so that I can correct the plan whenever reality changes.
27. As the user, I want moved Tasks to retain completed Subtasks and Task Progress, so that partial work follows the same Task.
28. As the user, I want the earlier Day Entry to record that the Task moved and where it moved, so that the original day remains understandable.
29. As the user, I want to optionally record why a Task moved, so that meaningful plan changes retain their context without requiring prose every time.
30. As the user, I want to return a Task directly to Task Pool, so that it can remain active without being planned for a specific day.
31. As the user, I want the earlier Day Entry to show Returned to Task Pool, so that its disappearance from active work on that day is explained.
32. As the user, I want to archive a Task that is no longer needed, so that it leaves normal planning views without being destroyed.
33. As the user, I want the relevant Day Entry to show Archived, so that the dated record explains what happened.
34. As the user, I want a Task left unfinished when its date passes to show Not completed for that date, so that no automatic rollover is implied.
35. As the user, I want completing a Task on Thursday not to rewrite Tuesday as completed, so that each date remains historically honest.
36. As the user, I want to correct an inaccurate past Day Entry, so that mistakes in history can be fixed.
37. As the user, I want a correction to append history rather than erase the original event, so that the Task Timeline remains trustworthy.
38. As the user, I want manual close, move, return, and archive actions applied immediately, so that routine maintenance is fast.
39. As the user, I want a lightweight Undo after a manual change, so that immediacy does not make mistakes costly.
40. As the user, I want Undo to append a Timeline Event rather than delete evidence, so that history remains inspectable.
41. As the user, I want to open a Task Timeline, so that I can understand how the Task and plan changed over time.
42. As the user, I want the Timeline to record creation, progress, status, dates, Day movements, decisions, archival, corrections, and Undo, so that meaningful changes have context.
43. As the user, I want spoken context retained as a transcription and concise summary, so that the explanation behind an assistant update is recoverable.
44. As the user, I want the original transcription collapsed by default, so that Task details remain readable.
45. As the user, I want to search archived Tasks, so that removed work and its history can still be recovered.
46. As the user, I want recent or closely matching archived Tasks surfaced first, so that recovery remains practical as the archive grows.
47. As the user, I want to restore an Archived Task to active use, so that archival is reversible.
48. As the user, I want no destructive deletion in the MVP, so that low-energy or mistaken actions do not permanently erase my history.
49. As the user, I want to invoke Gemini through an Android OS gesture from outside the app, so that updating the plan does not require navigating the app.
50. As the user, I want Gemini to create a Task from natural speech, so that capture can happen while I am thinking aloud.
51. As the user, I want Gemini to update an existing Task from natural speech, so that I can explain what happened instead of translating it into fields.
52. As the user, I want Gemini to add, update, complete, or archive a Subtask, so that partial progress can be maintained conversationally.
53. As the user, I want Gemini to change Task Status, Target Date, or Deadline when I explicitly request it, so that course corrections can be made by voice.
54. As the user, I want Gemini to add, move, or return a Task relative to My Day, so that daily planning can be controlled externally.
55. As the user, I want Gemini to archive a Task when I say it is no longer needed, so that conversational cleanup remains recoverable.
56. As the user, I want Gemini to preserve explanations and decisions that I speak, so that the Task Timeline records why the plan changed.
57. As the user, I want Gemini to ask a concise follow-up when the target Task is ambiguous, so that it does not update the wrong work.
58. As the user, I want Gemini to ask before acting when part of a requested batch is unclear, so that partially understood speech does not create inconsistent state.
59. As the user, I want a multi-change assistant request applied atomically, so that the plan does not end in a half-updated state.
60. As the user, I want Gemini to distinguish success from failure in its response, so that I know whether the app actually changed.
61. As the user, I want Gemini to summarize every applied change through text or voice, so that speaking remains trustworthy without opening the app.
62. As the user, I want a rich assistant Task card when supported, so that I can inspect the changed fields and quickly open or undo the update.
63. As the user, I want ordinary text and voice confirmation to remain fully usable when rich cards are unavailable, so that the product does not depend on optional presentation APIs.
64. As the user, I want to say “undo that” through the assistant when supported, so that an external mistake can be reversed conversationally.
65. As the user, I want the app to refresh when an external update arrives while it is visible, so that the displayed state does not become stale.
66. As the user, I want the updated state visible when I open the app later, so that external actions and manual state never diverge.
67. As the user, I want the app to contain no duplicate assistant chat or microphone interface, so that Gemini remains an external channel rather than another mode to maintain.
68. As the user, I want the app to work locally and offline for manual planning, so that core access does not depend on connectivity or an account.
69. As the user, I want a full-data export, so that my durable history is not trapped on one installation.
70. As the user, I want to restore a full-data export, so that I can recover after reinstalling or changing devices.
71. As the user, I want export and restore to preserve Task identity, Day Entries, Subtasks, Timeline Events, archive state, dates, and spoken context, so that recovery is complete.
72. As the user, I want invalid or incompatible backup data rejected safely, so that restore cannot silently corrupt the plan.
73. As the user, I want the MVP to remain useful without Importance, Effort, capacity, or recommendation fields, so that maintaining the system stays easy.
74. As the user, I want future design work to improve styling and information hierarchy without changing the settled domain behavior, so that visual iteration remains possible.

## Implementation Decisions

- The first product is a native Android application designed for one person. Manual functionality is local-first and offline-capable; no account, server-owned AI inference, or cloud synchronization is required.
- The architecture will separate four high-level seams: planning behavior, Android screens, external-assistant capabilities, and local persistence/backup.
- Planning behavior will be expressed through application-level operations rather than being embedded in screens or assistant adapters. Manual UI and external assistants must call the same operations and produce the same state transitions.
- Core operations include creating and updating Tasks; adding, updating, completing, and archiving Subtasks; adding or moving a Task to My Day; returning it to Task Pool; changing Task Status; changing Target Date or Deadline; recording an explanation or decision; archiving and restoring a Task; correcting history; and undoing the latest reversible change.
- A Task has stable identity and current state. Planning a Task on a date creates a Day Entry referencing the Task; it does not clone the Task.
- A Task may have historical Day Entries on multiple dates but at most one active current or future My Day placement.
- Day Outcome is distinct from Task Status. Day Outcome records Planned, Completed, Moved to another day, Returned to Task Pool, Archived, or Not completed for one date. Task Status records Open, In Progress, Blocked, or Completed now.
- Opening a new calendar date creates or shows an empty My Day. It does not move unfinished work from earlier dates.
- A Planned Day Entry becomes Not completed when its date passes without another outcome. The Task remains active in Task Pool unless archived or completed.
- Moving a Task creates a new Day Entry at the destination and updates the earlier Day Entry to Moved to another day. Completed Subtasks and Task Progress remain on the Task.
- Returning a Task to Task Pool removes its active My Day placement while preserving the earlier Day Entry as Returned to Task Pool.
- Archiving a Task hides it from normal planning views, preserves all related history, and marks a relevant active Day Entry Archived. Restoration is supported; permanent deletion is not.
- Day Progress is completed Day Entries divided by every Day Entry originally planned for that My Day. It is unweighted. Movement, return, and archive do not remove entries from the denominator.
- Task Progress is completed active Subtasks divided by active Subtasks. A Task with Subtasks completes only when all active Subtasks complete. A Task without Subtasks has no artificial percentage.
- Completing the first Subtask moves an Open Task to In Progress. Blocked preserves Task Progress. Completing a Task records the completion date without rewriting earlier dates where it was not completed.
- Target Date and Deadline are optional and separate. Moving a Task between My Days does not automatically change either field.
- Manual close, move, return, archive, and correction actions apply immediately and expose a lightweight Undo. They do not show an assistant Change Receipt.
- Every meaningful mutation appends Timeline Events. Undo and correction append compensating events; they never erase earlier events.
- Reasons for moved, returned, or archived outcomes are optional. When a user supplies a reason conversationally, it is retained in the Day Entry and Task Timeline.
- Assistant requests apply immediately only when target and intent are unambiguous. Ambiguous target or action requires an external clarification turn before mutation.
- Multi-change assistant requests are atomic. The assistant result must identify success, clarification required, or failure and must describe each successfully applied change.
- The assistant adapter returns a structured result suitable for text/voice rendering. Rich cards with Undo and Open Task are optional presentation enhancements and cannot be required for correctness.
- The app contains no in-app Gemini chat, microphone prompt, or assistant receipt. When visible, it observes local state changes and refreshes the normal screen.
- Gemini integration is an MVP completion criterion, not a post-MVP enhancement. An early technical spike must select and prove a currently available Android invocation mechanism on supported hardware.
- Android AppFunctions is the strategic capability boundary because it models discoverable, typed local app functions, but current experimental/private-preview availability means it cannot be assumed as the only implementation route.
- App Actions or another currently available Android/Gemini integration may be evaluated as the initial adapter. Screen automation is not an acceptable reliability foundation.
- The minimum real-device assistant acceptance path must work while the app is closed or another screen is visible and must cover Task creation, Task update, completion, movement between My Days, return to Task Pool, archive, and text/voice confirmation. Rich cards are not required.
- Local persistence must support atomic operations, stable identity, queries for normal and archived views, historical Day Entries, chronological Timeline Events, and observation so visible screens refresh after external changes.
- Backup/export and restore are included in MVP. A full round trip must preserve all domain state and reject unsupported or malformed input without partially replacing working data.
- Styling, content hierarchy, choice placement, outcome badges versus separate sections, future-date picker presentation, and transitions require a focused design pass before production UI is finalized. Prototype styling is not production direction.
- Importance, Effort, capacity feedback, guided prioritization, and prioritization diagrams are deferred beyond MVP despite being explored in the planning prototype.

## Testing Decisions

- Tests will assert externally observable behavior through the highest available seam. They will not assert internal class structure, database table layout, Compose implementation details, or a particular assistant SDK.
- Planning behavior tests will send application operations and assert resulting Tasks, Subtasks, Task Status, Task Progress, Day Entries, Day Outcomes, Day Progress, archive visibility, and Timeline Events.
- Planning tests will cover stable Task identity across moves, at-most-one active future placement, no automatic rollover, fixed historical denominators, partial progress preservation, completion rules, optional reasons, date independence, correction, and compensating Undo events.
- Atomicity tests will prove that a failed multi-change request leaves all relevant state unchanged.
- Ambiguity tests will prove that unclear assistant targets or actions return clarification requirements without mutation.
- Android screen tests will exercise Task Pool, My Day, and Task details as complete screens against controlled local data. Tests will verify direct actions, normal/archived visibility, progress values, dated outcomes, collapsed transcription, and refresh after observed state changes.
- UI tests will avoid locking in styling, exact placement, badge versus section choices, or animations until the focused design pass resolves them.
- Assistant contract tests will run independently of Gemini. They will provide structured commands or natural-language-derived intents to the adapter boundary and assert structured success, clarification, failure, and change summaries.
- On-device acceptance tests will validate the chosen real Gemini/Android path on explicitly supported device and OS combinations. Documentation or mocked SDK success alone is insufficient.
- Real-device tests will cover invocation while the app is closed or another screen is visible, each minimum assistant action, text/voice confirmation, state visibility after opening, and live refresh when technically supported.
- Rich-card tests are conditional on selected platform support. Text/voice output is the cross-platform baseline.
- Persistence tests will use the public repository interface and cover process restart, archive queries, recent/close archive matching, chronological history, and observation of external mutations.
- Backup tests will perform full export/import round trips and compare observable domain state, including identity and history. Failure tests will prove malformed or incompatible input cannot partially overwrite working state.
- Since the repository currently contains no production application or prior automated test suite, there is no codebase test prior art to preserve. The prototypes are product-decision evidence, not reusable production test fixtures.

## Out of Scope

- Habits, hobbies, recurring routines, goals, projects, pursuits, and multi-year planning.
- Behavioral analytics, weekly/monthly/yearly insights, pattern detection, confidence scoring, productivity scoring, streaks, or achievement systems.
- Automatic recommendations, AI-selected My Day, AI-generated next actions, or behavioral coaching.
- Importance, Effort, capacity modes, capacity warnings, prioritization quadrants, RICE, numeric ranking, or automatic scheduling.
- Dependencies, blocker graphs, critical paths, contexts, timeboxing, planned/actual duration, and calendar optimization.
- Automatic rollover of unfinished Tasks.
- A dedicated End Day workflow, day-finalization state, or mandatory daily review.
- Automatic reminders and notifications.
- Account creation, cloud synchronization, collaboration, sharing, multi-user access, or cross-device live sync.
- Server-hosted AI inference or a custom in-app voice assistant.
- Permanent destructive deletion or a burn/delete mode.
- Production use of Gemini screen automation as the integration mechanism.
- Guaranteed rich assistant cards, assistant-side Undo buttons, or live foreground refresh where the selected Android/Gemini platform cannot support them.
- Final visual styling, detailed content placement, transitions, outcome badge/section choice, and date-picker interaction design; these require a dedicated design issue before production UI completion.

## Further Notes

- The canonical vocabulary is defined in `CONTEXT.md` and must be used by implementation issues and tests.
- Research found no verified existing product that combines natural conversational progress updates, structured plan mutation, inspectable history, normal manual Android use, and custom Gemini invocation.
- Android AppFunctions is strategically aligned but experimental, Android-version constrained, and not presently a dependable general launch assumption. The integration ticket must verify current platform access rather than relying on the research snapshot.
- The settled immediate-apply behavior intentionally supersedes the research-derived preview-before-apply recommendation. Trust is provided by external change reporting, clarification for ambiguity, atomic batches, durable Timeline Events, and Undo.
- The planning prototype validated guided Task selection with capacity feedback, but later simplification explicitly deferred that behavior beyond MVP.
- The Task-update prototype selected rich external assistant output when supported and text/voice confirmation as the required fallback.
- The dated-record prototype ultimately rejected the End Day workflow. Its durable Day Entry and direct-outcome learnings remain valid; its triage sequence and visual styling do not.
- Primary product sources are `CONTEXT.md`, `docs/research/`, and the three `prototype/*/VERDICT.md` files.
