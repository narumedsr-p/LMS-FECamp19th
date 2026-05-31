"use client";

import {
  DropdownMenu,
  DropdownMenuContent,
  DropdownMenuItem,
  DropdownMenuTrigger,
} from "@/components/ui/dropdown-menu";
import { useDeleteBoard, useUpdateBoard } from "@/hooks/useApi";
import type { Board } from "@/types/messageTypes";
import { CheckCircle, Circle, MoreVertical, Trash2 } from "lucide-react";
import Image from "next/image";
import { useRouter, useSearchParams } from "next/navigation";
import { useEffect } from "react";
import { toast } from "sonner";

interface BoardItemProps {
  board: Board;
  isActive: boolean;
  hasNewUpdate: boolean;
  onClick: () => void;
}

const STORAGE_KEY = (boardId: number) => `board_seen_${boardId}`;

export function BoardItem({
  board,
  isActive,
  hasNewUpdate,
  onClick,
}: BoardItemProps) {
  const router = useRouter();
  const searchParams = useSearchParams();

  const { mutate: updateBoard, isPending: isUpdating } = useUpdateBoard(
    String(board.boardId),
  );
  const { mutate: deleteBoard, isPending: isDeleting } = useDeleteBoard();

  // When this board is the active one, keep its "seen" marker in sync with
  // the latest updatedAt so the sidebar notification clears automatically.
  useEffect(() => {
    if (isActive) {
      const key = STORAGE_KEY(board.boardId);
      if (localStorage.getItem(key) !== board.updatedAt) {
        localStorage.setItem(key, board.updatedAt);
        window.dispatchEvent(new Event("boardSeen"));
      }
    }
  }, [isActive, board.updatedAt, board.boardId]);

  const handleToggleResolved = (e: React.MouseEvent) => {
    e.stopPropagation();
    const newResolvedState = !board.resolved;
    updateBoard(
      { resolved: newResolvedState },
      {
        onSuccess: () => {
          toast.success(
            newResolvedState ? "เข้าใจแล้ว ✅" : "เปลี่ยนเป็นยังไม่เข้าใจแล้ว",
          );
        },
        onError: (error) => {
          toast.error(
            `ไม่สามารถอัพเดทสถานะได้: ${error instanceof Error ? error.message : "เกิดข้อผิดพลาด"}`,
          );
        },
      },
    );
  };

  const handleDelete = (e: React.MouseEvent) => {
    e.stopPropagation();
    deleteBoard(String(board.boardId), {
      onSuccess: () => {
        toast.success("ลบคำถามสำเร็จ");
        if (isActive) {
          const params = new URLSearchParams(searchParams.toString());
          params.delete("boardId");
          router.push(`/qAndA?${params.toString()}`);
        }
      },
      onError: (error) => {
        toast.error(
          `ไม่สามารถลบคำถามได้: ${error instanceof Error ? error.message : "เกิดข้อผิดพลาด"}`,
        );
      },
    });
  };

  return (
    <div
      className={`relative flex cursor-pointer items-center gap-3 rounded-xl p-4 shadow-sm transition-colors ${
        isActive
          ? `bg-cream-main ring-2 ${board.resolved ? "ring-tan-B" : "ring-red-main"}`
          : "bg-cream-main hover:bg-cream-A"
      }`}
      onClick={onClick}
    >
      <div className="drop-shadow-xl">
        <div className="bg-cream-main flex h-15 w-15 items-center justify-center [clip-path:polygon(50%_0%,_100%_50%,_50%_100%,_0%_50%)]">
          <div className="bg-cream-C text-brown-main flex h-12 w-12 shrink-0 items-center justify-center font-bold [clip-path:polygon(50%_0%,_100%_50%,_50%_100%,_0%_50%)]">
            {(
              (board.firstname[0] ?? "") + (board.lastname[0] ?? "")
            ).toUpperCase()}
          </div>
        </div>
      </div>

      <div className="flex-1 overflow-hidden">
        <h4
          className={`truncate text-xl font-semibold ${
            board.resolved ? "text-tan-B" : "text-red-main"
          }`}
        >
          {board.topic}
        </h4>
        <p className="text-brown-main truncate text-xs">
          {board.description}
        </p>
      </div>

      {/* Show dropdown menu only if user is the owner */}
      {board.isOwner && (
        <DropdownMenu>
          <DropdownMenuTrigger
            onClick={(e) => e.stopPropagation()}
            className="hover:bg-cream-B shrink-0 cursor-pointer rounded-md p-1"
          >
            <MoreVertical className="text-brown-main h-4 w-4" />
          </DropdownMenuTrigger>
          <DropdownMenuContent align="end" className="bg-cream-B">
            <DropdownMenuItem
              onClick={handleToggleResolved}
              className="focus:bg-cream-C focus:text-brown-main text-brown-main cursor-pointer"
              disabled={isDeleting || isUpdating}
            >
              {board.resolved ? (
                <>
                  <Circle className="mr-2 h-4 w-4" />
                  ยังไม่เข้าใจ
                </>
              ) : (
                <>
                  <CheckCircle className="mr-2 h-4 w-4" />
                  เข้าใจแล้ว
                </>
              )}
            </DropdownMenuItem>
            <DropdownMenuItem
              onClick={handleDelete}
              className="text-red-main focus:bg-cream-C focus:text-red-main cursor-pointer"
              disabled={isDeleting || isUpdating}
            >
              <Trash2 className="mr-2 h-4 w-4" />
              ลบคำถาม
            </DropdownMenuItem>
          </DropdownMenuContent>
        </DropdownMenu>
      )}

      {hasNewUpdate && (
        <Image
          src={board.resolved ? "/qAndA/NotiCream.png" : "/qAndA/NotiRed.png"}
          alt="New update indicator"
          width={40}
          height={40}
          className="object-contain"
        />
      )}
    </div>
  );
}
