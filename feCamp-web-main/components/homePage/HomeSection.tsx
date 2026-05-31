"use client";

import { useEffect, useState } from "react";
import { useSession } from "next-auth/react";
import { TopicBox } from "./TopicBox";
import { MyClassroomSection } from "./MyClassroomSection";
import { TableClassSection } from "./TableClassSection";
import { Select, SelectContent, SelectItem, SelectTrigger, SelectValue } from "@/components/ui/select";
import { useBaans } from "@/hooks/useApi";

interface Baan {
  baanId: number;
  title: string;
  scheduleUrl: string;
}

export const HomeSection = () => {
  const { data: currentUser } = useSession();
  const { data: baansRes } = useBaans();
  const [selectedBaanId, setSelectedBaanId] = useState<number | undefined>(undefined);

  const staffRoles = ["ROLE_NORMAL_STAFF", "ROLE_INFO_STAFF", "ROLE_BAAN_STAFF", "ROLE_VCK", "ROLE_NURSE", "ROLE_Register", "ROLE_Supply", "ROLE_ADMIN"];
  const isStaff = currentUser?.user.roles?.some((role) => staffRoles.includes(role)) ?? false;
  const baans: Array<Baan> = baansRes?.data ?? [];

  useEffect(() => {
    if (baans.length > 0 && selectedBaanId === undefined) {
      setSelectedBaanId(baans[0]?.baanId);
    }
  }, [baans, selectedBaanId]);
  const selectedBaan = baans.find((b) => b.baanId === selectedBaanId);

  if (!isStaff) {
    const camperBaan = baans.find((b) => b.baanId === currentUser?.user?.baanId);
    return (
      <>
        <MyClassroomSection />
        <TableClassSection scheduleUrl={camperBaan?.scheduleUrl} />
      </>
    );
  }

  return (
    <div className="w-full mb-7 relative pt-28 pl-2">
      <TopicBox src="/home/title/staffModeTitle.svg" />
      <div className="bg-tan-main/70 p-4 w-full min-h-18">
        <div className="flex items-center justify-between pl-4 pr-4 [@media(min-width:750px)]:pl-20.25">
          <div className="text-cream-A font-semibold [text-shadow:0px_4px_4px_rgb(0_0_0/0.25)] text-2xl font-text">
            <span className="[@media(min-width:750px)]:inline hidden ">เปลี่ยนหน้า HOME PAGE ของแต่ละบ้าน</span>
            <span className="[@media(min-width:750px)]:hidden">HOME PAGE</span>
          </div>
          <Select
            value={selectedBaanId?.toString() ?? ""}
            onValueChange={(val) => setSelectedBaanId(Number(val))}
          >
            <SelectTrigger className="w-36 [@media(min-width:750px)]:w-48 border-tan-main bg-cream-main text-tan-main cursor-pointer">
              <SelectValue placeholder="เลือกบ้าน" />
            </SelectTrigger>
            <SelectContent className="bg-cream-A text-brown-main">
              {baans.map((baan) => (
                <SelectItem key={baan.baanId} value={baan.baanId.toString()} className="focus:bg-cream-B cursor-pointer">
                  {baan.title}
                </SelectItem>
              ))}
            </SelectContent>
          </Select>
        </div>
      </div>
      {selectedBaanId && <MyClassroomSection baanId={selectedBaanId} />}
      {selectedBaanId && <TableClassSection scheduleUrl={selectedBaan?.scheduleUrl} />}
    </div>
  );
}