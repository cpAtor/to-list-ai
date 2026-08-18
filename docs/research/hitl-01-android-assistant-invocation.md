# HITL issue 01: Android assistant invocation feasibility

Research date: 2026-08-18  
Scope: current primary Google/Android documentation only; no real-device claim is made in this note.

## Decision

There is **no generally available, documented Gemini integration that currently satisfies the whole tracer bullet for an arbitrary local Android app**: invoke Gemini with an OS gesture while the app is closed/backgrounded, execute a typed app-owned Task mutation, and return the mutation's structured result as assistant text or speech.

The mechanisms have different boundaries:

| Mechanism | OS gesture outside app | Typed app-owned call | Structured result to assistant | Current availability | Verdict for issue 01 |
|---|---|---|---|---|---|
| Android AppFunctions + Gemini | Yes in the intended end-to-end design | Yes; typed parameters and serializable return values | Yes in the API model; Gemini can render the returned tool result in principle | Android 16+; AppFunctions experimental; Gemini integration private preview; EAP selection required for the full pipeline | Best target, but **not a GA MVP path** |
| App Actions | Google Assistant can be invoked by the system gesture and launch a fulfillment | Parameters arrive in an Android intent; custom intents are constrained | No general app-to-assistant structured result contract; widget fulfillment can show a view and provide a fixed/custom TTS introduction | Android phones API 21+; registered through Play; test previews tied to a Google account | Useful fallback experiment with **Google Assistant**, not documented as a general mobile Gemini contract |
| Gemini Connected Apps | Gemini supports OS gesture/voice when selected as mobile assistant | Only for Google's/device partners' listed integrations; arbitrary MCP apps are limited to Gemini Spark tasks | Gemini reports connected-app results | Gemini app Android 9+, 2 GB RAM; custom MCP requires Spark access, US, 18+, personal account, English, Keep Activity | Does **not** invoke this local custom app from ordinary Gemini assistant chat |
| Custom default assistant (`VoiceInteractionService`) | Yes, when the user selects it as the device assistant | Yes, because the assistant and Task operation are app-owned | Yes, but recognition, conversational UI, and TTS are all implementation responsibility | Voice service API 21+; use `ROLE_ASSISTANT` and consent flow on API 29+; device/OEM support must be verified | Only documented, controllable end-to-end fallback; it **replaces Gemini/Google Assistant** |

Therefore:

1. Keep the external adapter shaped like an AppFunction: typed request in, explicit `success | failure | clarification` result out.
2. Pursue the AppFunctions EAP for the intended Gemini proof on Android 16+.
3. Do not claim issue 01 complete from documentation or an AppFunctions-only implementation. Completion requires an enrolled real device and a successful Gemini call.
4. If the EAP is unavailable and “another supported Android assistant” is acceptable, the deterministic fallback is a minimal custom default assistant on Android 10+ (API 29+) that invokes the same Task operation and speaks/displays its structured result.
5. App Actions may be tested as an additional Google Assistant compatibility path, but it should not be selected until a real device proves invocation, background behavior, and truthful result rendering.

## 1. Android AppFunctions

### What is supported

AppFunctions is an Android platform API plus Jetpack library that registers on-device app functions for authorized callers, including agents and assistants such as Gemini. The official task-management example maps a natural-language reminder request to a function with typed title/time/location parameters. Functions may return app-defined serializable values, so an app can return a result such as:

```kotlin
data class TaskActionResult(
    val status: String,
    val taskId: String?,
    val spokenSummary: String,
    val errorCode: String?,
)
```

This is the only reviewed Google mechanism that naturally models the issue's “typed application action + structured result” contract. It operates against existing on-device app state and does not require the app to maintain an external service.

