# Prove the Android/Gemini invocation path

Status: ready-for-human
Type: HITL
User stories: 49, 60–63

## Parent

[Personal Planning MVP PRD](../PRD.md)

## What to build

Create the smallest real-device proof that Gemini or another supported Android assistant can be invoked through an OS gesture while the app is closed or another screen is visible, execute one typed application action, and return a truthful text or voice result. Compare currently available integration mechanisms, select the viable MVP path and supported device/OS boundary, and record capability gaps such as rich cards, assistant-side Undo, or live refresh.

This is a product-risk tracer bullet, not a simulated assistant screen. The proof must exercise a real Android assistant surface and a real app-owned operation.

## Acceptance criteria

- [ ] A supported Android device can invoke the external assistant through an OS-level gesture while the proof app is not foregrounded.
- [ ] The assistant successfully executes one app-owned Task action and receives a structured success result.
- [ ] The assistant reports success through text or voice without relying on an in-app chat surface.
- [ ] An unavailable or unauthorized integration produces an explicit failure rather than simulated success.
- [ ] The selected integration mechanism, supported Android/Gemini versions, required enrollment or permissions, and known capability gaps are documented.
- [ ] AppFunctions, App Actions, and any viable alternative are evaluated against current primary documentation and real-device evidence.
- [ ] Screen automation is not selected as the product's reliability foundation.
- [ ] Human-only setup and verification steps are clearly identified for later tickets.

## Blocked by

None - can start immediately

## Investigation result

Current primary Android and Gemini documentation does not expose a generally
available path that satisfies the complete tracer bullet for an arbitrary local
app. AppFunctions has the required typed request/result model, but its Gemini
pipeline requires Android 16+, selection into Google's private-preview EAP, and
an authorized Gemini build/account. App Actions remains a Google Assistant
compatibility experiment and does not document a general structured result
channel back into mobile Gemini.

The selected product path is AppFunctions with Gemini on Android 16+. It must
remain behind an explicit availability check and return failure without
mutation when unavailable or unauthorized. No simulated assistant surface or
screen automation will be used as evidence.

The detailed comparison, supported boundaries, capability gaps, and evidence
checklist are recorded in
[`docs/research/hitl-01-android-assistant-invocation.md`](../../../docs/research/hitl-01-android-assistant-invocation.md).

## Human checkpoint

Before implementation can continue, the human must confirm:

- the Xiaomi Pad 8 is available and is actually running Android 16 or later;
- the device/account has been explicitly admitted to the Gemini AppFunctions
  private preview, not merely registered for interest; and
- the device model, Android build, Gemini app version, account type, language,
  and country can be recorded as test evidence.

The available-device boundary is currently:

- **Xiaomi Pad 8:** primary AppFunctions candidate, subject to the exact
  installed Android build and Gemini preview authorization;
- **Nothing Phone (1):** Android 15, so not eligible for AppFunctions; it may
  be used for a separate Google Assistant/App Actions compatibility experiment;
- **Galaxy Watch 4:** not a target for this phone/tablet assistant proof.

If those conditions are unavailable, this issue cannot truthfully meet its
acceptance criteria. A custom default assistant is technically controllable but
would replace Gemini and require owning speech, language understanding, and
text-to-speech; selecting it would change the PRD's product boundary and needs
a separate product decision.

## Comments

- 2026-08-18: Agent research completed against current official Android and
  Google documentation. Moved to `ready-for-human` at the real-device/private-
  preview enrollment boundary; no unverified adapter was treated as proof.
- 2026-08-18: Added `android-proof`, a native Android App Actions probe for the
  Nothing Phone (1). It exposes one typed `CREATE_TASK` operation, persists the
  latest Task, returns explicit success/failure results, logs a request ID, and
  has passing unit tests plus a debug APK build. This is a compatibility probe,
  not evidence that Gemini routes App Actions or returns structured assistant
  output. Human device validation remains required.
- 2026-08-18: Human installed the probe on a Nothing Phone (1) and invoked
  Gemini with “ask Task assistant proof to create a task Buy milk”. Gemini
  created a Google Tasks item instead. After the human corrected it, Gemini
  said it could not perform the custom action and could only open the app. No
  `CREATE_TASK` intent, app-owned mutation, or structured assistant result was
  observed. This is real-device negative evidence that the current Gemini
  surface does not route this custom App Actions capability on the Phone (1).
- 2026-08-18: Human also reported that Google Assistant could not access the
  probe. Because the APK was sideloaded and App Actions test-preview or Google
  Play registration was not confirmed, this records the path as unreachable in
  the current setup rather than as a definitive Google Assistant platform
  rejection. The official App Actions setup boundary remains a prerequisite
  for interpreting that result.
- 2026-08-19: Human selected the Xiaomi Pad 8/AppFunctions path. Upgraded the
  native probe to Android 16 target/compile tooling and added the official
  alpha10 `@AppFunctionServiceEntryPoint` implementation for a typed
  `createTask` function, app metadata, generated service registration, and a
  structured `CreateTaskResponse`. Unit tests and the debug APK build pass.
  The Xiaomi Pad 8 still needs the human registry, Gemini authorization, and
  real assistant-gesture run; no end-to-end success is claimed yet.
