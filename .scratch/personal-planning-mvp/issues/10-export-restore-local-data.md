# Export and restore all local data

Status: ready-for-agent
Type: AFK
User stories: 69–72

## Parent

[Personal Planning MVP PRD](../PRD.md)

## What to build

Provide a full local backup and restore path. Export must contain every domain object and relationship needed to reproduce observable behavior. Restore validates compatibility before replacing working state and is atomic: malformed or unsupported data cannot partially overwrite the current plan.

## Acceptance criteria

- [ ] The user can export a complete local backup through a normal Android file flow.
- [ ] Export includes stable Task identity, fields, Subtasks, archive state, Day Entries, Day Outcomes, Timeline Events, and spoken summaries/transcriptions.
- [ ] A clean installation can restore a valid export.
- [ ] Restored Task Pool, My Day views, progress values, archive searches, and Timelines match the exported state.
- [ ] Restore preserves relationships and active placement invariants.
- [ ] Unsupported backup versions are rejected with an understandable result.
- [ ] Malformed backup data is rejected before replacing current data.
- [ ] A failed restore leaves existing state unchanged.
- [ ] Export/import round-trip behavior is tested through public application interfaces.

## Blocked by

- [09 - Correct and undo changes](09-correct-undo-changes.md)

