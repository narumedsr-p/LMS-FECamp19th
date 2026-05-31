"use client";

import { Avatar, AvatarFallback } from "@/components/ui/avatar";
import { useBoard } from "@/hooks/useApi";
import { useSession } from "next-auth/react";
import { useSearchParams } from "next/navigation";

export function ChatHeader() {
  const { data: session } = useSession();
  const searchParams = useSearchParams();
  const boardId = searchParams.get("boardId") ?? "";
  const { data: boardData } = useBoard(boardId);

  const name = session?.user?.name?.trim() || "";
  const surname = session?.user?.surname?.trim() || "";

  const initials =
    name || surname ? `${name[0] || ""}${surname[0] || ""}`.toUpperCase() : "U";

  return (
    <section className="bg-brown-main flex items-center gap-3 px-6 py-3">
      <svg width="0" height="0" className="absolute">
        <defs>
          <clipPath id="roundedDiamond" clipPathUnits="objectBoundingBox">
            <path d="M0.5,0 C0.54,0 0.58,0.02 0.62,0.06 L0.94,0.38 C0.98,0.42 1,0.46 1,0.5 C1,0.54 0.98,0.58 0.94,0.62 L0.62,0.94 C0.58,0.98 0.54,1 0.5,1 C0.46,1 0.42,0.98 0.38,0.94 L0.06,0.62 C0.02,0.58 0,0.54 0,0.5 C0,0.46 0.02,0.42 0.06,0.38 L0.38,0.06 C0.42,0.02 0.46,0 0.5,0 Z" />
          </clipPath>
        </defs>
      </svg>
      <div className="bg-cream-main flex h-12 w-12 items-center justify-center [clip-path:url(#roundedDiamond)]">
        <Avatar className="h-10 w-10 [clip-path:url(#roundedDiamond)]">
          <AvatarFallback className="bg-cream-C text-sm font-semibold">
            {initials}
          </AvatarFallback>
        </Avatar>
      </div>
      <div className="flex flex-col">
        {boardData?.data?.topic && (
          <h1 className="text-tan-B text-lg font-semibold">
            {boardData.data.topic}
          </h1>
        )}
      </div>
    </section>
  );
}
