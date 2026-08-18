# Android assistant invocation proof

This is a deliberately small native Android probe for issue 01. It exposes one
Google Assistant App Actions custom intent, `CREATE_TASK`, and maps the
assistant-delivered `taskTitle` parameter to one app-owned operation.

The operation returns an explicit `success` or `failure` result, persists the
latest Task locally, and logs a request ID plus the result under
`HITL_ASSISTANT`. A missing title is a failure and does not mutate state.

This probe does **not** claim that current Gemini routes arbitrary mobile App
Actions or that App Actions return a structured result into the assistant. The
real-device run must record which assistant was actually invoked and whether
the result remained truthful. The app screen is an evidence surface, not a
simulated assistant response.

## Local verification

From this directory, run `gradlew test` and `gradlew assembleDebug` with a
JDK 11-compatible Gradle 7.5+ installation. Install the resulting APK on the
Nothing Phone (1), configure the Google Assistant App Actions test preview for
the signed-in developer account, and invoke a phrase such as:

> Hey Google, ask Task assistant proof to create a task Buy milk

Capture the external assistant surface before the gesture, the app result,
`adb logcat -s HITL_ASSISTANT`, and the before/after persisted state. Repeat
with an unavailable/unsupported invocation and confirm the app reports failure.
