# Variant B findings — External rich assistant card

## Assumptions

- The user may invoke Gemini while another Android app is foregrounded; My Day Planner need not already be open.
- Gemini's text and voice response must communicate the result completely. The rich Task card is optional enhancement, not the only receipt.
- A compact assistant-side card can make multi-field changes scannable and offer Undo and Open Task without turning the planner into an assistant UI.
- Opening My Day Planner should show only ordinary current Task state and historical Task Timeline evidence.

## What this variant tests

- Whether the external assistant/app boundary stays clear when Gemini acts over another app.
- Whether users can understand the exact applied changes from Gemini's response without opening My Day Planner.
- Whether an optional rich Task card adds useful structure beyond text and voice.
- Whether Open Task provides enough continuity from the external surface to trustworthy app state.
- Whether assistant-side Undo and the resulting Task Timeline history are understandable.

## Likely strengths

- The unchanged reading app remains visibly behind the Gemini OS overlay, making invocation context explicit.
- Gemini's prose names every change, so the experience degrades to text/voice without losing meaning.
- The rich card clearly says “already applied” and provides both Undo and Open Task.
- The opened planner contains no microphone, prompt, assistant action, chat, or assistant Change Receipt.
- Current Task fields and a retained, collapsed transcription provide independent evidence inside the app.

## Likely failure modes

- Rich assistant cards and assistant-side Undo may not be available through current Gemini or Android integration APIs.
- Users may confuse Gemini's rich card with a surface owned by My Day Planner despite the overlay labeling.
- Undo before opening the app changes what the user sees there; the restored state may need a stronger external acknowledgement.
- A long spoken update may make the overlay text-heavy even when the card is available.
- Background invocation and cross-app mutation may require permissions or platform affordances not represented here.

## Feedback to seek

- Was it unmistakable that Gemini—not My Day Planner—received and reported the update?
- Without the rich card, did Gemini's spoken/text response tell you everything you needed?
- Did “already applied” remove any ambiguity about whether confirmation was still required?
- Would you trust Undo on the assistant card, or prefer opening the Task first?
- After Open Task, did normal Task state and Timeline provide enough evidence without repeating the assistant response?
- Does the collapsed original transcription feel available without cluttering the Task?

## Capability uncertainty

This prototype expresses a desired cross-surface experience. Rich cards, assistant-side Undo, background invocation, and their exact Android/Gemini behavior require separate validation against current APIs.
