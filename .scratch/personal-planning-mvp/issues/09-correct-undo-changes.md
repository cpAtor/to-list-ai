# Correct and undo changes

Status: ready-for-agent
Type: AFK
User stories: 36–40, 57–64

## Parent

[Personal Planning MVP PRD](../PRD.md)

## What to build

Make immediate manual and assistant mutations safely reversible. Manual changes expose a lightweight Undo. External assistant results support conversational Undo and rich-card Undo when available. Past Day Entries can be corrected. Every reversal or correction appends compensating Timeline Events and preserves the original history.

## Acceptance criteria

- [ ] A recent manual close, move, return, or archive action exposes lightweight Undo.
- [ ] Manual Undo restores observable state and appends a Timeline Event.
- [ ] The assistant can undo its latest reversible change through the same application boundary.
- [ ] Rich-card Undo is used only when supported; text/voice Undo remains valid.
- [ ] A past Day Entry can be corrected without mutating unrelated Day Entries.
- [ ] Correction preserves the original Timeline Event and appends the correction.
- [ ] Undo of an atomic multi-change assistant request reverses the complete batch.
- [ ] Duplicate Undo attempts fail explicitly without corrupting state.
- [ ] Ambiguous “undo” requests ask for clarification when more than one target is plausible.
- [ ] Visible app state refreshes after an external Undo when the app is foregrounded.

## Blocked by

- [07 - Complete, move, and return Tasks](07-complete-move-return-tasks.md)
- [08 - Archive, find, and restore Tasks](08-archive-find-restore-tasks.md)

