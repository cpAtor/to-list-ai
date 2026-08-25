# Existing ChatGPT options for the Personal Planning daily loop

Researched 2026-08-20 against the current OpenAI Plugin Directory and official OpenAI product documentation.

## Question

Is there an existing ChatGPT extension, app, plugin, or first-party feature that already provides this project's conversation-first daily loop: capture Tasks, understand priorities, plan My Day, record progress, move unfinished work, and conduct an end-of-day review?

## Conclusion

**No exact match is currently evidenced in OpenAI's official directory or documentation.**

The closest installable option is **[Reclaim.ai](https://chatgpt.com/plugins/reclaim-ai)**. It can work conversationally with calendars and connected task platforms, show the day, identify important work, plan focus time, and reschedule calendar items. It is the strongest ready-made option for answering “what should I work on?” and arranging time.

It does not document the product semantics that make this project distinct: a durable Task Pool and dated My Day history, Subtask-derived progress, explicit outcomes for moved/returned/not-completed work, an append-only Task Timeline, atomic multi-change operations, or cross-channel Change Receipts and Undo. It should be treated as a **calendar/task orchestration product**, not a drop-in implementation of this Personal Planning model.

## Fit against the required loop

| Option | Capture and update | Prioritize / plan My Day | Progress and completion | Move / reschedule | End-of-day review | Overall fit |
|---|---|---|---|---|---|---|
| **Reclaim.ai plugin** | Connects to popular task platforms; listing says it manages calendars and tasks. Exact task-field coverage is not listed. | Strong: daily/weekly schedule, important tasks, focus time, conflicts, and “what should I work on?” | Listing says “get things done” and analyze how time is spent, but does not document Subtask-derived progress or dated task outcomes. | Strong for calendar events and focus time. | Partial: can show the schedule and analyze time use, but no documented close-day workflow or preserved outcome history. | **Closest overall, partial.** |
| **Structured plugin** | The directory confirms an installable plugin whose purpose is “Plan daily tasks,” but exposes too little public detail to verify the exact operations. | Likely strong by positioning, but not enough official evidence to confirm prioritization rules or durable My Day semantics. | Not documented in the accessible listing. | Not documented. | Not documented. | **Promising but unverified; prototype before adopting.** |
| **Asana plugin** | Strong: tasks, Subtasks, comments, due dates, project details, and write capability. | Can summarize work and help understand priorities; no personal My Day model is documented. | Can prepare status updates; exact completion/progress behavior is not specified in the listing. | Due-date changes appear plausible from write access, but the listing does not promise a daily rescheduling workflow. | Can summarize status, but no personal end-of-day ritual or dated outcome preservation is documented. | **Best task-system substrate, weaker personal-day experience.** |
| **Google Calendar plugin** | Creates, updates, and deletes calendar events, not a durable Task Pool. | Can summarize a day and check availability; included Daily Brief skill helps calendar orientation. | No task/subtask progress model. | Strong for calendar events. | Day summary only; no task outcomes/history. | **Calendar companion, not task planner.** |
| **ChatGPT Projects + Memory + Scheduled Tasks** | Chat can discuss and remember context; scheduled tasks can proactively run prompts. Neither is documented as a transactional task database. | Useful for recurring daily-planning prompts and reminders. | Conversation history is not the project's typed progress model. | A scheduled prompt can remind the user to replan, but does not provide the required durable operations. | Can schedule a daily review prompt. | **Helpful shell around a planner, not the planner.** |

## Closest installable options

### 1. Reclaim.ai — best ready-made experiment

The directory listing says Reclaim connects Google Calendar, Outlook, and task systems including Asana, Todoist, Linear, ClickUp, and Jira. Inside ChatGPT it can show daily or weekly schedules, focus on important tasks, recommend conflict fixes, protect focus time, create/update/reschedule/cancel events, and analyze time use. Those capabilities cover much of the practical middle of the daily loop. [Reclaim.ai Plugin Directory listing](https://chatgpt.com/plugins/reclaim-ai)

The boundary is important: its public listing describes optimized scheduling around other systems. It does not claim to own the project's durable daily history, outcome vocabulary, Change Receipts, Undo, or atomic batch semantics. Reclaim also says changes are reviewable before calendar updates; this differs from the project's “apply an unambiguous change immediately, then show a receipt with Undo” interaction rule.

### 2. Structured — closest title, insufficient evidence

OpenAI's productivity directory lists **Structured — Plan daily tasks**. That positioning is unusually close to My Day, so it deserves a short hands-on test. However, the accessible official listing does not disclose enough behavior to verify capture, priorities, completion, rescheduling, progress history, or end-of-day review. It cannot be called an exact or even confirmed broad match from current primary evidence. [OpenAI Productivity Plugin Directory](https://chatgpt.com/plugins?category=productivity)

### 3. Asana — most complete evidenced task primitives

The Asana listing explicitly covers tasks, Subtasks, comments, due dates, project details, summaries, priorities, status updates, and write capability. It is a credible off-the-shelf task store behind conversational ChatGPT interactions. It is oriented to project/work management, however, and does not document My Day, Day Entries, personal end-of-day outcomes, or cross-channel Undo. [Asana Plugin Directory listing](https://chatgpt.com/plugins/plugin_asdk_app_69616780bd208191b4fb44ba44f72b61)

### 4. Google Calendar — useful alongside, not instead of, a task system

The OpenAI-developed Google Calendar plugin supports day summaries plus creating, updating, and deleting events, and includes a Daily Brief skill. It can provide time constraints for daily planning but cannot evidence Task Pool, Subtasks, completion progress, or dated task history. [Google Calendar Plugin Directory listing](https://chatgpt.com/plugins/plugin_connector_1p_f8509de903288191b14a160c6c5d20b0)

## First-party ChatGPT features

ChatGPT **Projects** organize chats, files, and context under a long-running objective, while **Memory** can retain relevant information. They can make planning conversations feel continuous, but OpenAI does not describe either as a structured, transactional task store. [ChatGPT capabilities overview](https://help.openai.com/en/articles/9260256)

**Scheduled Tasks** can run one-off or recurring prompts while the user is offline and notify them afterward. They could trigger a morning planning prompt, a midday check-in, and an evening review. But scheduled tasks cannot access project files, and their documentation does not provide the project's task state, atomic writes, history, or Undo. [Scheduled Tasks in ChatGPT](https://help.openai.com/en/articles/10291617-tasks-in-chatgpt)

These features can improve the rhythm around Reclaim, Structured, Asana, or the planned custom Planning Core. They do not eliminate the need for a durable underlying planner.

## Recommendation

Run a small comparison before building further:

1. **Test Reclaim.ai first** with one representative day: capture three tasks, ask what to do, change priorities after an interruption, move unfinished work, and request an end-of-day account.
2. **Test Structured second** because its directory positioning is closest, but treat every capability as unverified until observed.
3. Keep **Asana** as the control: it should demonstrate strong task/subtask and status primitives, while revealing whether a project-management substrate feels too heavy for a one-person My Day loop.

The acceptance test should explicitly check whether each option preserves what happened today after moving a Task, explains progress truthfully, supports a safe Undo/receipt experience, and remains understandable in normal text. If those fail—and current public evidence suggests they will—the custom ChatGPT Channel remains justified.

## Sources

- OpenAI Plugin Directory, [Reclaim.ai](https://chatgpt.com/plugins/reclaim-ai)
- OpenAI Plugin Directory, [Productivity category](https://chatgpt.com/plugins?category=productivity)
- OpenAI Plugin Directory, [Asana](https://chatgpt.com/plugins/plugin_asdk_app_69616780bd208191b4fb44ba44f72b61)
- OpenAI Plugin Directory, [Google Calendar](https://chatgpt.com/plugins/plugin_connector_1p_f8509de903288191b14a160c6c5d20b0)
- OpenAI, [ChatGPT capabilities overview](https://help.openai.com/en/articles/9260256)
- OpenAI, [Scheduled Tasks in ChatGPT](https://help.openai.com/en/articles/10291617-tasks-inchatgpt)
- OpenAI, [Plugins in ChatGPT and Codex](https://help.openai.com/en/articles/20001256-plugins-in-chatgpt-and-codex)
