# ChatGPT-first experience prototype verdict

## Question answered

What should the complete daily Personal Planning journey feel like primarily inside ChatGPT, and when should rich in-chat UI, text, voice, deep links, or the responsive PWA carry each interaction?

## Selected direction

Select **Variant A — Conversation-first**.

- The ChatGPT transcript is the primary interaction surface for the complete typed daily loop: capture, inspect, update, plan My Day, complete, move, manage Subtasks, and Undo.
- Every interaction is a normal user turn followed by an assistant turn. Reads can use concise lists; applied changes can include a compact Change Receipt inside the assistant response.
- The required baseline is truthful text. Rich result cards may enhance an assistant turn later, but correctness and usability must not depend on them.
- An applied response names the Task, the changed fields, any preserved explanation, and the available Undo action. Undo remains a Planning Core operation and is not owned by the transcript presentation.
- Ambiguous targets or actions produce a clarification turn before any mutation; multi-change requests remain atomic.
- The responsive PWA is a deliberate deep-link handoff for full Task Timeline inspection, archive, export, recovery, account settings, and other administrative operations. It does not duplicate ChatGPT as a second assistant conversation.
- ChatGPT Voice is not assumed to support this Channel. Voice users need typed ChatGPT or the PWA.

The other prototype variants remain primary-source evidence for optional rich-result and clarification/handoff treatments, but they are not the selected composition.
