import { Camper } from "./userTypes";

export type Pair<T, U> = [T, U];

export interface CamperBaanSelectorProps {
  baanId: number | undefined;
  setBaanId: (baanId: number | undefined) => void;
}

export interface CamperSearchBarProps {
  setSearchString: (searchString: string) => void;
  className?: string;
}

export interface CamperTableProps {
  baanId: number | undefined;
  searchString: string;
}

export interface CamperTableHeadProps {
  className?: string;
  children: React.ReactNode;
}

export interface CamperTableCellProps {
  className?: string;
  children: React.ReactNode;
}

export interface AddNoteDialogProps {
  nickname: string;
  camperId: number;
  className?: string;
}

export interface NoteDialogProps {
  row: number | undefined;
  camper: Camper;
  setCurrentCamper: (camper: Camper | undefined) => void;
  camper: Camper;
  setCurrentCamper: (camper: Camper | undefined) => void;
}

export interface NoteProps {
  id: number;
  staffNickname: string;
  content: string;
  staffId: number | null;
  createdAt: string;
  remarkVisitTime: RemarkVisitTime;
}

export interface NoteCountProps {
  userId: number;
  unreadRemarks: number;
}

export interface CamperFieldCardProps {
  fields: Array<[src: string, label: string, value: number | string]>;
  className?: string;
  imgClassName?: string;
}

export interface CamperFilters {
  searchString: string;
  setSearchString: (searchString: string) => void;
  baanId: number | undefined;
  setBaanId: (baanId: number | undefined) => void;
}