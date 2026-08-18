# Research: conversational progress tracking with Gemini on Android

**Research date:** 2026-08-17  
**Question:** Is there already a product that lets a person speak naturally about work/life progress, updates the underlying plan, and lets the person inspect exactly what changed? What Android/Gemini integration path could support this without building a separate AI voice stack?

## Executive conclusion

There is no clear, verified off-the-shelf product in the reviewed sources that combines all of the desired pieces:

1. a low-pressure, back-and-forth progress check-in;
2. updates to tasks, plans, deadlines, habits, and direction;
3. a visible, inspectable “what changed” result and durable history; and
4. invocation from the Android Gemini assistant.

The market is split into useful slices. **Sunsama** is closest to the conversational task/planning experience; **Day One** is closest to conversational reflection with a reviewable saved artifact; **Todoist** and **TickTick** are strong voice-to-task capture products with previews; **Daylio** is strong on low-friction habit/mood tracking and long-term charts. None of the cited product docs describes a single experience that unifies these slices.

The corrected core should therefore be stated as:

> Speak naturally about what happened or what changed. The system proposes and applies structured updates, while showing a human-readable change summary and preserving an inspectable history of the decision, evidence, and resulting plan.

The product is also a normal Android app, not only an assistant endpoint: it needs a compact manual task/project list, editable state, and a detail view for each item where the user can inspect progress updates, evidence, decisions, next steps, deadlines, and history. Gemini should be an easier input path into that same state model.

For Android/Gemini, the most strategically aligned platform capability is **Android AppFunctions**: Android’s official docs explicitly describe local, OS-level functions that agents and assistants such as Gemini can discover and execute, including a task-management `createTask` example. However, AppFunctions is experimental, requires Android 16+, and Gemini integration is a private preview with only a limited set of apps/system agents able to complete the pipeline. It is not a dependable general-user launch path yet.

Today’s dependable Gemini options are narrower:

- Gemini’s official Connected Apps support Google Tasks, Google Keep, and selected manufacturer apps. Users can add, edit, show, or complete tasks through conversation and can use “Hey Google,” but the supported-app list is curated rather than an open third-party app contract.
- Standard Android App Actions expose app capabilities to Google Assistant through `shortcuts.xml`; the general Android documentation is framed around Assistant, while the current Gemini documentation does not promise that arbitrary third-party mobile App Actions will work with Gemini.
- Gemini screen automation is a beta fallback for selected shopping/travel apps on a small set of devices and countries. It is not an appropriate foundation for a reliability-sensitive task/history product.

## Existing products and what they prove

### Sunsama: closest to conversational planning plus visible state

Sunsama’s official manual says **Sunny** can create, edit, move, delete, complete, and reorganize tasks; plan a day; manage a backlog; align tasks with weekly objectives; and summarize completed work over a chosen time period. Sunny accepts typed or spoken input through a microphone. Its backlog “Braindump” turns free-form speech into tasks with channels, folders, and time buckets. The normal Sunsama workspace then exposes the task list, calendar, objectives, and prior day/week views.

This validates the interaction shape: conversation can be an easier input surface while the structured plan remains visible. Sunsama’s weekly review also makes completed work, time allocation, reflections, and past plans inspectable. However, the documented product is oriented toward professional daily planning and weekly objectives, not an open-ended personal progress record with explicit evidence, course-correction decisions, and multi-year direction. The docs also do not establish that Sunny is callable by the Android system Gemini assistant.

