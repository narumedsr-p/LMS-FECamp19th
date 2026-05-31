import Image from "next/image";
import { FC } from "react";
import { NoteCountProps } from "@/types/camperInfoTypes";
import { useCountRemark } from "@/hooks/useApi";
import { cn } from "@/lib/utils";

export const NoteCount: FC<NoteCountProps> = ({ userId, unreadRemarks }) => {
  const { data: noteCount } = useCountRemark(userId);
  return (
    <div className="inline-flex gap-1 absolute [@media(min-width:1420px)]:right-0 [@media(max-width:1419px)]:left-7 top-2 items-center">
      <Image src={unreadRemarks > 0 ? "/camperInfo/note.svg" : "/camperInfo/brownNote.svg"} className="w-3.5 h-3.5" height={14} width={14} alt="note" />
      <div className="relative w-fit">
        <div className={cn("w-5 text-[16px] text-brown-main font-semibold", unreadRemarks <= 0 ? "text-brown-B" : "text-brown-main")}>
          { noteCount?.data.count ?? 0 }
        </div>
        {unreadRemarks > 0 && (
          <div className="w-4 h-4 flex justify-center items-center rounded-full text-[10px] absolute -top-0.5 -right-0.5 text-cream-main bg-orange-main font-semibold">
            {unreadRemarks}
          </div>
        )}
      </div>
    </div>
  )
}