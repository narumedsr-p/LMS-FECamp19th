export type Phase =
  | "Closed"
  | "Pretest"
  | "Camp"
  | "Posttest"
  | "Certificate"
  | "Archived"
  | "ComingSoon";

export interface PhaseResponse {
  status: string;
  current_phase: Phase;
  currentPhase?: Phase;
}

export interface ChangePhasePayload {
  new_phase: Phase;
  password: string;
}

export interface ChangePhaseResponse {
  status: string;
  before_phase: Phase;
  current_phase: Phase;
}
