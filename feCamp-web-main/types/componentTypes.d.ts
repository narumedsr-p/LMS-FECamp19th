// Component Props Types

// Camper Info Components
export interface CamperSearchBarProps {
  setSearchString: (e: string) => void;
  className?: string;
}

export interface CamperBaanSelectorProps {
  baanId: number;
  setBaanId: (e: number) => void;
}

export interface CamperInfoChildrenProps {
  searchString: string;
  setSearchString: (e: string) => void;
  baanId: number;
  setBaanId: (e: number) => void;
}

export interface CamperInfoProps {
  className?: string;
  children: ({ searchString, setSearchString, baanId, setBaanId }: CamperInfoChildrenProps) => React.ReactNode;
}

export interface CamperTableProps {
  baanId: number;
  searchString?: string;
}

// Staff Info Components
export interface StaffSearchBarProps {
  setSearchString: (e: string) => void;
  className?: string;
}

export interface StaffBaanSelectorProps {
  baanIds: Array<Pair<number, boolean>>;
  setBaanIds: (e: Array<Pair<number, boolean>>) => void;
}

export interface StaffDepartmentSelectorProps {
  departments: Array<Pair<string, boolean>>;
  setDepartments: (e: Array<Pair<string, boolean>>) => void;
}

export interface StaffInfoProps {
  className?: string;
}

export interface StaffTableProps {
  baanIds?: Array<Pair<number, boolean>>;
  searchString?: string;
  departments?: Array<Pair<string, boolean>>;
}

export interface StaffTableHeadProps {
  className?: string;
  children: React.ReactNode;
}

export interface StaffTableCellProps {
  className?: string;
  children: React.ReactNode;
}

export interface StaffSelectorTriggerProps {
  noSelected: boolean;
  iconFileName: string;
  selectorName: string;
  itemPrefix: string;
  isOpen: boolean;
  selectorList: Array<Pair<number, boolean>> | Array<Pair<string, boolean>>;
}

