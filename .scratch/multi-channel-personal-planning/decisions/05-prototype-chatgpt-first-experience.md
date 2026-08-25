# Prototype the ChatGPT-first experience and PWA fallback

Status: closed
Label: wayfinder:prototype
Mode: HITL
Assignee: codex/root
Parent: [Find the provider-independent Personal Planning MVP](../wayfinder-map.md)

## Blocked by

- [Establish the current ChatGPT Channel boundary](01-establish-chatgpt-channel-boundary.md)
- [Choose the high-level system design](02-choose-high-level-system-design.md)

## Question

What should the complete daily planning journey feel like primarily inside ChatGPT, and when should rich in-chat UI, text, voice, deep links, or the responsive PWA carry each interaction so the product remains coherent across capability levels?

## Resolution

Select **Variant A — Conversation-first** from the [ChatGPT-first experience prototype](../../../prototype/chatgpt-first-experience/VERDICT.md). ChatGPT’s transcript is the primary surface for the complete typed daily loop, with concise assistant turns and compact Change Receipts for applied mutations. Truthful text is the required baseline; rich result cards are optional enhancements inside assistant messages. Ambiguous requests clarify before mutation, and multi-change requests remain atomic. The responsive PWA is a deliberate deep-link handoff for full history, archive, export, recovery, settings, and other administrative operations. ChatGPT Voice is not assumed to support this Channel, so typed ChatGPT or the PWA remains the fallback.
