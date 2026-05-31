export type PhaseField = "phase" | "webPhase" | "currentPhase";

export type PhaseRecord = Partial<Record<PhaseField, unknown>> & Record<string, unknown>;

export type PhasePayload = PhaseRecord & {
  data?: unknown;
};
