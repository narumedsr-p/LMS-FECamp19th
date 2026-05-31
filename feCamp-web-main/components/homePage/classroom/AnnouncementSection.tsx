"use client";

import { AnnouncementCard } from "@/components/homePage/classroom/AnnouncementCard2";
import { Button } from "@/components/ui/button";
import { Check,  Megaphone, X } from "lucide-react";
import { useState } from "react";
import AddAnnouncementDialog from "./AddAnnouncementDialog";
import DeleteAnnouncementDialog from "./DeleteAnnouncementDialog";
import { api } from "@/lib/axios";
import { useAnnouncements, useClassroomById, useCurrentUser } from "@/hooks/useApi";
import Image from "next/image";
import { cn } from "@/lib/utils";
import { toast } from "sonner";

interface ProfileData {
  roles?: Array<string>;
  data?: {
    roles?: Array<string>;
  };
}

interface AnnouncementAPIResponse {
  announcementId: number;
  topic: string;
  message: string;
  createdAt: string;
  classId: number;
}

interface MappedAnnouncement {
  announcementId: number;
  title: string;
  description: string;
  announcedAt: string;
  classId: number;
}

interface AnnouncementSectionProps {
  classId: string; // 🌟 รับแค่ classId ตัวเดียวพอ
}

export default function AnnouncementSection({
  classId
}: AnnouncementSectionProps) {
  const [selectedIds, setSelectedIds] = useState<Array<number>>([]);
  const [isDeleteMode, setIsDeleteMode] = useState(false);
  const [isDeleting, setIsDeleting] = useState(false);
  const [isAddDialogOpen, setIsAddDialogOpen] = useState(false);
  const [isDeleteDialogOpen, setIsDeleteDialogOpen] = useState(false);
  const [viewData, setViewData] = useState<MappedAnnouncement | null>(null);

  const { data: meRes } = useCurrentUser();
  const { data: classRes } = useClassroomById(classId); // ดึงเพื่อเอา subjectName เผื่อต้องใช้
  const { data: announcementRes, refetch } = useAnnouncements();

  const userRoles: Array<string> = (meRes as ProfileData)?.roles || (meRes as ProfileData)?.data?.roles || [];

  const classroom = classRes?.data;
  const canAddAnnouncement = userRoles.includes("CREATE_ANNOUNCEMENT") || userRoles.includes("FULL_ACCESS")
  const canDeleteAnnouncement = userRoles.includes("DELETE_ANNOUNCEMENT") || userRoles.includes("FULL_ACCESS")
  const announcementList: Array<MappedAnnouncement> = announcementRes?.data
    ?.filter((item: AnnouncementAPIResponse) => item.classId === Number(classId))
    .map((item: AnnouncementAPIResponse) => ({
      announcementId: item.announcementId,
      title: item.topic,
      description: item.message,
      announcedAt: item.createdAt,
      classId: item.classId,
    })) || [];

  const toggleSelection = (id: number) => {
    if (selectedIds.includes(id)) {
      setSelectedIds(selectedIds.filter((itemId) => itemId !== id));
    } else {
      setSelectedIds((prev) =>
        prev.includes(id) ? prev.filter((item) => item !== id) : [...prev, id],
      );
    }
  };

  const handleDeleteClick = () => {
    if (selectedIds.length === 0) return;
    setIsDeleteDialogOpen(true);
  };

  const handleConfirmDelete = async () => {
    try {
      setIsDeleting(true);

      await api.delete("v1/announcements", {
        data: {
          announcementIds: selectedIds,
        },
      });

      await refetch();

      setSelectedIds([]);
      setIsDeleteMode(false);
      setIsDeleteDialogOpen(false);

    } catch (err) {
      console.error(err);
      toast.error("ลบไม่สำเร็จ");
    } finally {
      setIsDeleting(false);
    }
  };

  const handleAddSubmit = async (newData: {
    topic: string;
    message: string;
    baanIds: Array<number>;
  }) => {
    if (!classroom?.subject) return;

    try {
      const data = {
        topic: newData.topic,
        message: newData.message,
        baanIds: newData.baanIds,
      };

      await api.post(`v1/subjects/${classroom.subject}/announcements`, data);

      toast.success(`เพิ่มประกาศ "${newData.topic}" เรียบร้อย`);
      setIsAddDialogOpen(false);

      await refetch();

    } catch (err: unknown) {
      console.error("ERROR:", err);
      toast.error("เกิดข้อผิดพลาดในการเพิ่มประกาศ");
    }
  };

  return (
    <div className="my-10 px-8">
      <div className="mb-6 flex items-center gap-4 pb-4 ml-10 md:ml-30">
        <div className="relative size-8 flex items-center justify-center mr-3">
          <Image
            src="/classPage/noti.svg"
            alt="ประกาศ"
            fill
            className="object-contain"
            priority
          />
        </div>
        <h1 className="text-2xl font-bold">ประกาศ</h1>
      </div>

      <div className="flex flex-wrap justify-center gap-6 pb-4">
        {announcementList.length > 0 ? (
          announcementList.map((announce: MappedAnnouncement) => {
            const isSelected = selectedIds.includes(announce.announcementId);
            const dateObj = new Date(announce.announcedAt + "Z");

            return (
              <div
                key={announce.announcementId}
                className={`group relative w-full max-w-[360px] transition-all duration-200 cursor-pointer`} // <-- เพิ่ม cursor-pointer ให้รู้ว่ากดได้
                onClick={() => {
                  if (isDeleteMode) {
                    toggleSelection(announce.announcementId);
                  } else {
                    setViewData(announce);
                  }
                }}
              >
                {isDeleteMode && (
                  <div
                    className={`absolute -top-2 -right-2 z-20 flex h-8 w-8 items-center justify-center rounded-full border-2 shadow-md transition-all duration-200 ${isSelected
                      ? "bg-delete-btn border-delete-btn scale-110"
                      : "bg-card border-border hover:border-delete-btn"
                      } `}
                  >
                    <Check
                      className={`h-5 w-5 ${isSelected ? "text-foreground" : "text-transparent"
                        }`}
                    />
                  </div>
                )}

                <div
                  className={` ${isDeleteMode && !isSelected
                    ? "scale-95 opacity-60 grayscale-[50%]"
                    : "scale-100 opacity-100"
                    } ${isDeleteMode && isSelected ? "ring-delete-btn rounded-xl ring-2" : ""} pointer-events-none h-full transition-all duration-200`}
                >
                  <AnnouncementCard
                    date={dateObj.toLocaleDateString("th-TH", { day: "numeric", month: "short", timeZone: "Asia/Bangkok" })}

                    time={dateObj.toLocaleTimeString("th-TH", {
                      hour: "2-digit",
                      minute: "2-digit",
                      timeZone: "Asia/Bangkok",
                    }).replace(":", ".")}

                    title={announce.title}
                    description={announce.description}
                    className="h-full"
                  />
                </div>
              </div>
            );
          })
        ) : (
          <div className="text-muted-foreground border-border w-full rounded-lg border-2 border-dashed py-10 text-center">
            <Megaphone className="mx-auto mb-2 h-10 w-10 opacity-20" />
            <p>ยังไม่มีประกาศในขณะนี้</p>
          </div>
        )}
      </div>

      {(canAddAnnouncement || canDeleteAnnouncement) && (
        <div
          className={cn(
            "mt-4 flex gap-3 pt-4 transition-all duration-500 ease-in-out min-h-[50px] items-center",
            isDeleteMode
              ? "justify-center mr-0"
              : "justify-end mr-10 md:mr-40"
          )}
        >
          {!isDeleteMode ? (
            <div className="flex gap-3 animate-in fade-in duration-300">
              
              {canAddAnnouncement && (
                <button
                  onClick={() => setIsAddDialogOpen(true)}
                  className="relative transition-all duration-200 hover:scale-105 active:scale-95 drop-shadow-sm hover:drop-shadow-md"
                >
                  <Image
                    src="/classPage/addAnnouncementButton.png"
                    alt="เพิ่มประกาศ"
                    width={155}
                    height={42}
                    className="object-contain hidden sm:block"
                  />
                  <Image
                    src="/classPage/addAnnouncementButtonMobile.png"
                    alt="เพิ่มประกาศ"
                    width={32}
                    height={32}
                    className="object-contain block sm:hidden"
                  />
                </button>
              )}

              {canDeleteAnnouncement && (
                <button
                  onClick={() => setIsDeleteMode(true)}
                  className="relative transition-all duration-200 hover:scale-105 active:scale-95 drop-shadow-sm hover:drop-shadow-md"
                >
                  <Image
                    src="/classPage/deleteAnnouncementButton.png"
                    alt="ลบประกาศ"
                    width={155}
                    height={42}
                    className="object-contain hidden sm:block"
                  />
                  <Image
                    src="/classPage/deleteAnnouncementButtonMobile.png"
                    alt="ลบประกาศ"
                    width={32}
                    height={32}
                    className="object-contain block sm:hidden"
                  />
                </button>
              )}
            </div>
          ) : (
            canDeleteAnnouncement && (
              <div className="flex gap-3 animate-in fade-in zoom-in-95 duration-300">
                <button
                  onClick={() => {
                    setIsDeleteMode(false);
                    setSelectedIds([]);
                  }}
                  className="relative transition-all duration-200 hover:scale-105 active:scale-95 drop-shadow-sm hover:drop-shadow-md flex items-center justify-center"
                >
                  <Image
                    src="/classPage/plainButton.png"
                    alt="ปุ่มควบคุม"
                    width={155}
                    height={42}
                    className="object-contain"
                    priority
                  />
                  <span className="absolute inset-0 flex items-center justify-center text-[#4a3319] font-bold text-sm">
                    {selectedIds.length === 0 ? "ยกเลิก" : `เลือกแล้ว ${selectedIds.length}`}
                  </span>
                </button>

                <button
                  onClick={handleDeleteClick}
                  disabled={selectedIds.length === 0 || isDeleting}
                  className={cn(
                    "relative transition-all duration-200 drop-shadow-sm hover:drop-shadow-md",
                    selectedIds.length > 0 && !isDeleting ? "hover:scale-105 active:scale-95" : "opacity-50 grayscale cursor-not-allowed"
                  )}
                >
                  <Image
                    src="/classPage/deleteAnnouncementButton.png"
                    alt="ยืนยันการลบ"
                    width={155}
                    height={42}
                    className="object-contain"
                  />
                </button>
              </div>
            )
          )}
        </div>
      )}

      <AddAnnouncementDialog
        isOpen={isAddDialogOpen}
        onClose={() => setIsAddDialogOpen(false)}
        onSubmit={handleAddSubmit}
      />

      <DeleteAnnouncementDialog
        isOpen={isDeleteDialogOpen}
        onClose={() => setIsDeleteDialogOpen(false)}
        onConfirm={handleConfirmDelete}
        isLoading={isDeleting}
        count={selectedIds.length}
      />
      {viewData && (
        <div
          className="fixed inset-0 z-50 flex items-center justify-center bg-black/50 p-4 backdrop-blur-sm animate-in fade-in duration-300"
          onClick={() => setViewData(null)}
        >
          <div
            className={cn(
              "relative flex w-full max-w-[650px] aspect-[360/200] overflow-hidden",
              "bg-[url('/classPage/announcementCardDesktop.png')] bg-[length:100%_100%] bg-no-repeat",
              "rounded-2xl text-[#4a3319] shadow-2xl",
              "animate-in zoom-in-95 slide-in-from-bottom-4 duration-300 ease-out"
            )}
            onClick={(e) => e.stopPropagation()}
          >
            <Button
              variant="ghost"
              className="absolute right-2 top-2 z-50 h-10 w-10 rounded-full p-0 text-[#4a3319] hover:bg-black/10"
              onClick={() => setViewData(null)}
            >
              <X className="h-6 w-6" />
            </Button>

            <div className="flex w-[70%] flex-col justify-start py-8 pl-10 pr-4">
              <h3 className="mb-4 text-2xl font-bold tracking-wide pr-8">
                {viewData.title}
              </h3>

              <div className="overflow-y-auto pr-4">
                <p className="whitespace-pre-line text-base font-medium leading-relaxed">
                  {viewData.description}
                </p>
              </div>
            </div>

            <div className="flex w-[30%] flex-col justify-center gap-6 py-6 pl-8 pr-4">
              <div className="w-full">
                <p className="mb-1 text-sm font-bold opacity-90">วันที่</p>
                <p className="text-xl font-bold leading-none">
                  {new Date(viewData.announcedAt + "Z").toLocaleDateString("th-TH", { day: "numeric", month: "short", timeZone: "Asia/Bangkok" })}
                </p>
                <div className="my-2 h-[2px] w-14 bg-[#4a3319]/40" />
              </div>

              <div className="w-full">
                <p className="mb-1 text-sm font-bold opacity-90">เวลา</p>
                <p className="text-xl font-bold leading-none">
                  {new Date(viewData.announcedAt + "Z").toLocaleTimeString("th-TH", { hour: "2-digit", minute: "2-digit", timeZone: "Asia/Bangkok" }).replace(":", ".")}
                </p>
              </div>
            </div>
          </div>
        </div>
      )}
    </div>
  );
}
