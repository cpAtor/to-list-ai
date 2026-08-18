# External-assistant Task-update prototype verdict

## Question answered

How should an external Android voice assistant report a Task update and connect that update back to the app?

## Selected direction

Prefer **Variant B — Rich assistant card** for the assistant's output when the Android/Gemini integration surface supports it.

The assistant response should:

- State that the update was applied.
- Summarize the changed Task fields clearly.
- Ideally present a compact Task card.
- Offer assistant-side Undo and Open Task when those actions are supported.

Use **Variant C — Live overlay/text response** as the fallback assistant output when a rich card is unavailable. The experience must remain complete through ordinary text and voice confirmation.

## App boundary

- Gemini or another OS voice assistant remains external to the app.
- The app has no assistant prompt, microphone control, simulated chat, apply-update button, or assistant Change Receipt.
- When the app is already visible, its normal Task screen should refresh as the external change arrives.
- When opened later, the normal Task screen and Task Timeline show the resulting state and history.

## Capability dependency

Rich assistant cards, assistant-side Undo, cross-app invocation, and live foreground refresh are desired behaviors, not assumed platform guarantees. Implementation planning must validate each against the chosen Android/Gemini integration APIs. Text/voice confirmation plus normal app state is the required fallback.
