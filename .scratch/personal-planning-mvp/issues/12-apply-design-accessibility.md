# Apply the approved visual design and accessibility

Status: ready-for-agent
Type: AFK
User stories: 73–74

## Parent

[Personal Planning MVP PRD](../PRD.md)

## What to build

Rewrite the production Android screens and interactions to match the user-approved design direction while preserving all settled planning behavior. Complete accessibility, responsive Android layouts, loading/empty/error states, and visual consistency. Do not promote throwaway prototype code directly.

## Acceptance criteria

- [ ] Task Pool, My Day, and Task details match the recorded approved design direction.
- [ ] Direct Task outcomes and later-date selection match the approved interaction hierarchy.
- [ ] All Task and Day Outcome states remain distinguishable without relying only on color.
- [ ] Touch targets, text scaling, screen-reader labels, focus order, and keyboard/switch navigation are usable.
- [ ] Empty, loading, invalid, and recoverable failure states follow the same design language.
- [ ] Manual actions remain low-friction and do not introduce confirmation or receipt screens outside the approved behavior.
- [ ] External assistant updates refresh normal app screens without adding an in-app assistant surface.
- [ ] Screen tests assert behavior and accessibility semantics without freezing incidental pixel details.
- [ ] Importance, Effort, capacity, recommendations, reminders, and End Day remain absent.

## Blocked by

- [09 - Correct and undo changes](09-correct-undo-changes.md)
- [11 - Resolve the production interaction and visual design](11-resolve-production-design.md)

