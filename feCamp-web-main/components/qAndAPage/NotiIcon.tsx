"use client";

import { useGetAllBoardsUpdatedTime } from "@/hooks/useApi";
import { useSession } from "next-auth/react";
import Image from "next/image";
import Link from "next/link";
import { usePathname } from "next/navigation";
import { useEffect, useState } from "react";

export const STORAGE_KEY = (boardId: number) => `board_seen_${boardId}`;

export default function NotiIcon() {
  const { data: session } = useSession();
  const isStaff = session?.user?.profileType === "STAFF";
  const { data: boardsData } = useGetAllBoardsUpdatedTime();
  const [hasAnyNewUpdate, setHasAnyNewUpdate] = useState(false);
  const pathname = usePathname();
  const isQAndAPage = pathname?.includes("/qAndA");
  const isPretestPage = pathname?.includes("/pretest");
  const checkUpdates = () => {
    const boards = boardsData?.data ?? [];
    const anyNew = boards.some(
      (board: { boardId: number; updatedAt: string }) => {
        const lastSeen = localStorage.getItem(STORAGE_KEY(board.boardId));
        if (!lastSeen) return true;
        return new Date(board.updatedAt) > new Date(lastSeen);
      },
    );
    setHasAnyNewUpdate(anyNew);
  };

  useEffect(() => {
    checkUpdates();
  }, [boardsData]);

  useEffect(() => {
    window.addEventListener("boardSeen", checkUpdates);
    return () => window.removeEventListener("boardSeen", checkUpdates);
  }, [boardsData]);

  if (isQAndAPage || isPretestPage) return null;
  return (
    <Link
      href="/qAndA"
      className="group relative flex flex-col items-center gap-1"
    >
      <div className="bg-orange-A relative flex h-22 w-22 cursor-pointer items-center justify-center rounded-full shadow-lg transition-transform hover:scale-110 active:scale-95">
        <Image
          src="/qAndA/ChatOrange.png"
          alt="noti-icon"
          width={44}
          height={44}
          className="object-contain"
        />
        {hasAnyNewUpdate && (
          <Image
            src="/qAndA/NotiRedSmall.png"
            alt="notification-red"
            width={32}
            height={32}
            className="absolute right-1 bottom-1 object-contain"
          />
        )}
      </div>
      <div className="text-orange-main text-sm font-medium whitespace-nowrap">
        {isStaff ? "คำถามจากน้องๆ" : "ถามพี่วิชาการ"}
      </div>
    </Link>
  );
}
