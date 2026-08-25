# Account data safety and recovery

Status: accepted

Successful Planning Operations must be durable in the hosted Planning Core. Personal validation may rely on deliberate manual Account Exports while using a free foundation, but backup-capable production posture is required before inviting another person or treating the data as irreplaceable. Restoration is owner-initiated, requires recent authentication, restores a verified complete account snapshot rather than merging partial data, and mutation retries use idempotency keys so an uncertain timeout cannot duplicate a change.

Structured planning history is retained while an account is active; provider conversations are not retained by default. Deletion disables access immediately, offers an export, permits 30-day recovery, and then permanently removes primary data and Backup Snapshots according to a documented bounded schedule. Application telemetry remains privacy-minimized and short-lived, while Security Events preserve only the evidence needed for account protection and recovery.
