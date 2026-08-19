# Android assistant invocation proof

This is a deliberately small native Android probe for issue 01. It exposes one
Android AppFunction, `createTask`, and maps the typed `title` parameter to one
app-owned operation. The build targets Android 16 (API 36) and uses
`androidx.appfunctions:appfunctions:1.0.0-alpha10`.

The operation returns an explicit structured result, persists the latest Task
locally, and logs a request ID plus the result under `HITL_ASSISTANT` when the
manual probe Activity is used. A blank title is rejected and does not mutate
state. The legacy App Actions declaration remains in the APK for comparison,
but it is not the selected Gemini path.

AppFunctions is an experimental Android 16+ capability and Gemini access is
private-preview/authorization dependent. The APK alone does not prove that the
Pad's Gemini build can discover or execute the function. The real-device run
must record the AppFunctions registry, the exact command, the structured result,
and the persisted Task state. The app screen is an evidence surface, not a
simulated assistant response.

## Local verification

From this directory, run `gradlew test` and `gradlew assembleDebug` with JDK 17
or later. Install the resulting APK on the Xiaomi Pad 8. With the device
connected, verify registration using:

```text
adb shell cmd app_function list-app-functions | grep --after-context 10 ai.tolist.proof
```

The explicit smoke-test command is:

```text
adb shell "cmd app_function execute-app-function --package ai.tolist.proof --function 'ai.tolist.proof.BaseTaskAppFunctionService#createTask' --parameters '{\"createTaskParams\": {\"title\": \"Buy milk\"}}'"
```

Then invoke Gemini through the OS gesture while the app is closed and ask it to
create a Task in **Task assistant proof**. Capture Gemini's exact text/voice
result, the AppFunctions command output, and the before/after local state.

Repeat with AppFunctions disabled or unavailable and confirm that no Task is
created and the failure is explicit.

The legacy App Actions phrase remains useful only for comparison:

> Hey Google, ask Task assistant proof to create a task Buy milk
