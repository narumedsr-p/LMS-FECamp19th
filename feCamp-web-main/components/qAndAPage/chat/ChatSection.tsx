"use client";

import {
  ChatInput,
  ChatInputHandle,
} from "@/components/qAndAPage/chat/ChatInput";
import { ImageLightbox } from "@/components/qAndAPage/chat/ImageLightbox";
import { MessageBubble } from "@/components/qAndAPage/chat/MessageBubble";
import { STORAGE_KEY } from "@/components/qAndAPage/NotiIcon";
import {
  useBoard,
  useBoardInteractionsInfinite,
  useCreateInteraction,
  useDeleteInteraction,
  useUpdateBoard,
  useUpdateInteraction,
} from "@/hooks/useApi";
import type { FileAttachment } from "@/types/messageTypes";
import { useSession } from "next-auth/react";
import { usePathname, useRouter, useSearchParams } from "next/navigation";
import { useEffect, useRef, useState } from "react";
import { toast } from "sonner";
import { ChatBubbleSkeleton } from "./ChatBubbleSkeleton";
import { ChatStatus } from "./ChatStatus";

interface ChatSectionProps {
  boardId: string;
  isResolved: boolean;
  isOwner: boolean;
}

export function ChatSection({
  boardId,
  isResolved,
  isOwner,
}: ChatSectionProps) {
  const router = useRouter();
  const pathname = usePathname();
  const searchParams = useSearchParams();

  const [inputValue, setInputValue] = useState("");
  const [pendingAttachments, setPendingAttachments] = useState<
    Array<FileAttachment>
  >([]);
  const [pendingFiles, setPendingFiles] = useState<Array<File>>([]);
  const [lightboxIndex, setLightboxIndex] = useState<number | null>(null);

  const topRef = useRef<HTMLDivElement>(null);
  const mainRef = useRef<HTMLDivElement>(null);
  const hasScrolledRef = useRef(false);
  const chatInputRef = useRef<ChatInputHandle>(null);

  // it will be used in future
  // const handleImageClick = (url: string) => {
  //   const index = allImageUrls.indexOf(url);
  //   if (index !== -1) setLightboxIndex(index);
  // };

  const {
    data: interactionsData,
    fetchNextPage,
    hasNextPage,
    isFetchingNextPage,
  } = useBoardInteractionsInfinite(boardId);
  const { mutate: updateBoard, isPending: isUpdating } =
    useUpdateBoard(boardId);
  const { data: boardData } = useBoard(boardId);
  const boardUpdatedAt = boardData?.data?.updatedAt;

  const { mutate: createInteraction } = useCreateInteraction(boardId);
  const { mutate: updateInteraction } = useUpdateInteraction(boardId);
  const { mutate: deleteInteraction } = useDeleteInteraction(boardId);

  const interactions = interactionsData?.pages.flatMap((p) => p.data) ?? [];

  const { data: session } = useSession();
  const isStaff = session?.user?.profileType === "STAFF";
  const isCamper = session?.user?.profileType === "CAMPER";

  useEffect(() => {
    hasScrolledRef.current = false;
  }, [boardId]);

  useEffect(() => {
    if (!boardUpdatedAt) return;
    const key = STORAGE_KEY(Number(boardId));
    if (localStorage.getItem(key) !== boardUpdatedAt) {
      localStorage.setItem(key, boardUpdatedAt);
      window.dispatchEvent(new CustomEvent("boardSeen"));
    }
  }, [boardUpdatedAt, boardId]);

  useEffect(() => {
    if (!hasScrolledRef.current && interactions.length > 0 && mainRef.current) {
      mainRef.current.scrollTop = mainRef.current.scrollHeight;
      hasScrolledRef.current = true;
    }
  }, [interactions.length]);

  useEffect(() => {
    const el = mainRef.current;
    if (!el || isFetchingNextPage) return;
    const prevScrollHeight = el.dataset.prevScrollHeight;
    const prevScrollTop = el.dataset.prevScrollTop;
    if (prevScrollHeight && prevScrollTop) {
      el.scrollTop =
        Number(prevScrollTop) + (el.scrollHeight - Number(prevScrollHeight));
      delete el.dataset.prevScrollHeight;
      delete el.dataset.prevScrollTop;
    }
  }, [interactions.length, isFetchingNextPage]);

  useEffect(() => {
    const el = topRef.current;
    if (!el) return;

    const observer = new IntersectionObserver(
      ([entry]) => {
        if (!entry?.isIntersecting || !hasNextPage || isFetchingNextPage)
          return;
        if (mainRef.current) {
          mainRef.current.dataset.prevScrollHeight = String(
            mainRef.current.scrollHeight,
          );
          mainRef.current.dataset.prevScrollTop = String(
            mainRef.current.scrollTop,
          );
        }
        fetchNextPage();
      },
      { threshold: 1.0 },
    );

    observer.observe(el);
    return () => observer.disconnect();
  }, [hasNextPage, isFetchingNextPage, fetchNextPage]);

  const allImageUrls = interactions.flatMap(
    (interact) =>
      interact.materialUrls?.filter((url) =>
        /\.(jpg|jpeg|png|gif|webp|svg)$/i.test(url),
      ) ?? [],
  );

  const handleImageClick = (url: string) => {
    const index = allImageUrls.indexOf(url);
    if (index !== -1) setLightboxIndex(index);
  };

  const handleSend = () => {
    const trimmed = inputValue.trim();
    if (!trimmed && pendingFiles.length === 0) return;
    createInteraction(
      {
        message: trimmed,
        files: pendingFiles.length > 0 ? pendingFiles : undefined,
      },
      {
        onError: (error) => {
          console.error("Send message Error:", error);
          toast.error(
            `ไม่สามารถส่งข้อความได้: ${(error as { message?: string }).message ?? "เกิดข้อผิดพลาด"}`,
          );
        },
      },
    );
    setInputValue("");
    setPendingAttachments([]);
    setPendingFiles([]);
  };

  const handleFileSelect = (files: FileList, type: "file" | "image") => {
    const filesArray = Array.from(files);
    const newAttachments: Array<FileAttachment> = filesArray.map((file) => ({
      id: crypto.randomUUID(),
      name: file.name,
      url: URL.createObjectURL(file),
      type,
      size: file.size,
    }));
    setPendingAttachments((prev) => [...prev, ...newAttachments]);
    setPendingFiles((prev) => [...prev, ...filesArray]);
  };
  const handleRemoveAttachment = (index: number) => {
    setPendingAttachments((prev) => prev.filter((_, i) => i !== index));
    setPendingFiles((prev) => prev.filter((_, i) => i !== index));
  };

  const handleEditMessage = (conversationId: number, newMessage: string) => {
    updateInteraction(
      { conversationId: String(conversationId), message: newMessage },
      {
        onSuccess: () => {
          toast.success("แก้ไขข้อความสำเร็จ");
        },
        onError: (error) => {
          console.error("Edit message Error:", error);
          toast.error(
            `ไม่สามารถแก้ไขข้อความได้: ${error instanceof Error ? error.message : "เกิดข้อผิดพลาด"}`,
          );
        },
      },
    );
  };

  const handleDeleteMessage = (conversationId: number) => {
    deleteInteraction(String(conversationId), {
      onSuccess: () => {
        toast.success("ลบข้อความสำเร็จ");
      },
      onError: (error) => {
        console.error("Delete message Error:", error);
        toast.error(
          `ไม่สามารถลบข้อความได้: ${error instanceof Error ? error.message : "เกิดข้อผิดพลาด"}`,
        );
      },
    });
  };
  const handleToggleResolved = (e: React.MouseEvent) => {
    e.stopPropagation();
    const newResolvedState = !isResolved;
    updateBoard(
      { resolved: newResolvedState },
      {
        onSuccess: () => {
          const params = new URLSearchParams(searchParams.toString());
          params.set("isResolved", String(newResolvedState));
          router.replace(`${pathname}?${params.toString()}`, { scroll: false });
          toast.success(
            newResolvedState ? "เข้าใจแล้ว ✅" : "เปลี่ยนเป็นยังไม่เข้าใจแล้ว",
          );
        },
        onError: (error) => {
          console.error("Update Board Error:", error);
          toast.error(
            `ไม่สามารถอัพเดทสถานะได้: ${error instanceof Error ? error.message : "เกิดข้อผิดพลาด"}`,
          );
        },
      },
    );
  };
  return (
    <>
      {lightboxIndex !== null && (
        <ImageLightbox
          urls={allImageUrls}
          initialIndex={lightboxIndex}
          onClose={() => setLightboxIndex(null)}
        />
      )}
      <main ref={mainRef} className="bg-cream-main flex-1 overflow-y-auto p-4">
        <div className="mx-auto flex max-w-4xl flex-col-reverse gap-4">
          <ChatStatus
            isResolved={isResolved}
            isStaff={isStaff}
            isCamper={isCamper}
            isOwner={isOwner}
            isUpdating={isUpdating}
            interactions={interactions}
            handleToggleResolved={handleToggleResolved}
            chatInputRef={chatInputRef}
          />
          {interactions.map((interact) => (
            <MessageBubble
              key={interact.conversationId}
              sender={interact.isOwner ? "user" : "other"}
              content={interact.message}
              timestamp={new Date(interact.createdAt + "Z").toLocaleTimeString(
                "en-US",
                { hour: "numeric", minute: "2-digit", hour12: true, timeZone: "Asia/Bangkok" },
              )}
              initials={interact.author.displayName
                .split(" ")
                .map((n) => n[0])
                .join("")
                .slice(0, 2)
                .toUpperCase()}
              isOwner={interact.isOwner}
              isStaff={interact.author.roles?.includes("VCK") ?? false}
              conversationId={interact.conversationId}
              onEdit={handleEditMessage}
              onDelete={handleDeleteMessage}
              onImageClick={handleImageClick}
              attachments={interact.materialUrls?.map((url, i) => ({
                id: String(i),
                name: url.split("/").pop() || `attachment-${i}`,
                url,
                type: /\.(jpg|jpeg|png|gif|webp|svg)$/i.test(url)
                  ? ("image" as const)
                  : ("file" as const),
              }))}
            />
          ))}
          {isFetchingNextPage && <ChatBubbleSkeleton />}
          <div ref={topRef} />
        </div>
      </main>
      <ChatInput
        value={inputValue}
        ref={chatInputRef}
        pendingAttachments={pendingAttachments}
        onRemoveAttachment={handleRemoveAttachment}
        onChange={setInputValue}
        onSend={handleSend}
        onFileSelect={handleFileSelect}
      />
    </>
  );
}
