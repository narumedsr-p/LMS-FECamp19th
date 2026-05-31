"use client";

import { useState } from "react";
import { Button } from "@/components/ui/button";
import { Textarea } from "@/components/ui/textarea";
import {
  Select,
  SelectContent,
  SelectItem,
  SelectTrigger,
  SelectValue,
} from "@/components/ui/select";
import { cn } from "@/lib/utils";
import type {
  SelectOption,
  SubjectOption,
  ClassFeedbackForm,
  RatingValue,
} from "@/types/feedbackTypes";
import type { subject } from "@/types/classTypes";

const subjects: Array<SubjectOption> = [
  { value: "TPAT3", label: "TPAT3" },
  { value: "MATHS", label: "คณิตศาสตร์" },
  { value: "PHYSICS", label: "ฟิสิกส์" },
  { value: "CHEMISTRY", label: "เคมี" },
];

const chapters: Record<subject, Array<SelectOption>> = {
  TPAT3: [
    { value: "1", label: "บทที่ 1 - ความสัมพันธ์และฟังก์ชัน" },
    { value: "2", label: "บทที่ 2 - การคิดวิเคราะห์" },
    { value: "3", label: "บทที่ 3 - การแก้ปัญหา" },
  ],
  MATHS: [
    { value: "1", label: "บทที่ 1 - แคลคูลัส" },
    { value: "2", label: "บทที่ 2 - สถิติ" },
    { value: "3", label: "บทที่ 3 - เมทริกซ์" },
  ],
  PHYSICS: [
    { value: "1", label: "บทที่ 1 - กลศาสตร์" },
    { value: "2", label: "บทที่ 2 - ไฟฟ้า" },
    { value: "3", label: "บทที่ 3 - คลื่น" },
  ],
  CHEMISTRY: [
    { value: "1", label: "บทที่ 1 - อะตอมและตารางธาตุ" },
    { value: "2", label: "บทที่ 2 - พันธะเคมี" },
    { value: "3", label: "บทที่ 3 - สมการเคมี" },
  ],
};

const satisfactionLevels: Array<SelectOption> = [
  { value: "1", label: "น้อยที่สุด" },
  { value: "2", label: "น้อย" },
  { value: "3", label: "ปานกลาง" },
  { value: "4", label: "มาก" },
  { value: "5", label: "มากที่สุด" },
];

const initialForm: ClassFeedbackForm = {
  subject: "",
  chapter: "",
  satisfaction: "",
  suggestion: "",
};

export function FeedbackClass() {
  const [form, setForm] = useState<ClassFeedbackForm>(initialForm);
  const [submitted, setSubmitted] = useState(false);

  const setField = <K extends keyof ClassFeedbackForm>(
    key: K,
    value: ClassFeedbackForm[K]
  ) => setForm((prev) => ({ ...prev, [key]: value }));

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    setSubmitted(true);
  };

  if (submitted) {
    return (
      <div className="flex flex-col items-center justify-center py-16 gap-4">
        <p className="text-xl font-semibold text-green-600">
          ส่ง Feedback เรียบร้อยแล้ว!
        </p>
        <Button variant="outline" onClick={() => { setForm(initialForm); setSubmitted(false); }}>
          ส่งอีกครั้ง
        </Button>
      </div>
    );
  }

  return (
    <form onSubmit={handleSubmit} className="flex flex-col gap-6">
      {/* Section 1: วิชาเรียน */}
      <div className="flex flex-col gap-2">
        <p className="text-sm font-medium flex items-center gap-2">
          <span className="inline-flex items-center justify-center w-5 h-5 rounded-full bg-muted text-muted-foreground text-xs font-semibold">1</span>
          วิชาเรียน
        </p>
        <Select
          value={form.subject}
          onValueChange={(val) => {
            setField("subject", val as subject);
            setField("chapter", "");
          }}
        >
          <SelectTrigger className="w-full">
            <SelectValue placeholder="เลือกวิชาเรียน" />
          </SelectTrigger>
          <SelectContent>
            {subjects.map((s) => (
              <SelectItem key={s.value} value={s.value}>
                {s.label}
              </SelectItem>
            ))}
          </SelectContent>
        </Select>
      </div>

      {/* Section 2: บทที่เรียน */}
      <div className="flex flex-col gap-2">
        <p className="text-sm font-medium flex items-center gap-2">
          <span className="inline-flex items-center justify-center w-5 h-5 rounded-full bg-muted text-muted-foreground text-xs font-semibold">2</span>
          บทที่เรียน
        </p>
        <Select
          value={form.chapter}
          onValueChange={(val) => setField("chapter", val)}
          disabled={!form.subject}
        >
          <SelectTrigger className="w-full">
            <SelectValue placeholder="เลือกบทที่เรียน" />
          </SelectTrigger>
          <SelectContent>
            {form.subject &&
              chapters[form.subject]?.map((c) => (
                <SelectItem key={c.value} value={c.value}>
                  {c.label}
                </SelectItem>
              ))}
          </SelectContent>
        </Select>
      </div>

      {/* Section 3: ความพึงพอใจ */}
      <div className="flex flex-col gap-2">
        <p className="text-sm font-medium flex items-center gap-2">
          <span className="inline-flex items-center justify-center w-5 h-5 rounded-full bg-muted text-muted-foreground text-xs font-semibold">3</span>
          ความพึงพอใจ
        </p>
        <div className="flex gap-2">
          {satisfactionLevels.map((level) => (
            <button
              key={level.value}
              type="button"
              onClick={() => setField("satisfaction", level.value as RatingValue)}
              className={cn(
                "flex-1 rounded-full border px-2 py-1.5 text-sm font-light transition-colors",
                form.satisfaction === level.value
                  ? "bg-muted border-muted-foreground text-foreground"
                  : "border-border bg-white text-foreground hover:border-foreground"
              )}
            >
              {level.label}
            </button>
          ))}
        </div>
      </div>

      {/* Section 4: ข้อเสนอแนะ */}
      <div className="flex flex-col gap-2">
        <p className="text-sm font-medium flex items-center gap-2">
          <span className="inline-flex items-center justify-center w-5 h-5 rounded-full bg-muted text-muted-foreground text-xs font-semibold">4</span>
          ข้อเสนอแนะ
        </p>
        <Textarea
          placeholder="เขียนความคิดเห็นของน้้องๆ ได้ที่นี่เลยย"
          className="min-h-25 resize-none"
          value={form.suggestion}
          onChange={(e) => setField("suggestion", e.target.value)}
        />
      </div>

      <div className="flex justify-center">
        <Button
          type="submit"
          variant="secondary"
          className="px-10"
        >
          ส่ง Feedback
        </Button>
      </div>
    </form>
  );
}
