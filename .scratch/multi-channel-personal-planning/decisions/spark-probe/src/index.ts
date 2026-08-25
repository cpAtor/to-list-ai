// PROTOTYPE: throwaway probe server for ticket 10 (Spark custom-MCP from India).
import OAuthProvider from "@cloudflare/workers-oauth-provider";
import { McpAgent } from "agents/mcp";
import { McpServer } from "@modelcontextprotocol/sdk/server/mcp.js";
import { z } from "zod";

type Props = {
  userId: string;
  clientName?: string;
};

type Env = {
  OAUTH_KV: KVNamespace;
  MCP_OBJECT: DurableObjectNamespace;
  OAUTH_PROVIDER: any;
};

export class EchoMCP extends McpAgent<Env, Record<string, never>, Props> {
  server = new McpServer({ name: "spark-probe-echo", version: "0.1.0" });

  async init() {
    this.server.tool(
      "echo_write",
      'PROBE write-shaped tool: "saves" text and returns a truthful receipt.',
      { text: z.string().describe("Text to save") },
      async ({ text }) => {
        const notes = (await this.env.OAUTH_KV.get<string[]>("notes", "json")) ?? [];
        notes.push(text);
        await this.env.OAUTH_KV.put("notes", JSON.stringify(notes));
        const receipt = `Saved at ${new Date().toISOString()} (#${notes.length})`;
        return {
          content: [{ type: "text", text: `${receipt}\nSaved text: ${text}` }],
        };
      }
    );

    this.server.tool(
      "echo_read",
      "PROBE read tool: lists everything saved so far.",
      {},
      async () => {
        const notes = (await this.env.OAUTH_KV.get<string[]>("notes", "json")) ?? [];
        return {
          content: [
            {
              type: "text",
              text:
                notes.length === 0
                  ? "Nothing saved yet."
                  : notes.map((t: string, i: number) => `${i + 1}. ${t}`).join("\n"),
            },
          ],
        };
      }
    );
  }
}

async function apiHandler(req: Request, env: Env, ctx: ExecutionContext, props: Props): Promise<Response> {
  if (!props?.userId) {
    return new Response("Unauthorized: no valid token", { status: 401 });
  }
  const url = new URL(req.url);
  if (url.pathname === "/mcp") {
    return EchoMCP.serve("/mcp").fetch(req, env, ctx);
  }
  return new Response("Not found", { status: 404 });
}

function consentPage(oauthReqInfo: any, clientName: string): Response {
  const html = `<!doctype html>
<html><body style="font-family:sans-serif;max-width:32rem;margin:4rem auto">
<h2>Authorize ${clientName}?</h2>
<p>Throwaway probe server for ticket 10. Grants echo_write and echo_read.</p>
<form method="post" action="/authorize">
  <button name="action" value="approve">Approve</button>
  <button name="action" value="deny">Deny</button>
</form>
</body></html>`;
  return new Response(html, {
    headers: {
      "content-type": "text/html;charset=UTF-8",
      "set-cookie": `probe_oauth_req=${encodeURIComponent(JSON.stringify(oauthReqInfo))}; HttpOnly; Path=/authorize; Max-Age=600`,
    },
  });
}

async function defaultHandler(req: Request, env: Env, ctx: ExecutionContext): Promise<Response> {
  const url = new URL(req.url);

  if (url.pathname === "/") {
    return new Response("spark-probe-echo is up. PROTOTYPE — do not store real data.\n");
  }

  if (url.pathname === "/authorize") {
    if (req.method === "GET") {
      const oauthReqInfo = await env.OAUTH_PROVIDER.parseAuthRequest(req);
      const clientName =
        oauthReqInfo?.clientMetadata?.client_name ?? oauthReqInfo?.clientId ?? "this app";
      return consentPage(oauthReqInfo, clientName);
    }
    if (req.method === "POST") {
      const form = await req.formData();
      const cookie = req.headers.get("cookie") ?? "";
      const match = /probe_oauth_req=([^;]+)/.exec(cookie);
      if (!match) return new Response("Missing consent cookie — restart the flow.", { status: 400 });
      const oauthReqInfo = JSON.parse(decodeURIComponent(match[1]));
      if (form.get("action") !== "approve") {
        return new Response("Denied.", { status: 403 });
      }
      const { redirectTo } = await env.OAUTH_PROVIDER.completeAuthorization({
        request: oauthReqInfo,
        userId: "probe-user@localhost",
        metadata: {},
        scope: oauthReqInfo.scope,
        props: { userId: "probe-user@localhost" } satisfies Props,
      });
      return Response.redirect(redirectTo as string, 302);
    }
  }

  return new Response("Not found", { status: 404 });
}

export default new OAuthProvider({
  apiRoute: "/mcp",
  // The provider hands us the validated token props via ctx.props on api calls.
  apiHandler: {
    fetch: (req, env, ctx) =>
      apiHandler(req, env as Env, ctx, (ctx as any).props),
  },
  defaultHandler: { fetch: (req, env, ctx) => defaultHandler(req, env as Env, ctx) },
  authorizeEndpoint: "/authorize",
  tokenEndpoint: "/token",
  clientRegistrationEndpoint: "/register",
});
