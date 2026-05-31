import { Card, CardHeader, CardTitle, CardContent } from "@/components/ui/card";
import { InfoRow } from "./InfoRow";
import type { UserProfile, StaffProfile } from "@/types/accountTypes";

export function BasicInfoCard({ profile }: { profile: UserProfile }) {
  const isCamper = profile.profileType === "CAMPER";
  const staff = !isCamper ? (profile as StaffProfile) : null;
  return (
    <Card className="w-full bg-cream-A border border-tan-main rounded-xl">
      <CardHeader className="text-lg font-bold"><CardTitle>ข้อมูลเบื้องต้น</CardTitle></CardHeader>
      <CardContent className="grid grid-cols-2 gap-x-12 gap-y-6 text-sm">
        <InfoRow label="ประเภทผู้ใช้" value={isCamper ? "Camper" : "Staff"} full />
        <InfoRow label="ชื่อจริง" value={profile.name} />
        <InfoRow label="นามสกุล" value={profile.surname} />
        <InfoRow label="ชื่อเล่น" value={profile.nickname} />
        <InfoRow label="อีเมล" value={profile.contactEmail} full />
        <InfoRow label="เบอร์โทรศัพท์" value={profile.contactTel ?? "-"} full />
        {staff && <InfoRow label="ภาควิชา" value={staff.engineerDepartment ?? "-"} />}
        {staff && <InfoRow label="FE Year" value={staff.feYear} />}
      </CardContent>
    </Card>
  );
}