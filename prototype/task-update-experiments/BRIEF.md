# External-assistant Task-update prototype brief

> Three throwaway cross-surface UI variants, switchable via `?variant=A|B|C` on one local comparison page.

## Corrected question

How should an external Android voice assistant update this app's Task and report what it did, when the user may invoke it from anywhere?

The assistant is an **external party**. It is not a screen or conversational control inside this app.

## Required scenario

Start from Android home, another app, or this app's Task screen. The user invokes Gemini through an OS gesture and says:

> In My Day Planner, authentication is not supported the way I expected. Mark Connect Gemini to My Day blocked, add “Test the browser approach” as a subtask, move the target date to Friday, and remember that I changed direction because the API approach failed.

Then show Gemini receiving the update outside the app, applying it without an in-app confirmation, and describing exactly what changed. A rich assistant card with Undo/Open Task is optional; text and voice alone must work. Opening, returning to, or already viewing the app must reveal the updated Task and Task Timeline.

## App boundary

The app itself must contain no microphone, assistant prompt, apply/send-update button, assistant Change Receipt, or simulated chat. It shows only normal Task state, Subtasks, dates, status, and Task Timeline. The Timeline is historical evidence, not an assistant receipt.

## Shared Task state

- Task: **Connect Gemini to My Day**
- Before: In Progress; Target Date Wednesday; 1 of 2 Subtasks complete.
- After: Blocked; Target Date Friday; 1 of 3 Subtasks complete; new Subtask **Test the browser approach**.
- New Timeline event: API authentication assumption failed; direction changed to testing the browser approach.
- Original transcription retained but collapsed by default.

## Variants

- **A — Text/voice response:** invoked from Android home; Gemini confirms changes conversationally, then the user opens the app to verify.
- **B — Rich assistant card:** invoked over another app; Gemini provides a compact Task card with changed fields and optional Undo/Open Task affordances.
- **C — Live overlay continuity:** invoked while the Task screen is already open; Gemini appears as an OS overlay and the underlying Task refreshes when the external update lands.

## Evaluation

- Is the assistant/app boundary unmistakable?
- Does the flow work if Gemini supports only text/voice?
- Can the user tell what changed without opening the app?
- Does the app provide trustworthy evidence without duplicating assistant chat?
- Does live refresh feel understandable rather than surprising?

## Important uncertainty

This tests the desired experience, not confirmed Gemini capability. Rich cards, assistant-side Undo, background invocation, and live refresh are hypotheses to validate separately against current Android/Gemini APIs.
