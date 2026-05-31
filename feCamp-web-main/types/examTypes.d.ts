export interface ExamVenueItem {
  examId: string;
  testType: "PRETEST" | "MIDTERM" | "FINAL";
  building: string;
  room: string;
  seat: number;
}

export interface ExamVenueResponse {
  status: string;
  data: Array<ExamVenueItem>;
  timestamp: string;
}