Sources: [AppFunctions overview and examples](https://developer.android.com/ai/appfunctions), [AppFunctions implementation guide](https://developer.android.com/ai/appfunctions/implement-appfunctions).

### Required boundary

- Device: Android 16 or higher.
- Caller authorization: the caller must hold `android.permission.EXECUTE_APP_FUNCTIONS` to discover/execute functions in other packages. This is a caller privilege, not an ordinary permission the Task app can grant to Gemini itself.
- Availability checks: callers should first obtain `AppFunctionManager`, then check whether the target function is enabled. The app can inspect registration with `adb shell cmd app_function list-app-functions` during development.
- Enrollment: as of May 2026, Gemini integration is a private preview with trusted testers. Only a limited set of apps and system agents can access the entire pipeline. EAP registration does **not** grant access automatically; Google must select the app.
- Stability: the API is explicitly experimental and subject to change.

Source: [AppFunctions overview, FAQ, permissions, and EAP](https://developer.android.com/ai/appfunctions) (updated 2026-07-31).

### Gaps

- The docs do not promise public Gemini invocation for an arbitrary installed app.
- The docs do not define a product contract for Gemini rich cards, an assistant-side Undo affordance, or live refresh of an already-visible app screen.
- Text/voice phrasing belongs to the calling agent. The app should return a concise summary but cannot assume a particular Gemini presentation.
- A locally registered function is not proof that the selected Gemini build/account is authorized to discover it.

## 2. Android App Actions

### What is supported

App Actions declares capabilities in `shortcuts.xml`. Google Assistant matches a built-in intent (BII), extracts parameters, and fulfills it by launching an explicit Activity/deep link or by displaying a supported Android widget. Capabilities are registered when the app is uploaded through Google Play. Development previews are generated with the Google Assistant Android Studio plugin for the developer's Google account.

The general mobile documentation consistently defines this as a **Google Assistant** feature. Google separately mentions Gemini for constrained surfaces such as navigation/car integrations, but that does not establish general Gemini support for an arbitrary mobile productivity App Action.

Sources: [Google Assistant for Android and App Actions](https://developer.android.com/develop/devices/assistant/overview), [Create `shortcuts.xml`](https://developer.android.com/develop/devices/assistant/action-schema), [custom intents](https://developer.android.com/develop/devices/assistant/custom-intents).

### Required boundary

- Device: Android phone running Android 5 / API 21 or higher; Android Go is not supported.
- Distribution/registration: production capabilities are uploaded via Google Play; development uses an account-scoped Assistant test preview.
- Invocation: documented examples include the app name, such as “Hey Google, start … on Example App.” Custom intents assume explicit phrases such as “open Example App and …”.
- Custom-intent constraints: `en-US` only, device and Assistant language must match, at most two text parameters per query, only Text/Date/Time/Number semantic types, up to 100 exact query patterns.
- No app runtime permission is documented for basic App Actions fulfillment; normal permissions needed by the underlying Task operation still apply.

### Result and lifecycle gaps

- The normal fulfillment contract launches an Activity/deep link. That can start a stopped app process, but it does not preserve “app remains closed/backgrounded” in the user-experience sense because a screen is normally foregrounded.
- App Actions does not document a general structured return channel from the launched Activity back into the Assistant conversation.
- Widget fulfillment can keep the response on an Assistant surface for supported intents and can provide a TTS introduction. It is not supported by every BII and is a UI/widget contract, not an arbitrary typed result protocol.
- The docs do not guarantee that current mobile Gemini routes ordinary App Actions. Treat that as a real-device hypothesis.
- Custom-intent query matching and parameter limits are too brittle for unrestricted conversational Task updates and ambiguity handling.

Source: [App Actions widget fulfillment and custom TTS](https://developer.android.com/develop/devices/assistant/widgets).

## 3. Gemini Connected Apps and custom MCP

Gemini can be selected as Android's primary mobile assistant when the Google app is the default assist app. It can then be invoked over another screen with “Hey Google,” long-press power/Home, or a bottom-corner swipe. The Gemini app requires an eligible device, language, country, and account; current Android minimums are Android 9 and 2 GB RAM, and Android Go is excluded.

Source: [Gemini mobile app setup, invocation, and requirements](https://support.google.com/gemini/answer/14554984), [Gemini mobile availability](https://support.google.com/gemini/answer/14579026).

Connected Apps provide real task mutations and assistant text/voice for supported products such as Google Tasks and Samsung Reminder. Google Tasks requires sign-in, Keep Activity, and the Workspace connection. Samsung Reminder is documented only for Galaxy S25 or later and selected Samsung devices on One UI 7+.

This does not expose arbitrary locally installed Task apps. Custom third-party MCP servers are presently limited to users with Gemini Spark access and to Spark tasks. The documented requirements include age 18+, US, personal Google Account, English, Keep Activity, and an MCP server URL; connection is initiated in the Gemini web app. Write actions require manual confirmation. This is a cloud/server integration and not the ordinary Android system-assistant path required by issue 01.

Sources: [Gemini Connected Apps](https://support.google.com/gemini/answer/13695044), [Gemini tasks and reminders](https://support.google.com/gemini/answer/15230285), [custom apps for Gemini Spark](https://support.google.com/gemini/answer/17209137).

## 4. Custom Android default assistant

Android exposes the assistant role. An app qualifies by implementing a `VoiceInteractionService` or handling `ACTION_ASSIST`; on API 29+ it can check/request `RoleManager.ROLE_ASSISTANT`, and the system prompts for user consent. A voice-interaction implementation declares the service interface and requires `android.permission.BIND_VOICE_INTERACTION` on the service so only the system can bind to it. The selected service is kept running by Android and can host a `VoiceInteractionSession` when the assist gesture is invoked, including while another app is visible.

Sources: [Android roles and assistant requirements](https://source.android.com/docs/core/permissions/android-roles), [`RoleManager`](https://developer.android.com/reference/android/app/role/RoleManager), [`VoiceInteractionService`](https://developer.android.com/reference/android/service/voice/VoiceInteractionService).

This mechanism can meet the tracer bullet without screen automation:

1. User explicitly selects the proof app as default assistant.
2. User invokes the device's assist gesture while the Task activity is absent/backgrounded.
3. `VoiceInteractionSession` collects text or speech.
4. The assistant maps the request to the same typed Task operation used by manual UI/AppFunctions.
5. The operation returns `TaskActionResult`.
6. The assistant session displays `spokenSummary` and optionally speaks it with Android TTS; failures are rendered from explicit error codes.

The tradeoff is large and must be explicit: this is not Gemini. It temporarily replaces the user's current default assistant, and the app owns speech recognition, NLU/clarification, session UI, TTS, privacy, and error handling. OEM gesture behavior and microphone/TTS availability still need a real-device test. API 29+ is the recommended spike boundary because it provides the standard role request/consent API, even though the core voice-service API dates to API 21.

## Capability gaps to record

- **Rich cards:** AppFunctions docs do not promise a Gemini card schema. App Actions widgets are mechanism-specific and not a general AppFunction response UI.
- **Assistant-side Undo:** no reviewed custom-app contract guarantees that “undo that” is routed back to the last app operation. Model Undo as another typed operation with an operation ID; prove routing separately.
- **Clarification:** AppFunctions permits an app-defined result, but the exact Gemini multi-turn clarification behavior is not a published custom-app guarantee. Return `clarification_required` without mutation.
- **Live refresh:** none of these mechanisms refreshes the app UI automatically. The Android app must observe its own persistent state and update when resumed/visible.
- **Background execution:** AppFunctions and a selected `VoiceInteractionService` are designed for system-mediated execution. App Actions normally foregrounds an Activity or surfaces a widget; do not equate process launch with invisible background fulfillment.
- **Authentication/authorization:** every adapter must check availability and authorization before mutation and return a truthful failure. Do not show simulated success when Gemini lacks AppFunctions access.
- **Screen automation:** not a typed API and must not be the reliability foundation.

## Human-only setup and validation

### AppFunctions/Gemini route

1. Register interest in the AppFunctions EAP and wait for explicit selection.
2. Use an Android 16+ physical device and the exact Google/Gemini account admitted to the preview.
3. Install the approved build and verify registration with the documented ADB command.
4. Select Gemini/Google as the default digital assistant and configure the device's gesture/Voice Match as desired.
5. With the Task activity closed, invoke Gemini by gesture, execute one mutation, inspect durable app state, and capture Gemini's exact text/voice result.
6. Disable the function or remove authorization and verify explicit failure.

### Custom-assistant fallback

1. On an API 29+ physical phone, grant the proof app the Assistant role in the system consent UI.
2. Grant microphone permission only if voice input is used; verify TTS/recognizer availability.
3. Invoke the OEM's configured assist gesture from another screen and from a stopped Task activity.
4. Verify the typed mutation, structured success/failure record, visible/spoken result, and durable state.
5. Restore Gemini/Google as the default assistant after testing.

### Evidence needed before closing issue 01

- Device model, Android build, Gemini/Google app version, account type, language, country, and enrollment status.
- Screen recording beginning before the gesture and showing the external assistant surface.
- App log containing request ID, typed operation, redacted parameters, result status, and persisted event ID.
- Before/after durable Task state.
- A negative run proving unavailable/unauthorized invocation yields explicit failure.
- A written statement of whether the proven assistant was Gemini, Google Assistant, or the custom default assistant.

## Source-quality note

All capability claims above come from official Android Developers, Android Open Source Project, or Google Gemini Help pages accessed on 2026-08-18. Product feasibility conclusions are inferences from those contracts. Real-device behavior remains unverified until the human validation steps are run.
