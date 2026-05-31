export type profileType = "CAMPER" | "STAFF";
export type engineerDepartment =
  | "GEN"
  | "CP"
  | "IE"
  | "EE"
  | "ME"
  | "CHE"
  | "ENV"
  | "GE"
  | "PE"
  | "CE"
  | "SV"
  | "MT"
  | "NT"
  | "ICE"
  | "ADME"
  | "NANO"
  | "AI"
  | "AERO"
  | "CEDT"
  | "ChPE"
  | "SEMI";

export type roleName =
  | "ROLE_NORMAL_STAFF"
  | "ROLE_INFO_STAFF"
  | "ROLE_BAAN_STAFF"
  | "ROLE_VCK"
  | "ROLE_NURSE"
  | "ROLE_Register"
  | "ROLE_Supply"
  | "ROLE_ADMIN"
  | "FULL_ACCESS"
  | "FACTOR_PASSWORD";

export interface User {
  userId: number;
  username: string;
  password: string;
  profileType: PROFILETYPE;
}

export interface Role {
  roleId: number;
  roleName: RoleName;
}

export interface Permission {
  permissionId: number;
  permissionType: string;
}

export interface UserRole {
  userRoleId: number;
  userId: number;
  roleId: number;
}

export interface RolePermission {
  rolePermissionId: number;
  roleId: number;
  permissionId: number;
}

export interface Camper {
  userId: number;
  examId: number;
  baan: {
    baan_id: number;
    baan_name: string;
  },
  name: string;
  surname: string;
  nickname: string;
  contactTel: string;
  parentTel: string;
  parentRelation: string;
  school: string;
  contactEmail: string;
  idLine: string;
  feYear: number;
  healthInfo: string;
  foodInfo: string;
  certificate: string;
  shirtSize: string;
  medicine: string;
  drugAllergy: string;
  medicalCondition: string;
  gender: string;
  totalRemarks: number;
  unreadRemarks: number;
}

export interface Meta {
  totalItems: number;
  limit: number;
  totalPages: number;
  currentPage: number;
}

export interface Meta {
  totalItems: number;
  limit: number;
  totalPages: number;
  currentPage: number;
}

export interface Meta {
  totalItems: number;
  limit: number;
  totalPages: number;
  currentPage: number;
  totalRemarks: number;
}

export interface Meta {
  totalItems: number;
  limit: number;
  totalPages: number;
  currentPage: number;
}

export interface Staff {
  userId: number;
  baan: {
    baan_id: number;
    baan_name: string;
  };
  name: string;
  surname: string;
  nickname: string;
  contactTel: string;
  contactEmail: string;
  idLine: string;
  healthInfo: string;
  feYear: number;
  engineerDepartment: ENGINEERDEPARTMENT | null;
  medicalCondition: string;
  drugAllergy: string;
  medicine: string;
  foodInfo: string;
  gender: string ;
  shirtSize: string;
  profileType: string;
}