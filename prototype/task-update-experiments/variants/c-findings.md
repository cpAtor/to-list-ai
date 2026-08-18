# Variant C — Live overlay continuity

## Assumptions

- The user can invoke Gemini through an Android OS gesture while the normal Task screen remains visible underneath.
- An external update can reach the app while its Task screen is open and trigger a live state refresh.
- Text and voice confirmation are sufficient; a rich assistant card is not required.
- This is a desired-experience hypothesis, not confirmed Gemini or Android capability.

## What this tests

- Whether the Gemini overlay and My Day Planner remain unmistakably separate surfaces.
- Whether seeing the underlying Task refresh while Gemini is still responding creates useful continuity.
- Whether “updating,” field highlights, and “updated just now” make an external write understandable.
- Whether the normal Task Timeline provides evidence without duplicating assistant chat or becoming a receipt.

## Likely strengths

- The user never leaves the Task they were inspecting.
- Gemini describes every change using text that could also be spoken.
- Field highlights connect the external response to the app state that changed.
- The original transcription remains available but collapsed in the Timeline.
- The app contains no assistant prompt, microphone, Apply control, chat, or assistant Change Receipt.

## Likely failure modes

- Live refresh may be unavailable or delayed by Android lifecycle restrictions.
- Movement beneath an overlay could be missed or feel unstable.
- Users may attribute the OS overlay to the app if boundary labels are too subtle.
- The assistant response and Timeline summary may feel repetitive despite serving different surfaces.
- “Invoke Gemini” stands in for a real hardware or OS gesture.

## Feedback to seek

- Which content belonged to Gemini, and which belonged to My Day Planner?
- Did you notice when the Task changed underneath the overlay?
- Did the timing cues explain why it changed?
- Could Gemini’s text or voice response alone tell you exactly what happened?
- After dismissing Gemini, did the Task state and Timeline feel like adequate evidence?
