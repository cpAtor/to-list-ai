# Variant B findings — Whole-day board

## Assumptions

- Seeing today and all destinations together makes movement easier to understand than answering abstract prompts.
- Three unfinished Tasks are few enough for direct placement controls; Completed Tasks should remain visibly anchored to today.
- A preview is still necessary because distributed board choices can hide the overall plan.

## What this variant tests

- Whether a spatial board makes “no automatic rollover” and removal from today self-evident.
- Whether direct placement reduces choice burden while preserving an explicit decision for every unfinished Task.
- Whether Blocked styling and visible blocker text keep a Blocked Task distinct from In Progress and Open work.
- Whether preview, batch receipt, Undo, and per-Task Timeline events form a comprehensible closing sequence.

## Likely strengths

- Today and destination columns show the movement model rather than merely describing it.
- The preview is unavailable until every unfinished Task has an explicit destination.
- Completed Tasks never receive movement controls and remain recorded on Tuesday.
- Task Pool and recoverable Archive are peers of future dates, avoiding an assumption that tomorrow is correct.
- The applied view preserves the factual 40% Day Progress without praise, penalty, or scoring language.

## Likely failure modes

- Horizontal columns require swiping on narrow screens and may conceal a chosen destination.
- Four buttons on each unfinished Task may feel repetitive.
- Fixed Tomorrow and Friday destinations are adequate for the experiment but not a complete date picker.
- Copying cards into destination columns is less tactile than drag-and-drop, though it is more accessible and reliable for a throwaway mobile prototype.
- With many Tasks, both the today column and destination columns would become unwieldy.

## Feedback to seek

- Before choosing, was it unmistakable that nothing would roll over automatically?
- Could you distinguish the Blocked Task from work that was merely unfinished?
- Did placing Tasks on the board feel faster than reviewing them one at a time?
- Did horizontal scrolling make any destination feel hidden?
- Did preview reveal overcommitment or a mistaken placement?
- After Apply and Undo, was the current day state clear?
- Do the appended movement and Undo events make sense as Task Timeline history?
