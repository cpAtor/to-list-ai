# A — External text/voice response

## Assumptions

- Gemini can be invoked from Android home and can reach My Day Planner through a future integration.
- Plain conversational text plus voice is the minimum viable external response; rich cards are not required.
- The user trusts the update more when the normal app independently exposes resulting Task state and historical evidence.

## What this tests

Whether the boundary remains unmistakable across Android home, an external Gemini response, and the normal app used afterward for verification.

## Likely strengths

- Gemini names all four changes before the app opens.
- The app contains no assistant prompt, microphone, simulated chat, apply control, or assistant Change Receipt.
- Updated status, Target Date, Task Progress, Subtasks, Timeline summary, and collapsed transcription provide independent evidence.

## Likely failure modes

- A long spoken response may be hard to retain without a rich card.
- Returning home and manually opening the app adds friction.
- The launcher dot and background write are experience hypotheses, not confirmed Android/Gemini capabilities.

## Feedback to seek

- Is it always clear whether the user is on Android home, in Gemini, or in My Day Planner?
- Can the user repeat what changed before opening the app?
- Does the ordinary Task screen feel like verification rather than a second assistant surface?
- Is the Timeline summary sufficient while the transcription stays collapsed?
