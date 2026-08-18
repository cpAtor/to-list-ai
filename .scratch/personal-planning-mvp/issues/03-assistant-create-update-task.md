# Create and update a Task through the external assistant

Status: ready-for-agent
Type: AFK
User stories: 49–51, 60–63, 66–67

## Parent

[Personal Planning MVP PRD](../PRD.md)

## What to build

Turn the invocation proof into the first production assistant tracer bullet. From the external Android assistant, the user can create a Task and update its title, Target Date, or Deadline through the same application operations used by the manual UI. The assistant returns structured success or failure and a complete text/voice summary. Opening the app later shows the same persisted state.

## Acceptance criteria

- [ ] External assistant invocation can create a Task while the app is closed or elsewhere.
- [ ] External assistant invocation can update an unambiguously identified Task.
- [ ] Assistant and manual operations use the same planning behavior and persistence boundary.
- [ ] The assistant response distinguishes success from failure.
- [ ] A successful response names every changed field.
- [ ] Text/voice confirmation is sufficient; rich-card support is optional.
- [ ] Opening Task Pool after the external action shows the persisted result.
- [ ] The Android app contains no assistant chat, microphone prompt, or duplicate Change Receipt.
- [ ] Contract tests run without Gemini, while at least one acceptance check exercises the selected real integration.

## Blocked by

- [01 - Prove the Android/Gemini invocation path](01-prove-android-gemini-invocation.md)
- [02 - Create and edit locally persisted Tasks](02-create-edit-local-tasks.md)

