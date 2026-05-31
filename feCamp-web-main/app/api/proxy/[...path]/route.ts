import { auth } from "@/auth";
import { NextRequest, NextResponse } from "next/server";

const BACKEND_URL =
  process.env.NEXT_PUBLIC_API_URL || "http://localhost:8000/api";

/** Prefer token from the Cookie header we forward — it stays in sync after Spring rotates CSRF on login. */
function extractXsrfFromCookieHeader(cookieHeader: string): string {
  if (!cookieHeader) return "";
  let last = "";
  for (const part of cookieHeader.split(";")) {
    const trimmed = part.trim();
    const eq = trimmed.indexOf("=");
    if (eq === -1) continue;
    const name = trimmed.slice(0, eq).trim();
    if (name.toUpperCase() === "XSRF-TOKEN") {
      const raw = trimmed.slice(eq + 1);
      try {
        last = decodeURIComponent(raw);
      } catch {
        last = raw;
      }
    }
  }
  return last;
}

async function getCsrfToken(sessionCookie: string): Promise<string> {
  try {
    const res = await fetch(`${BACKEND_URL}/csrf`, {
      headers: { Cookie: sessionCookie }
    });
    const setCookies: string[] = res.headers.getSetCookie?.() ?? [];
    const xsrfCookie = setCookies.find((c) => c.includes("XSRF-TOKEN"));
    const token = xsrfCookie?.split(";")?.[0]?.split("=")?.[1] ?? "";
    console.log(
      "[Proxy] New CSRF token from /csrf endpoint:",
      token ? "success" : "failed",
    );
    return token;
  } catch (error) {
    console.error("[Proxy] Error fetching CSRF token:", error);
    return "";
  }
}

async function handler(
  req: NextRequest,
  { params }: { params: Promise<{ path: string[] }> },
) {
  const session = await auth();
  const { path } = await params;

  const backendUrl = `${BACKEND_URL}/${path.join("/")}${req.nextUrl.search}`;

  const contentType = req.headers.get("content-type") || "";

  const headers = new Headers();

  if (session?.user?.backendCookie) {
    headers.set("Cookie", session.user.backendCookie);
  }

  const needsCsrf = ["POST", "PUT", "PATCH", "DELETE"].includes(req.method);
  if (needsCsrf && session?.user?.backendCookie) {
    const fromCookie = extractXsrfFromCookieHeader(session.user.backendCookie);
    const csrfToken =
      fromCookie ||
      session.user.csrfToken ||
      (await getCsrfToken(session.user.backendCookie));
    if (csrfToken) {
      headers.set("X-XSRF-TOKEN", csrfToken);
    } else {
      console.warn("[Proxy] CSRF token not found");
    }
  }

  let body: FormData | string | undefined = undefined;

  if (req.method !== "GET" && req.method !== "HEAD") {
    if (contentType.includes("multipart/form-data")) {
      body = await req.formData();
    } else {
      body = await req.text();
      headers.set("Content-Type", contentType || "application/json");
    }
  }

  // ยิงไปหา Spring Boot
  const res = await fetch(backendUrl, {
    method: req.method,
    headers,
    body,
  });

  const text = await res.text();
  let data: unknown = null;
  try {
    data = text ? JSON.parse(text) : null;
  } catch {
    return NextResponse.json(
      { error: "Backend returned non-JSON", body: text, status: res.status },
      { status: 502 },
    );
  }
  if (res.status === 204 || res.status === 205) {
    return new NextResponse(null, { status: res.status });
  }
  return NextResponse.json(data, { status: res.status });
}

export const GET = handler;
export const POST = handler;
export const PUT = handler;
export const PATCH = handler;
export const DELETE = handler;