"use client";

import { FC } from "react";
import { NoteProps } from "@/types/camperInfoTypes";
import { cn } from "@/lib/utils";
import { useDeleteRemark } from "@/hooks/useApi";
import { useSession } from "next-auth/react";
import Image from "next/image";
import { AlertDialog, AlertDialogAction, AlertDialogCancel, AlertDialogContent, AlertDialogDescription, AlertDialogFooter, AlertDialogHeader, AlertDialogTitle, AlertDialogTrigger } from "../ui/alert-dialog";

const DataTag: FC<{ className?: string, children: React.ReactNode }> = ({ className, children }) => {
  return (
    <div className={cn("text-sm font-semibold bg-orange-A flex items-center px-1.5 rounded-lg text-orange-main", className)}>
      {children}
    </div>
  )
}

export const Note: FC<NoteProps> = ({
  id,
  staffNickname,
  staffId,
  content,
  createdAt,
  remarkVisitTime,
}) => {
  const deleteRemark = useDeleteRemark();
  const { data: currentUser, status } = useSession();

  if (status === "loading") {
    return null;
  }

  const isCreator = currentUser?.user?.userId === staffId;

  const createdAtDate = new Date(createdAt + "Z");
  const lastVisitDate = remarkVisitTime?.lastVisitTime
    ? new Date(remarkVisitTime.lastVisitTime)
    : null;

  const now = Date.now();
  const nowDate = new Date();
  const TWELVE_HOURS = 12 * 60 * 60 * 1000;
  const timeDiff = Math.max(0, now - createdAtDate.getTime());
  const isWithin12Hours = timeDiff < TWELVE_HOURS;
  const isRecent = !!lastVisitDate && createdAtDate > lastVisitDate && isWithin12Hours && !isCreator;

  const isToday = createdAtDate.getFullYear() === nowDate.getFullYear() && createdAtDate.getMonth() === nowDate.getMonth() && createdAtDate.getDate() === nowDate.getDate();

  return (
    <div
      className={cn(
        "rounded-[10px] p-4 outline-2 -outline-offset-2 flex flex-col duration-300 gap-3",
        isRecent ? "outline-(--color-orange-main) bg-(--color-orange-B) hover:outline-orange-700" : "outline-(--color-cream-B) hover:outline-cream-C hover:bg-cream-A/50 bg-(--color-cream-main)",
      )}
    >
      <div className="flex justify-between">
        <div className="flex gap-1">
          {isRecent && <DataTag className="text-cream-main bg-orange-main"> New </DataTag>}
          <DataTag className={cn("", !isRecent && "bg-cream-B text-tan-main")}>
            {createdAtDate.toLocaleTimeString("th-TH", { hour: "2-digit", minute: "2-digit", timeZone: "Asia/Bangkok" })}
          </DataTag>
          <DataTag className={cn("", !isRecent && "bg-cream-B text-tan-main")}>
            {isToday ? "วันนี้" : `${createdAtDate.toLocaleDateString('th-TH', {
              year: 'numeric',
              month: 'short',
              day: 'numeric',
              timeZone: 'Asia/Bangkok',
            })}`}
          </DataTag>
          <DataTag className={cn("", !isRecent && "bg-cream-B text-tan-main", isCreator && "bg-tan-main text-cream-main", isRecent && "bg-orange-main text-cream-main")}>
            {isCreator ? "คุณ" : `พี่${staffNickname}`}
          </DataTag>
        </div>
        {currentUser?.user?.userId === staffId && (
          <AlertDialog>
            <AlertDialogTrigger asChild>
              <button
                className={cn("p-1.5 outline-cream-B rounded-full outline-2 -outline-offset-2 inline-flex duration-300 justify-center items-center", isRecent ? "outline-tan-main hover:bg-orange-main/50" : "outline-cream-B hover:bg-cream-B")}
              >
                <Image src="/camperInfo/trash.svg" alt="Delete Note" width={16} height={16} />
              </button>
            </AlertDialogTrigger>
            <AlertDialogContent className="bg-(--color-cream-main) w-fit rounded-none rounded-bl-[32px] rounded-br-[32px] gap-0 shadow-[0px_4px_4px_0px_rgba(0,0,0,0.30)] border-l-2 border-r-2 border-t-8 border-b-2 border-(--color-tan-main) inline-flex flex-col justify-center items-center">
              <AlertDialogHeader>
                <AlertDialogTitle className="text-brown-B h-5 text-xl font-semibold">คุณแน่ใจแล้วหรือไม่?</AlertDialogTitle>
                <AlertDialogDescription className="text-lg">
                  หากลบแล้วไม่สามารถกู้คืนได้อีก คุณต้องการลบโน๊ตนี้หรือไม่?
                </AlertDialogDescription>
              </AlertDialogHeader>
              < AlertDialogFooter className="mt-3">
                <AlertDialogCancel className="rounded-full flex justify-center hover:text-tan-B select-none items-center text-xl font-semibold leading-6 grow px-4 py-2 h-11 gap-0 bg-(--color-cream-main) text-(--color-tan-main) hover:bg-(--color-cream-B) transition-all hover:border-(--color-tan-B) border border-(--main-cream-B)">
                  <Image src="/camperInfo/cancel.svg" alt="Cancel Icon" width={24} height={24} className="mr-1" />
                  ยกเลิก
                </AlertDialogCancel>
                <AlertDialogAction onClick={() => deleteRemark.mutate(id)} className="rounded-full flex justify-center select-none items-center h-11 text-xl leading-6 grow px-4 py-2 font-semibold gap-0 bg-(--color-tan-main) text-(--color-cream-main) transition-all hover:bg-(--color-tan-B) disabled:opacity-50"
                >
                  <Image src="/camperInfo/check.svg" alt="Cancel Icon" width={24} height={24} className="mr-1" />
                  จัดไป
                </ AlertDialogAction>
              </AlertDialogFooter>
            </AlertDialogContent>
          </AlertDialog>
        )}
      </div>
      <span className="leading-4 text-[15px] text-brown-B font-semibold whitespace-pre-line">
        {content}
      </span>

    </div>
  );
};