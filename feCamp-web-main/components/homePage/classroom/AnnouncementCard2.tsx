"use client";

import { cn } from "@/lib/utils";
import * as React from "react";

interface AnnouncementCardProps extends React.HTMLAttributes<HTMLDivElement> {
  title: string;
  description: string;
  date: string;
  time?: string;
}

export function AnnouncementCard({
  className,
  title,
  description,
  date,
  time,
  ...props
}: AnnouncementCardProps) {
  return (
    <div
      className={cn(
        "relative flex w-full max-w-[360px] aspect-[360/200] overflow-hidden bg-[url('/classPage/announcementCardDesktop.png')] bg-[length:100%_100%] bg-no-repeat",
        "rounded-xl text-[#4a3319] drop-shadow-md transition-all duration-200 hover:-translate-y-1 hover:drop-shadow-lg",
        className
      )}
      {...props}
    >
      <div className="flex w-[70%] flex-col justify-start px-5 py-5">
        <h3 className="mb-2 text-base font-bold tracking-wide line-clamp-1">
          {title}
        </h3>
        <p className="whitespace-pre-line text-sm font-medium leading-snug line-clamp-4">
          {description}
        </p>
      </div>

      {/* ส่วนขวา: ปรับขนาดตัวอักษรให้พอดีกับแบบในรูป */}
      <div className="flex w-[30%] flex-col items-start justify-center gap-4 py-4 pl-6 pr-4">
        <div className="w-full">
          <p className="text-sm font-bold">วันที่</p>
          <p className="text-base font-bold">{date}</p>
          {/* ขยายเส้นให้ยาวขึ้นนิดนึง */}
          <div className="my-1.5 h-[2px] w-full max-w-[48px] bg-[#4a3319]/40" /> 
        </div>

        {time && (
          <div className="w-full">
            <p className="text-sm font-bold">เวลา</p>
            <p className="text-base font-bold">{time}</p>
          </div>
        )}
      </div>
    </div>
  );
}