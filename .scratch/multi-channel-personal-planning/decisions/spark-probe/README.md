# spark-probe (PROTOTYPE — throwaway)

Probe for ticket 10: does Gemini Spark's *Connected Apps → Custom apps* actually work from India?
Deploy this OAuth MCP echo server, connect it from Spark, exercise `echo_write`.

## Deploy

```sh
pnpm install
npx wrangler kv namespace create OAUTH_KV   # copy the id into wrangler.jsonc
pnpm deploy
```

Then note the URL, e.g. `https://spark-probe-echo.<subdomain>.workers.dev`.

## The probe

1. Sanity-check in a browser: open the worker URL — you should see "spark-probe-echo is up".
2. In Gemini Spark → Connected Apps → Custom apps → add app:
   - MCP server URL: `<worker-url>/mcp`
   - Auth: OAuth. Spark should hit `/register` (dynamic client registration) and `/authorize`.
3. Approve the consent page. **Watch for the known Aug-2026 bug**: after the callback,
   Spark must call `/token`. If it never fires, the gate is real — record it.
4. If connected, ask Spark to save a note ("save: buy milk") and then read it back.
   A truthful write + read = evidence the consumer-tier Channel path works.

## Evidence to record on ticket 10

- [ ] `/register` succeeded
- [ ] consent page shown, approve redirected correctly
- [ ] `/token` called after callback (the bug did / didn't reproduce)
- [ ] app persisted under Connected Apps
- [ ] `echo_write` executed with truthful text result

Yes on all → primary Channel can stay consumer-tier; "ChatGPT-first" wording goes to grilling.
No → fall back to Business-seat / foundation-only / Claude options.
