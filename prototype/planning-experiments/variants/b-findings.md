# Approach B findings — Guided coarse-effort planning

## Assumptions

- A low-energy user benefits from one Task and one primary decision at a time.
- Explaining date pressure inline is clearer than asking the user to interpret sorting or color alone.
- Effort is useful as a rough reflection, but it should remain optional and default to **Unknown**.
- The user may want to correct Importance while considering a Task, without completing a separate scoring exercise.

## What this variant is testing

- Whether a conversational, six-step review reduces the mental load of building My Day.
- Whether **Light / Moderate / Heavy / Unknown** is useful without implying hours or a productivity score.
- Whether distinguishing Target Date from Deadline at the point of choice makes time sensitivity understandable.
- Whether immediate selection feedback, a review step, and an undoable Change Receipt create enough confidence to act.

## Likely strengths

- Each screen asks for only one consequential choice: **Add to My Day** or **Not today**.
- Unknown Effort is visually prominent, selected by default, and never blocks progress.
- The reason for time pressure is written in plain language beside each Task.
- Importance and Effort can be left untouched; only the user's My Day choice is required.
- The final review and Change Receipt make the applied change inspectable and reversible.

## Likely failure modes

- Reviewing all six Tasks serially may feel slow when the user already knows what they want.
- Coarse Effort may still create an unnecessary judgment or imply more certainty than the user has.
- “Not today” could be misread as changing the Task's Target Date, even though it only excludes it from this My Day selection.
- A long Task Pool would need batching, skipping, or a faster path; a strict one-by-one flow would not scale.
- The assistant voice may feel patronizing if explanations repeat after the concepts are learned.

## Feedback to seek

- Could you explain why “Reply to Arun” is more time-sensitive than a Task with a Target Date today?
- Did keeping Effort Unknown feel like a real choice or like unfinished data?
- Was choosing Importance inline helpful, or did it distract from choosing My Day?
- Did the guided flow feel calming or slow?
- Before confirming, was it clear exactly what would change?
- After confirming and undoing, was the current My Day state obvious?
- Would you want a “quick select” escape hatch after using this flow a few times?
