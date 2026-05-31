import { Card, CardHeader, CardTitle, CardContent } from "@/components/ui/card";
import { InfoRow } from "./InfoRow";
import type { UserProfile } from "@/types/accountTypes";

export function HealthInfoCard({ profile }: { profile: UserProfile }) {
  return (
    <Card className="w-full bg-cream-A border border-tan-main rounded-xl">
      <CardHeader className="text-lg font-bold"><CardTitle>ข้อมูลด้านสุขภาพ</CardTitle></CardHeader>
      <CardContent className="grid grid-cols-2 gap-x-12 gap-y-6 text-sm">
        <InfoRow label="โรคประจำตัว" value={profile.medicalCondition || "-"} />
        <InfoRow label="การแพ้ยา" value={profile.drugAllergy || "-"} />
        <InfoRow label="การแพ้อาหาร" value={profile.foodInfo || "-"} />
        <InfoRow label="ยาที่ใช้อยู่" value={profile.medicine || "-"} />
      </CardContent>
    </Card>
  );
}