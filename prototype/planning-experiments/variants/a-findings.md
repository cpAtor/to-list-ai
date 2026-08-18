# Approach A — No-effort planning

## Assumptions

- In a low-energy moment, date pressure and personal Importance are enough to make a useful first-pass plan.
- Users understand the difference between a Target Date and a consequential Deadline when the reason is stated beside the Task.
- Importance is useful only when it remains optional and directly editable.

## What this tests

Can someone confidently build My Day without seeing or estimating Effort? The prototype groups Tasks into **Today**, **Coming up**, and **Anytime**, explains why each dated Task appears there, and leaves the final choice entirely with the user.

## Likely strengths

- Very few judgments: tap Tasks and continue.
- Deadline and Target Date have visibly different treatments and plain-language explanations.
- Importance can be inspected or corrected in place, while Unset remains valid.
- The Change Receipt makes the immediate action and Undo easy to understand.

## Likely failure modes

- A date-and-Importance plan may still become unrealistically large because feasibility is not represented.
- Grouping all today-dated Tasks together may visually overstate a Target Date relative to a Deadline.
- Users may assume the ordering within a group is a recommendation, even though the interface does not choose for them.
- Editing Importance during selection could add friction for users who only want a quick plan.

## Feedback to seek

- Can the user explain why each Task is time-sensitive and name whether that comes from a Target Date or Deadline?
- Do they notice that Importance is optional and editable?
- Do they feel confident stopping after selecting a reasonable day, without an Effort estimate?
- Does the applied result feel immediate, shared with the Task Pool, and safely reversible?
- Would they prefer Deadline Tasks in a separate section, or is the distinct red treatment enough?
