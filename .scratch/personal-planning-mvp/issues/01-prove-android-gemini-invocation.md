# Prove the Android/Gemini invocation path

Status: ready-for-agent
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

