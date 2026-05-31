"use client";
import { Button } from "@/components/ui/button";
import {
  Select,
  SelectContent,
  SelectItem,
  SelectTrigger,
  SelectValue,
} from "@/components/ui/select";
import {
  Sidebar,
  SidebarContent,
  SidebarHeader,
} from "@/components/ui/sidebar";
import { Skeleton } from "@/components/ui/skeleton";
import { useBoards } from "@/hooks/useApi";
import { BOARD_LIMIT, SUBJECTS } from "@/lib/constants";
import type { Board } from "@/types/messageTypes";
import { Check } from "lucide-react";
import { useSession } from "next-auth/react";
import { useRouter, useSearchParams } from "next/navigation";
import { useEffect, useMemo, useState } from "react";
import { STORAGE_KEY } from "../NotiIcon";
import { CreateBoardDialog } from "../dialog/CreateBoardDialog";
import { BoardItem } from "./BoardItem";
import { PaginationQna } from "./PaginationQna";

export function QAndASidebar() {
  const router = useRouter();
  const searchParams = useSearchParams();
  const activeBoardId = searchParams.get("boardId");
  const page = Number(searchParams.get("page")) || 1;
  const resolvedParamStr = searchParams.get("resolved");
  const onlyMeParamStr = searchParams.get("onlyMe");
  const subject = searchParams.get("subject") ?? undefined;

  const onlyMe =
    onlyMeParamStr === "true"
      ? true
      : onlyMeParamStr === "false"
        ? false
        : undefined;
  const resolved =
    resolvedParamStr === "true"
      ? true
      : resolvedParamStr === "false"
        ? false
        : null;

  const { data: session } = useSession();
  const isStaff = session?.user?.profileType === "STAFF";
  const isCamper = session?.user?.profileType === "CAMPER";

  const { data, isLoading } = useBoards({
    page,
    limit: BOARD_LIMIT,
    onlyMe,
    resolved,
    subject,
  });
  const boards = data?.data ?? [];
  const meta = data?.meta;

  const [seenVersion, setSeenVersion] = useState(0);
  useEffect(() => {
    const handler = () => setSeenVersion((v) => v + 1);
    window.addEventListener("boardSeen", handler);
    return () => window.removeEventListener("boardSeen", handler);
  }, []);

  const seenMap = useMemo(() => {
    const map: Record<number, string | null> = {};
    if (typeof window === "undefined") return map;
    boards.forEach((b: Board) => {
      map[b.boardId] = localStorage.getItem(STORAGE_KEY(b.boardId));
    });
    return map;
  }, [boards, seenVersion]);

  return (
    <Sidebar className="pt-16">
      <SidebarHeader className="font-text bg-brown-main flex flex-row items-center justify-between gap-2 p-4 text-sm">
        <span className="text-cream-main">
          คำถามทั้งหมด : {meta?.totalItems ?? 0} คำถาม
        </span>

        <div className="flex gap-2">
          <svg width="0" height="0" className="absolute">
            <defs>
              <clipPath id="roundedDiamond" clipPathUnits="objectBoundingBox">
                <path d="M0.5,0 C0.54,0 0.58,0.02 0.62,0.06 L0.94,0.38 C0.98,0.42 1,0.46 1,0.5 C1,0.54 0.98,0.58 0.94,0.62 L0.62,0.94 C0.58,0.98 0.54,1 0.5,1 C0.46,1 0.42,0.98 0.38,0.94 L0.06,0.62 C0.02,0.58 0,0.54 0,0.5 C0,0.46 0.02,0.42 0.06,0.38 L0.38,0.06 C0.42,0.02 0.46,0 0.5,0 Z" />
              </clipPath>
            </defs>
          </svg>
          {isStaff && (
            <Button
              variant="ghost"
              size="sm"
              onClick={() => {
                const nextResolved = resolved === false ? null : false;
                const params = new URLSearchParams(searchParams.toString());
                if (nextResolved === null) {
                  params.delete("resolved");
                } else {
                  params.set("resolved", String(nextResolved));
                }
                params.set("page", "1");
                router.push(`/qAndA?${params.toString()}`);
              }}
              className="hover:bg-brown-main hover:text-cream-main text-tan-main flex cursor-pointer items-center rounded-full text-xs font-normal transition-colors"
            >
              <div className="flex items-center p-5">
                <div
                  className={`flex h-6 w-6 items-center justify-center [clip-path:url(#roundedDiamond)] ${
                    resolved === false ? "bg-brown-A" : "bg-cream-main"
                  }`}
                >
                  <div
                    className={`flex h-[75%] w-[75%] items-center justify-center [clip-path:url(#roundedDiamond)] ${
                      resolved === false ? "bg-brown-A" : "bg-brown-main"
                    }`}
                  >
                    {resolved === false && (
                      <Check
                        className="text-cream-main h-3 w-3"
                        strokeWidth={4}
                      />
                    )}
                  </div>
                </div>
              </div>
              <span className="pr-4">ยังไม่เข้าใจ</span>
            </Button>
          )}

          {isCamper && (
            <Button
              variant="ghost"
              size="sm"
              onClick={() => {
                const nextOnlyMe = !onlyMe;
                const params = new URLSearchParams(searchParams.toString());
                params.set("onlyMe", String(nextOnlyMe));
                params.set("page", "1");
                router.push(`/qAndA?${params.toString()}`);
              }}
              className="hover:bg-brown-main hover:text-cream-main text-tan-main flex cursor-pointer items-center rounded-full text-xs font-normal transition-colors"
            >
              <div className="flex items-center p-5">
                <div
                  className={`flex h-6 w-6 items-center justify-center [clip-path:url(#roundedDiamond)] ${
                    onlyMe ? "bg-brown-A" : "bg-cream-main"
                  }`}
                >
                  <div
                    className={`flex h-[75%] w-[75%] items-center justify-center [clip-path:url(#roundedDiamond)] ${
                      onlyMe ? "bg-brown-A" : "bg-brown-main"
                    }`}
                  >
                    {onlyMe && (
                      <Check
                        className="text-cream-main h-3 w-3"
                        strokeWidth={4}
                      />
                    )}
                  </div>
                </div>
              </div>
              <span className="text-cream-main pr-4">เฉพาะของฉัน</span>
            </Button>
          )}
        </div>
      </SidebarHeader>

      <SidebarContent className="bg-cream-C gap-3 p-3">
        <span className="text-brown-B text-md font-bold">วิชา</span>
        <Select
          value={subject ?? "all"}
          onValueChange={(val) => {
            const params = new URLSearchParams(searchParams.toString());
            if (val === "all") {
              params.delete("subject");
            } else {
              params.set("subject", val);
            }
            params.set("page", "1");
            router.push(`/qAndA?${params.toString()}`);
          }}
        >
          <SelectTrigger className="bg-cream-main text-brown-main border-brown-main h-7 w-full cursor-pointer rounded-full text-xs sm:w-80">
            <SelectValue placeholder="ทุกวิชา" />
          </SelectTrigger>
          <SelectContent className="bg-cream-A border-tan-B">
            <SelectItem
              value="all"
              className="focus:bg-cream-B focus:text-brown-main cursor-pointer text-xs"
            >
              ทุกวิชา
            </SelectItem>
            {SUBJECTS.map((s) => (
              <SelectItem
                key={s}
                value={s}
                className="focus:bg-cream-B focus:text-brown-main cursor-pointer text-xs"
              >
                {s}
              </SelectItem>
            ))}
          </SelectContent>
        </Select>
        {isLoading &&
          Array.from({ length: 3 }).map((_, i) => (
            <Skeleton key={i} className="bg-cream-main h-20 rounded-xl" />
          ))}
        <CreateBoardDialog />
        {boards.map((board: Board) => {
          const isActive = activeBoardId === String(board.boardId);
          const seen = seenMap[board.boardId];
          const hasNewUpdate =
            !isActive && (seen == null || seen !== board.updatedAt);
          return (
            <BoardItem
              key={board.boardId}
              board={board}
              isActive={isActive}
              hasNewUpdate={hasNewUpdate}
              onClick={() => {
                const params = new URLSearchParams(searchParams.toString());
                params.set("boardId", String(board.boardId));
                params.set("page", page.toString());
                params.set("isResolved", String(board.resolved));
                params.set("isOwner", String(board.isOwner));
                localStorage.setItem(
                  STORAGE_KEY(board.boardId),
                  board.updatedAt,
                );
                window.dispatchEvent(new Event("boardSeen"));
                router.push(`/qAndA?${params.toString()}`);
              }}
            />
          );
        })}

        {meta && meta.totalPages > 1 && (
          <PaginationQna
            meta={meta}
            baseUrl="/qAndA"
            resolved={resolved}
            onlyMe={onlyMe}
            subject={subject}
          />
        )}
      </SidebarContent>
    </Sidebar>
  );
}
