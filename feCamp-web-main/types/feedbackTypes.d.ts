import type { subject } from "./classTypes";

export type RatingValue = "1" | "2" | "3" | "4" | "5";

export interface SelectOption {
  value: string;
  label: string;
}

export interface SubjectOption {
  value: subject;
  label: string;
}

export interface ClassFeedbackForm {
  subject: subject | "";
  chapter: string;
  satisfaction: RatingValue | "";
  suggestion: string;
}

export interface CampFeedbackForm {
  campOverall: RatingValue | "";
  contentRating: RatingValue | "";
  teacherRating: RatingValue | "";
  facilityRating: RatingValue | "";
  foodRating: RatingValue | "";
  impression: string;
}

export interface RatingInputProps {
  value: RatingValue | "";
  onChange: (val: RatingValue) => void;
}
