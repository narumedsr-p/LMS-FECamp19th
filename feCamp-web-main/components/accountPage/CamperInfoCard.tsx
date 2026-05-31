import { Card, CardHeader, CardTitle, CardContent } from "@/components/ui/card";
import { InfoRow } from "./InfoRow";
import type { CamperProfile, BaanData } from "@/types/accountTypes";

interface Props {
  camper: CamperProfile;
  baan: BaanData | null;
}

export function CamperInfoCard({ camper, baan }: Props) {
  return (
    <Card className="w-full bg-cream-A border border-tan-main rounded-xl">
      <CardHeader className="text-lg font-bold"><CardTitle>ข้อมูลน้องค่าย</CardTitle></CardHeader>
      <CardContent className="grid grid-cols-2 gap-x-12 gap-y-6 text-sm">
        <InfoRow label="โรงเรียน" value={camper.school} />
        <InfoRow label="บ้าน" value={baan?.title ?? "-"} />
        <InfoRow label="เบอร์ติดต่อฉุกเฉิน" value={camper.parentTel} />
        <InfoRow label="ความสัมพันธ์กับเบอร์ติดต่อฉุกเฉิน" value={camper.parentRelation} />
      </CardContent>
    </Card>
  );
}