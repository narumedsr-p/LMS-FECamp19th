export interface CamperProfile {
  profileType: "CAMPER";
  userId: number;
  name: string;
  surname: string;
  nickname?: string;
  contactEmail?: string;
  contactTel?: string;
  parentTel?: string;
  parentRelation?: string;
  school?: string;
  feYear?: number;
  medicalCondition?: string;
  drugAllergy?: string;
  foodInfo?: string;
  shirtSize?: string;
  medicine?: string;
  idLine?: string;
  certificate?: string;
  topCertificate?: string;
}

export interface StaffProfile {
  profileType: "STAFF";
  userId: number;
  name: string;
  surname: string;
  nickname?: string;
  contactEmail?: string;
  contactTel?: string;
  engineerDepartment?: string;
  feYear?: number;
  medicalCondition?: string;
  drugAllergy?: string;
  foodInfo?: string;
  shirtSize?: string;
  medicine?: string;
  idLine?: string;
}

export type UserProfile = CamperProfile | StaffProfile;

export interface BaanData {
  baanId: number;
  title: string;
}

export interface ScoreEntry {
  subject: string;
  score: number;
  gradedAt: string;
}

export interface SubjectStatistics {
  mean: number;
  median: number;
  max: number;
  min: number;
  sd: number;
  percentile: number;
  scoreRange: string;
}

export interface StatisticsResponse {
  testType: string;
  statistics: SubjectStatistics;
}