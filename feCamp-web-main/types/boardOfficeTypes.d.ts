import type { Phase } from "@/types/phaseTypes";

export type BoardTab = "phase" | "dashboard";

export interface BoardPhase {
  id: number;
  label: string;
  value: Phase;
}

export interface BoardRecord {
  id: number;
  name: string;
  baan: string;
  date: string;
  time: string;
  uploadedBy: string;
  description?: string;
  tags?: Array<string>;
  files?: Array<string>;
}

export interface ApiListResponse<T> {
  status: string;
  data: Array<T>;
  meta?: Record<string, unknown>;
}

export interface AnnouncementApiItem {
  announcementId: number;
  baanId: number;
  baan: string;
  classId: number;
  subject: string;
  topic: string;
  message: string;
  createdAt: string;
  updatedAt: string;
}

export interface MaterialApiItem {
  materialId: number;
  classId: number;
  title: string;
  description: string;
  fileName: string;
  fileType: string;
  fileSize: number;
  fileUrl: string;
  createdAt: string;
  updatedAt: string;
}

export interface BoardOfficeMaterialItem extends MaterialApiItem {
  baanTitle: string;
}

export interface AnnouncementQueryParams {
  baan?: string;
  subject?: string;
  sortByOrder?: "asc" | "desc";
  page?: number;
  limit?: number;
}

export interface MaterialQueryParams {
  page?: number;
  limit?: number;
  sortBy?: string;
  sortByOrder?: "asc" | "desc";
}

export interface PhaseApiRawResponse {
  status: string;
  current_phase?: Phase;
  currentPhase?: Phase;
}
