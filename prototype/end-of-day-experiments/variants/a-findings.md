# A — Direct End Day outcomes

## Assumptions

- End Day should begin from the ordinary My Day screen, not a separate analytical review.
- After 5:00 PM, a quiet action is enough to make closing the day discoverable.
- Four direct outcomes cover the decision without nested planning controls.

## What this tests

Whether one End Day operation can remain coherent through two channels: a manual in-app flow with one outcome per unfinished Task, and an external Gemini invocation from an OS gesture that reports the same outcomes before the underlying My Day refreshes.

## Likely strengths

- My Day shows only a simple 2/5 Day Progress bar and compact normal Task rows.
- Completed Tasks are subdued, ticked, and struck through rather than celebrated.
- End Day shows only unfinished Tasks and exactly four direct outcomes.
- Confirmation labels every outcome, highlights completed Tasks, and allows editing before one Okay action.
- No choice applies before Okay.
- Okay returns immediately to normal **My Day — Tuesday** with no applied, success, receipt, or summary interstitial.
- Tuesday remains a durable record of all five originally planned Tasks. Every moved, returned, or archived Task stays visible with its outcome and a concise reason; the same Task continues at its destination rather than being copied.
- There is no receipt, Timeline, analysis section, destination dashboard, date picker, or achievement copy.
- The Gemini trigger and response live in simulated OS chrome, not inside My Day; the app itself gains no assistant button, prompt, chat, or receipt.
- Gemini applies the same outcome vocabulary and refreshes the same My Day state. Its external response names every applied outcome.
- After Gemini reports externally, dismissing its OS surface reveals the same refreshed durable Tuesday record.

## Likely failure modes

- “Next Day” is intentionally fixed and may be too coarse for users who already know a later date.
- Archive may need stronger consequence wording in production despite being recoverable.
- Canceling confirmation discards the in-memory draft without an explicit warning in this throwaway prototype.
- The external Gemini path assumes OS invocation and write access that must be validated separately against real capabilities.

## Feedback to seek

- Does My Day look like a normal daily view before End Day begins?
- Are the four outcomes distinct enough to choose without explanation?
- Can the user spot and correct a wrong outcome before Okay?
- Does the confirmation remain simple enough to scan once?
- Is the boundary between the external Gemini surface and the normal app unmistakable?
- Do both channels feel like two ways to perform the same End Day operation rather than separate product features?
