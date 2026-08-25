# Set production data safety and account lifecycle requirements

Status: closed
Label: wayfinder:grilling
Mode: HITL
Assignee: codex/root
Parent: [Find the provider-independent Personal Planning MVP](../wayfinder-map.md)

## Blocked by

- [Choose the high-level system design](02-choose-high-level-system-design.md)
- [Select the managed identity, authorization, data, and hosting foundation](03-select-managed-foundation.md)
- [Define Planner Account authorization and security boundaries](04-define-account-security-boundaries.md)
- [Define the provider-neutral Channel contract](06-define-provider-neutral-channel-contract.md)

## Question

What guarantees must the MVP specification make for durable planning history, backups, restoration, export, account deletion, retention, provider-conversation privacy, audit evidence, operational monitoring, and recovery from partial failures?

## Resolution

Successful Planning Operations are durable in the hosted Planning Core. During personal validation, the system may rely on deliberate manual Account Exports because the selected free foundation has no managed-backup guarantee; before inviting another person or treating the data as irreplaceable, the system must move to a backup-capable production posture.

- Restoration is owner-initiated, requires recent PWA authentication, and restores a verified complete Planner Account snapshot. The MVP does not merge partial restores into a live account.
- Active accounts retain structured planning history for the account's lifetime. Provider conversations, hidden prompts, unrelated messages, credentials, and tokens are not retained as planning data.
- Deletion disables access immediately, offers a versioned portable Account Export, permits recovery for 30 days, then permanently removes primary data and Backup Snapshots under a documented bounded retention schedule.
- The PWA export contains Planner Account data, Tasks, Day Entries, Timeline Events, Change Receipts, and deliberately supplied planning explanations. It excludes credentials, tokens, provider conversations, and internal operational logs.
- Application telemetry is privacy-minimized and short-lived. Security Events retain only evidence needed for authentication, authorization changes, exports, deletion, rejected access, exceptional recovery, and incident investigation; they do not contain provider conversations or full sensitive operation bodies.
- Every mutation and batch uses an idempotency key. The Planning Core commits atomically and returns the same outcome for a retry with the same key; when a Channel cannot tell whether a request committed, it queries operation status instead of issuing a new mutation.