Sources: [Sunny AI Assistant](https://help.sunsama.com/docs/usage-guides/sunny/), [Backlog/Braindump](https://help.sunsama.com/docs/usage-guides/backlog/), [Weekly Review](https://help.sunsama.com/docs/usage-guides/weekly-objectives/weekly-review/), [Weekly Planning](https://help.sunsama.com/docs/usage-guides/weekly-objectives/weekly-planning/), [mobile app](https://www.sunsama.com/mobile) (accessed 2026-08-17).

### Regular Android UI: manual list plus an item detail page

The proposed product must remain useful if the user never invokes Gemini. A practical precedent is Notion’s database/page model. Notion’s official documentation says every database item is its own page: a database can show items in list/table/board/calendar/timeline views, while opening an item provides a page where additional text, images, and other content can be added. Notion’s task databases use status, assignee, and due-date properties; database pages can also have comments and comments attached to properties. This supports a compact list for orientation and a richer detail page for context and history.

Sunsama’s official task documentation provides a more focused precedent: a task has notes for organizing thoughts and progress, subtasks, planned time, actual time, channel, and completion state. Its task and daily views keep the current work visible, while prior-day/week views and reviews provide historical inspection.

These are **confirmed product facts**, not a recommendation to copy either interface wholesale. The **design inference** for this project is to use two linked surfaces:

- **List view:** title, status, next step, deadline, and a small “changed recently” indicator; manual add/edit/complete/reorder must work without voice or AI.
- **Detail view:** the current commitment/plan at the top, then a chronological stream of progress updates, evidence, decisions, proposed/accepted changes, next steps, deadlines, and links to related project/goal/habit items. A visible “What changed” card should summarize the latest update and let the user edit or undo it.

Sources: [Notion databases and pages](https://www.notion.com/help/intro-to-databases), [Notion database properties](https://www.notion.com/help/database-properties), [Notion task databases](https://www.notion.com/help/sprints), [Notion comments and property comments](https://www.notion.com/help/comments-mentions-and-reminders), [Sunsama task properties](https://help.sunsama.com/docs/usage-guides/tasks/creating-tasks/) (accessed 2026-08-17).

### Day One: closest to a conversational check-in that leaves a reviewable record

Day One’s **Daily Chat** is explicitly a guided AI conversation about the day. It asks follow-up questions, generates a journal entry, lets the user review and edit the draft before saving, and allows returning to the conversation later to add a new perspective. The product supports navigating to past dates and talking about yesterday, last week, or years ago. Its AI summaries and multi-entry summaries are designed to help a person see themes across time.

This is a strong precedent for “talk first, inspect the artifact second.” It preserves context, emotion, and meaning better than a conventional task capture flow. It does not, according to the cited docs, update a task plan, deadlines, habits, or commitments as structured objects. It is therefore a reflection/history component rather than the whole product.

Source: [Day One Daily Chat](https://dayoneapp.com/features/daily-chat/), [Day One AI features](https://dayoneapp.com/guides/ai-features/ai-features/) (accessed 2026-08-17).

### Todoist Ramble: excellent voice capture and live preview, explicitly not a conversation

Todoist’s current Android documentation describes **Ramble** as voice-to-task capture. It listens and transcribes in real time, shows tasks in a preview while the user is speaking, and supports spoken corrections such as “Actually, I meant…” and “Remove that.” Supported fields include task name, date/time, project, priority, section, label, deadline, and duration. The user confirms the preview before adding the tasks.

This is the clearest precedent for the corrected requirement’s **visible change preview**. The same document explicitly says Ramble is a “quick capture tool rather than a conversational assistant,” and recommends clearly stating each task. It does not model “what happened / what changed / should the plan change?” as a first-class check-in, nor does the cited Ramble page describe a decision/change history. Todoist’s separate Reporting feature does provide activity logs for added, edited, completed, uncompleted, and deleted tasks, so it demonstrates that a voice update and an audit/history surface can coexist—but they are separate concepts in the product.

Sources: [Todoist Ramble](https://www.todoist.com/help/articles/dictate-to-add-tasks-with-ramble-P1Raq7vVF), [Todoist Reporting](https://www.todoist.com/help/articles/view-reporting-in-todoist-oOra6D) (accessed 2026-08-17).

### TickTick: voice extraction with a review/save checkpoint

TickTick’s official AI Voice Add documentation says natural speech can be converted into one or more tasks; the system extracts title, date, time, list, tags, and priority; long voice notes can become a concise title plus a transcript in the task description; and each generated task can be reviewed, removed, or saved. The feature is mobile-only and has a monthly AI quota; it falls back to ordinary transcription if AI processing fails.

TickTick proves the value of a lightweight review checkpoint and retaining the original long-form context in a task description. The cited documentation does not describe multi-turn progress check-ins, explicit course correction, or an inspectable diff/history of task changes. Its MCP documentation also focuses on connecting AI tools such as ChatGPT and Claude, not Android Gemini system invocation.

Sources: [AI Voice Add](https://help.ticktick.com/articles/7444677039392555008), [TickTick AI features](https://help.ticktick.com/articles/7444685542580551680) (accessed 2026-08-17).

### Daylio: low-friction behavior tracking and long-term visibility

Daylio’s official site describes a two-tap daily entry using mood and activities, optional notes/photos/voice memos, calendar/list browsing, charts and correlations, goals, habits, achievements, and a “Year in Pixels” view. This is a strong precedent for the low-energy user: the data entry burden is tiny and the long-term view makes patterns visible.

Daylio does not provide the conversational AI update-and-plan mechanism in the cited sources. Its value for this project is the restraint of the input surface and the long-term behavior visualization, not its task orchestration.

Sources: [Daylio product overview](https://daylio.net/), [Daylio goals](https://daylio.net/faq/docs/daylio-faq/tutorials/setting-up-goals/) (accessed 2026-08-17).

## Android and Gemini integration options

### 1. Android AppFunctions — strategic target, not current production assumption

Android’s AppFunctions overview is unusually aligned with this product. It describes an Android platform API plus Jetpack library that lets apps act like local MCP servers. Apps expose functions as tools in an Android OS registry; authorized callers, including “agents, apps, and AI assistants like Google Gemini,” can discover and execute them. The docs require the `EXECUTE_APP_FUNCTIONS` permission and Android 16+.

The official examples include task management: a natural-language request such as “Remind me to pick up my package at work today at 5 PM” can be mapped to a `createTask` function with title, due time, and location. The docs also show app functions for creating, editing, and listing notes/tasks, and explain that function metadata/KDocs guide agent orchestration.

The constraints are decisive: AppFunctions is an experimental preview, the Gemini integration was in private preview as of May 2026, and only a limited set of apps/system agents can access the complete pipeline. Google offers an Early Access Program but says registration does not guarantee access. Therefore, design the app’s capability boundary around AppFunctions now, but do not make the first usable release depend on a Gemini AppFunctions launch being available to ordinary users.

Source: [Android AppFunctions overview](https://developer.android.com/ai/appfunctions) (page updated 2026-07-31; accessed 2026-08-17).

### 2. Gemini Connected Apps — currently usable, but curated

Google’s Gemini Help says users can connect apps and ask Gemini to use them in natural-language requests. On Android, the currently documented productivity set includes Google Workspace services such as Google Tasks and Google Keep, plus selected manufacturer apps such as Samsung Reminder/Notes and various device-specific note/calendar apps. Availability varies by device, country, language, account, and Gemini app.

The Google Tasks guide confirms the exact behavior relevant here: Gemini can add, edit, show, and mark tasks done; it can derive tasks from a conversation; users can undo through a confirmation notification or open the linked list below the response; and “Hey Google” can activate Gemini to use a connected app. This gives a useful immediate prototype path using Google Tasks/Keep as the visible state, but not a custom app with a custom progress model.

Google’s Connected Apps guide says custom third-party apps can currently be linked through an MCP server only for Gemini Spark tasks and only for users with Spark access. That is not the same as a general Android Gemini assistant integration.

Sources: [Gemini Connected Apps](https://support.google.com/gemini/answer/13695044?co=GENIE.Platform%3DAndroid&hl=en), [Gemini Tasks and reminders](https://support.google.com/gemini/answer/15230285), [Gemini notes and lists](https://support.google.com/gemini/answer/15230597?co=GENIE.Platform%3DAndroid&hl=en), [Gemini Live Connected Apps](https://support.google.com/gemini/answer/15274899?hl=en-Documentation) (accessed 2026-08-17).

### 3. Android App Actions — established Assistant mechanism, Gemini compatibility must be tested

Android’s general App Actions documentation says developers declare capabilities in `shortcuts.xml`, map voice requests to built-in intents (BIIs) or custom intents, and fulfill them by launching an Android activity or showing an Android widget. Google registers the capabilities when the app is uploaded through Play. This can support deep voice control and user-visible widgets, but the general guide consistently names Google Assistant.

A separate current Android guide for car apps explicitly says App Actions can be fulfilled by “Gemini or Google Assistant.” That proves Gemini/App Actions support exists in at least that constrained car-app surface; it does not establish equivalent support for arbitrary mobile productivity apps. Treat mobile Gemini invocation through App Actions as a compatibility hypothesis requiring a real-device test, not a guaranteed product contract.

Sources: [Google Assistant for Android / App Actions](https://developer.android.com/develop/devices/assistant/overview), [Build App Actions](https://developer.android.com/develop/devices/assistant/get-started), [App Actions for Cars](https://developer.android.com/develop/devices/assistant/cars) (accessed 2026-08-17).

### 4. Gemini screen automation — unsuitable as the core integration

Google documents screen automation as a beta feature in the Gemini Android app. It can perform multi-step tasks by interacting with a virtual phone environment and exposes live progress, stop, and take-control controls. At the time of research it was limited to selected apps, English/Korean, personal accounts, US/Korea, and specific newer Pixel/Samsung devices. It requires screen-automation permission per app and Google warns that Gemini can make mistakes and unexpected changes.

This is useful evidence that “speak, watch progress, intervene” is a compelling interaction pattern, but screen automation is not a stable developer-facing API for a task/history product. It also introduces a larger trust boundary because the assistant reads and clicks the app UI rather than invoking typed domain operations.

Source: [Gemini screen automation](https://support.google.com/gemini/answer/16940971?hl=en) (accessed 2026-08-17).

## Design implications for the proposed product

### The essential unit is a change record, not just a task

The user’s correction changes the product boundary. A check-in should produce two linked outputs:

1. **Current state:** the updated task/plan/goal/habit view, kept small enough to act on.
2. **Change record:** a plain-language, reviewable record of what was heard, what was changed, what was left unchanged, and why.

Example output after a spoken check-in:

```text
I heard: You spent 45 minutes setting up the project, but the API access is blocked.

Changed
- “Build import flow” → “Request API access from Sam”
- Deadline: Friday → removed (blocked by someone else)
- Next step: 20-minute request draft, tomorrow 10:00

Kept
- Goal: ship the import flow this month

Open question
- If access is not granted by Wednesday, switch to the CSV fallback.
```

The change record is what gives the user confidence that speaking produced a faithful update. It also becomes the durable material for later weekly/monthly reviews and multi-year pattern analysis.

### Separate evidence from interpretation

The app should not silently turn a conversation into an overconfident diagnosis. Store at least:

- **Observed:** what the user said happened;
- **Decision:** what the user explicitly chose or confirmed;
- **Proposal:** what the system suggested;
- **Commitment:** the resulting next action/deadline;
- **Unresolved:** uncertainty or missing information.

This is a design recommendation derived from the user’s stated goal and the reviewed products; it is not a feature claim about those products.

### Use a human-in-the-loop checkpoint for consequential changes

Todoist and TickTick both show a preview before committing voice-derived tasks. Reclaim’s current docs likewise stage AI-driven calendar changes in Preview Mode. This supports a compact confirmation step for the proposed app: after speaking, show a diff-like “Here’s what I’m changing” card with **Apply**, **Edit**, and **Keep as note**. Low-risk additions could be auto-applied if the user opts in; deadline changes, deletions, and plan pivots should default to review.

Source for the comparable staging behavior: [Reclaim 2.0 FAQ](https://help.reclaim.ai/en/articles/15280604-reclaim-2-0-faq) (accessed 2026-08-17).

### Start with a narrow “progress check-in” contract

For an initial prototype, expose only a few operations:

- `recordProgress` — append the spoken update as evidence to a goal/task;
- `completeWork` — record what was completed and optionally duration;
- `changeNextStep` — replace or add the next action;
- `setDeadline` — create or change a hard deadline, always showing the diff;
- `deferOrBlock` — mark a task blocked, waiting, or intentionally deferred;
- `showChanges` — return the latest change record and current state;
- `showHistory` — return a timeline of prior check-ins and decisions.

These operations map naturally to the AppFunctions model and also permit a local app UI, REST API, or temporary Google Tasks/Keep prototype before Gemini AppFunctions access is available.

### Build for Android system invocation, but keep the app useful without it

Implement the domain operations and visible change history first. Then add, in order:

1. Android app UI and microphone/voice input for direct use;
2. Android AppFunctions declarations and metadata for the future Gemini path;
3. App Actions/deep links only where real-device testing proves useful;
4. An export/import or web fallback so the history is never trapped behind one assistant integration.

Do not make an MVP depend on Gemini’s experimental AppFunctions pipeline. A direct Android app can still validate the hard product question: does a person feel more capable when their messy update becomes a faithful, inspectable change record?

## Confirmed facts vs. design inferences

### Confirmed in cited primary sources

- Sunsama has a voice-capable AI assistant, task/backlog/day planning, objectives, reviews, and prior-day/week visibility.
- Day One Daily Chat is a guided conversation that produces an editable journal entry and supports revisiting past dates.
- Todoist Ramble is available on Android, shows a live task preview, supports spoken corrections, and is explicitly a capture tool rather than a conversational assistant.
- TickTick AI Voice Add extracts tasks from speech, supports multiple tasks and long notes, and provides a review/save checkpoint.
- Daylio provides low-friction mood/activity entries, goals/habits, charts, and long-term views.
- Gemini Connected Apps currently support Google Tasks/Keep and selected manufacturer apps; users can ask Gemini to add, show, edit, or complete supported tasks and notes.
- Custom Connected Apps via MCP are currently documented for Gemini Spark tasks, with access/availability limits.
- Android AppFunctions are experimental, Android 16+, permission-gated, and intended for agents/assistants including Gemini; the end-to-end Gemini pipeline is private preview/limited.
- General Android App Actions are declared through `shortcuts.xml` and documented primarily around Google Assistant; the car-specific guide explicitly mentions Gemini.
- Gemini screen automation is beta, limited, permissioned, and not a stable domain API.

### Design inferences for this project

- The product should treat an inspectable change record as a first-class object alongside current state.
- Voice should be the easiest way to propose updates, not the only way to verify them.
- The initial domain should be narrower than “life operating system”: progress evidence, next step, deadline, blocked/deferred state, and history.
- AppFunctions is the correct architectural seam to prepare for, but not a current availability guarantee.
- The best near-term prototype can use a direct Android UI and optionally Google Tasks/Keep to validate spoken input plus visible change confirmation.
- The Android app’s manual list/detail experience is foundational; Gemini/AppFunctions should call the same domain operations rather than define a separate assistant-only data model.
- A Notion-like detail page is a useful shape precedent, but the product should keep its visible fields intentionally small and progress-oriented instead of exposing a general-purpose workspace.

## Open questions to verify before implementation

1. What Android version and Gemini/device/account combination will be the first target? AppFunctions requires Android 16+.
2. Is the user willing to enroll in Google’s AppFunctions Early Access Program, or must the first version work without it?
3. Does the user want the app to keep the full conversation/audio, or only the structured evidence and change record? This affects privacy, storage, and trust.
4. Should “Apply” be automatic for low-risk changes, or should every update require explicit confirmation?
5. Which long-term view is most valuable first: a timeline of course corrections, goal/commitment continuity, habit trends, or weekly/monthly summaries?
6. What is the smallest useful manual list/detail UI: one flat list, projects containing tasks, or goals containing projects and tasks?
7. Which detail-page sections should be always visible versus collapsed for a low-energy user (for example, evidence/history behind an expandable section)?

## Source index

All sources above are first-party product/developer documentation or official product pages. Accessed 2026-08-17. No secondary reviews were used to establish product or platform capabilities.
