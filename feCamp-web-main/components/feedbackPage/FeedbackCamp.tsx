"use client";

import { useState } from "react";
import { Button } from "@/components/ui/button";
import { Textarea } from "@/components/ui/textarea";
import { cn } from "@/lib/utils";
import type {
  SelectOption,
  CampFeedbackForm,
  RatingInputProps,
  RatingValue,
} from "@/types/feedbackTypes";

const satisfactionLevels: Array<SelectOption> = [
  { value: "1", label: "น้อยที่สุด" },
  { value: "2", label: "น้อย" },
  { value: "3", label: "ปานกลาง" },
  { value: "4", label: "มาก" },
  { value: "5", label: "มากที่สุด" },
];

function SatisfactionButtons({ value, onChange }: RatingInputProps) {
  return (
    <div className="flex gap-2">
      {satisfactionLevels.map((level) => (
        <button
          key={level.value}
          type="button"
          onClick={() => onChange(level.value as RatingValue)}
          className={cn(
            "flex-1 rounded-full border px-2 py-1.5 text-sm font-light transition-colors",
            value === level.value
              ? "bg-muted border-muted-foreground text-foreground"
              : "border-border bg-white text-foreground hover:border-foreground"
          )}
        >
          {level.label}
        </button>
      ))}
    </div>
  );
}

function RatingScale({ value, onChange }: RatingInputProps) {
  return (
    <div className="flex gap-2">
      {(["1", "2", "3", "4", "5"] as Array<RatingValue>).map((num) => (
        <button
          key={num}
          type="button"
          onClick={() => onChange(num)}
          className={cn(
            "h-9 w-9 rounded border text-sm font-medium transition-colors",
            value === num
              ? "bg-muted border-muted-foreground text-foreground"
              : "border-border bg-white text-foreground hover:border-foreground"
          )}
        >
          {num}
        </button>
      ))}
    </div>
  );
}

const initialForm: CampFeedbackForm = {
  campOverall: "",
  contentRating: "",
  teacherRating: "",
  facilityRating: "",
  foodRating: "",
  impression: "",
};

export function FeedbackCamp() {
  const [form, setForm] = useState<CampFeedbackForm>(initialForm);
  const [submitted, setSubmitted] = useState(false);

  const setField = <K extends keyof CampFeedbackForm>(
    key: K,
    value: CampFeedbackForm[K]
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
      {/* Section 1: ภาพรวมของค่าย */}
      <div className="flex flex-col gap-2">
        <p className="text-sm font-bold flex items-center gap-2">
          <span className="inline-flex items-center justify-center w-5 h-5 rounded-full bg-muted text-muted-foreground text-xs font-bold">1</span>
          ภาพรวมของค่าย
        </p>
        <SatisfactionButtons
          value={form.campOverall}
          onChange={(val) => setField("campOverall", val)}
        />
      </div>

      {/* Section 2: เนื้อหาวิชาการและการสอน */}
      <div className="flex flex-col gap-3">
        <p className="text-sm font-bold flex items-center gap-2">
          <span className="inline-flex items-center justify-center w-5 h-5 rounded-full bg-muted text-muted-foreground text-xs font-bold">2</span>
          เนื้อหาวิชาการและการสอน
        </p>
        <div className="grid grid-cols-1 sm:grid-cols-2 gap-4">
          <div className="flex flex-col gap-2 border border-border rounded-lg p-3">
            <p className="text-xs text-foreground">เนื้อหามีความเหมาะสม</p>
            <RatingScale
              value={form.contentRating}
              onChange={(val) => setField("contentRating", val)}
            />
          </div>
          <div className="flex flex-col gap-2 border border-border rounded-lg p-3">
            <p className="text-xs text-foreground">ผู้สอนให้คำแนะนำได้ชัดเจน</p>
            <RatingScale
              value={form.teacherRating}
              onChange={(val) => setField("teacherRating", val)}
            />
          </div>
        </div>
      </div>

      {/* Section 3: สถานที่และสิ่งอำนวยความสะดวก */}
      <div className="flex flex-col gap-2">
        <p className="text-sm font-bold flex items-center gap-2">
          <span className="inline-flex items-center justify-center w-5 h-5 rounded-full bg-muted text-muted-foreground text-xs font-bold">3</span>
          สถานที่และการจัดการ
        </p>
        <SatisfactionButtons
          value={form.facilityRating}
          onChange={(val) => setField("facilityRating", val)}
        />
      </div>

      {/* Section 4: อาหารและเครื่องดื่ม */}
      <div className="flex flex-col gap-2">
        <p className="text-sm font-bold flex items-center gap-2">
          <span className="inline-flex items-center justify-center w-5 h-5 rounded-full bg-muted text-muted-foreground text-xs font-bold">4</span>
          อาหารและเครื่องดื่ม
        </p>
        <SatisfactionButtons
          value={form.foodRating}
          onChange={(val) => setField("foodRating", val)}
        />
      </div>

      {/* Section 5: ความประทับใจและข้อเสนอแนะ */}
      <div className="flex flex-col gap-2">
        <p className="text-sm font-bold flex items-center gap-2">
          <span className="inline-flex items-center justify-center w-5 h-5 rounded-full bg-muted text-muted-foreground text-xs font-bold">5</span>
          ความประทับใจและข้อเสนอแนะ
        </p>
        <Textarea
          placeholder="เขียนความคิดเห็นของน้้องๆ ได้ที่นี่เลยย"
          className="min-h-25 resize-none"
          value={form.impression}
          onChange={(e) => setField("impression", e.target.value)}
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
