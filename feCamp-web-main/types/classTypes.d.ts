// ENUMS
export type subject = "TPAT3" | "MATHS" | "PHYSICS" | "CHEMISTRY";
export type testType = "PRETEST" | "POSTTEST";
export type qType = "SAQ" | "MCQ";

export interface CamperAnswer {
  answerId: number;
  answers: string;
  camperId: number;
  questionNumber: number;
  testType: TESTTYPE;
  subject: SUBJECT;
  qType: QTYPE;
}

export interface ExamSolution {
  solutionId: number;
  testType: TESTTYPE;
  subject: SUBJECT;
  qType: QTYPE;
  questionNumber: number;
  exams: string;
  solutions: string;
}

export interface Score {
  scoreId: number;
  camperId: number;
  testType: TESTTYPE;
  subject: SUBJECT;
  gradedAt: string;
  score: number;
}

export interface Baan {
  baanId: number;
  title: string;
  description: string;
}

export interface Classroom {
  classId: number;
  subject: SUBJECT;
  baanId: number;
}

export interface ClassroomInfo {
  classId: number;
  baanId: number;
  baanTitle: string;
}

export interface ClassroomsBySubject {
  subject: subject;
  classrooms: Array<ClassroomInfo>;
}

export interface ClassroomsBySubjectResponse {
  status: string;
  data: Array<ClassroomsBySubject>;
}

export interface Schedule {
  scheduleId: number;
  startTime: string;
  endTime: string;
  classId: number;
}

export interface Material {
  materialId: number;
  title: string;
  description: string;
  modifiedAt: string;
  fileUrl: string;
  classId: number;
}

export interface Announcement {
  announcementId: number;
  title: string;
  description: string;
  announcedAt: string;
  classId: number;
}

export interface Attendance {
  attendanceId: number;
  date: string;
  title: string;
  description: string;
}

export interface AttendanceLog {
  attendanceLogId: number;
  camperId: number;
  staffId: Nullable<number>;
  attendanceId: number;
  timestamp: string;
}

export interface Feedback {
  feedbackId: number;
  title: string;
  description: string;
  datetime: string;
  classId: Nullable<number>;
}

export interface Remark {
  remarkId: number;
  staffId: Nullable<number>;
  title: string;
  note: string;
  createdAt: string;
  baanId: number;
  staffNickname: string;
}

export interface RemarkVisitTime { 
  lastVisitTime: string, 
  currentVisitTime: string 
}

export interface Board {
  boardId: number;
  subject: SUBJECT;
  topic: string;
  description: string;
  classId: number;
  timestamp: string;
  resolved: boolean;
  camperId: Nullable<number>;
}

export interface Conversation {
  conversationId: number;
  message: string;
  userId: Nullable<number>;
  boardId: number;
  timestamp: string;
}
