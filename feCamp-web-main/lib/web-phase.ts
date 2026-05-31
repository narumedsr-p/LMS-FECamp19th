import type { Phase } from "@/types/phaseTypes";
import type { PhaseField, PhasePayload, PhaseRecord } from "@/types/webPhase";

const DEFAULT_WEB_PHASE: Phase = "ComingSoon";
const DEFAULT_PHASE_API_PATH = "/admin/phase";
const PHASE_FETCH_TIMEOUT_MS = 3000;
const PHASE_CACHE_TTL_MS = 30_000;

type PhaseCache = {
  value: Phase;
  expiresAt: number;
};

let cachedPhase: PhaseCache | null = null;

const PHASE_FIELDS: PhaseField[] = ["phase", "webPhase", "currentPhase"];

const phaseAliases = new Map<string, Phase>([
  ["camp", "Camp"],
  ["pretest", "Pretest"],
  ["posttest", "Posttest"],
  ["certificate", "Certificate"],
  ["closed", "Closed"],
  ["archived", "Archived"],
  ["comingsoon", "ComingSoon"],
  // legacy aliases
  ["welcome", "ComingSoon"],
  ["open", "Camp"],
  ["live", "Camp"],
  ["active", "Camp"],
  ["close", "Closed"],
  ["ended", "Archived"],
  ["end", "Archived"],
  ["archive", "Archived"],
  ["opening", "ComingSoon"],
  ["preopen", "ComingSoon"],
  ["preopening", "ComingSoon"],
  ["waiting", "ComingSoon"],
]);

function normalizePhaseKey(rawPhase: string): string {
  return rawPhase.trim().toLowerCase().replace(/[^a-z]/g, "");
}

function isRecord(value: unknown): value is Record<string, unknown> {
  return typeof value === "object" && value !== null;
}

function asPhaseRecord(value: unknown): PhaseRecord | null {
  if (!isRecord(value)) {
    return null;
  }

  return value as PhaseRecord;
}

function readPhaseFromRecord(record: PhaseRecord): string | undefined {
  for (const field of PHASE_FIELDS) {
    const value = record[field];
    if (typeof value === "string") {
      return value;
    }
  }

  return undefined;
}

function extractPhaseFromPayload(payload: unknown): string | undefined {
  const rootRecord = asPhaseRecord(payload);
  const rootPhase = rootRecord && readPhaseFromRecord(rootRecord);
  if (rootPhase) {
    return rootPhase;
  }

  const dataRecord = asPhaseRecord((rootRecord as PhasePayload | null)?.data);
  if (dataRecord) {
    return readPhaseFromRecord(dataRecord);
  }

  return undefined;
}

function isCacheValid(cache: PhaseCache | null): cache is PhaseCache {
  return Boolean(cache && cache.expiresAt > Date.now());
}

function joinUrl(baseUrl: string, path: string): string {
  const normalizedBase = baseUrl.endsWith("/") ? baseUrl.slice(0, -1) : baseUrl;
  const normalizedPath = path.startsWith("/") ? path : `/${path}`;
  return `${normalizedBase}${normalizedPath}`;
}

function getPhaseApiUrl(): string | undefined {
  const baseApiUrl = process.env.NEXT_PUBLIC_API_URL;
  if (!baseApiUrl) {
    return undefined;
  }

  const phasePath = process.env.WEB_PHASE_API_PATH ?? DEFAULT_PHASE_API_PATH;
  return joinUrl(baseApiUrl, phasePath);
}

async function fetchBackendPhase(phaseApiUrl: string): Promise<Phase | undefined> {
  const controller = new AbortController();
  const timeoutId = setTimeout(() => controller.abort(), PHASE_FETCH_TIMEOUT_MS);

  try {
    const response = await fetch(phaseApiUrl, {
      method: "GET",
      cache: "no-store",
      headers: {
        Accept: "application/json",
      },
      signal: controller.signal,
    });

    if (!response.ok) {
      console.warn(`[web-phase] backend responded with status ${response.status}`);
      return undefined;
    }

    const payload: unknown = await response.json();
    const backendPhase = extractPhaseFromPayload(payload);

    if (!backendPhase) {
      console.warn("[web-phase] backend payload missing phase field");
      return undefined;
    }

    return normalizeWebPhase(backendPhase);
  } catch (error) {
    console.warn("[web-phase] backend fetch failed", error);
    return undefined;
  } finally {
    clearTimeout(timeoutId);
  }
}

export function normalizeWebPhase(rawPhase: string | undefined): Phase {
  if (!rawPhase) {
    return DEFAULT_WEB_PHASE;
  }

  const normalized = normalizePhaseKey(rawPhase);
  return phaseAliases.get(normalized) ?? DEFAULT_WEB_PHASE;
}

export function getConfiguredWebPhase(): Phase {
  const configuredPhase = process.env.WEB_PHASE ?? process.env.NEXT_PUBLIC_WEB_PHASE;
  return normalizeWebPhase(configuredPhase);
}

export async function getBackendWebPhase(): Promise<Phase> {
  if (isCacheValid(cachedPhase)) {
    return cachedPhase.value;
  }

  const phaseApiUrl = getPhaseApiUrl();
  if (phaseApiUrl) {
    const backendPhase = await fetchBackendPhase(phaseApiUrl);
    if (backendPhase) {
      cachedPhase = {
        value: backendPhase,
        expiresAt: Date.now() + PHASE_CACHE_TTL_MS,
      };
      return backendPhase;
    }
  }

  const fallbackPhase = getConfiguredWebPhase();
  cachedPhase = {
    value: fallbackPhase,
    expiresAt: Date.now() + PHASE_CACHE_TTL_MS,
  };
  return fallbackPhase;
}

export function canAccessPathInPhase(pathname: string, phase: Phase, isVCK: boolean): boolean {
  if (phase === "Camp" || phase === "Posttest" || phase === "Certificate") {
    return true;
  }

  if (pathname === "/" || pathname === "/boardOffice" || pathname.startsWith("/boardOffice/")) {
    return true;
  }

  if (phase === "ComingSoon") {
    return pathname === "/login";
  }

  if (phase === "Pretest") {
    if (pathname.startsWith("/home/class/")) {
      return isVCK;
    }
    return pathname === "/login" || pathname === "/pretest";
  }

  return false;
}
