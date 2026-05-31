import { ChatHeader } from "@/components/qAndAPage/chat/ChatHeader";
import { ChatSection } from "@/components/qAndAPage/chat/ChatSection";
import { SidebarTrigger } from "@/components/ui/sidebar";
import Image from "next/image";
export default async function QAndAPage({
  searchParams,
}: {
  searchParams: Promise<{
    boardId?: string;
    isResolved: string;
    isOwner: string;
  }>;
}) {
  const { boardId, isResolved, isOwner } = await searchParams;
  const resolvedFlag = isResolved === "true";
  const OwnerFlag = isOwner === "true";
  return (
    <div className="bg-cream-main flex h-[calc(100dvh-4rem)] min-w-0 flex-col overflow-hidden">
      <ChatHeader />
      <SidebarTrigger />
      {boardId ? (
        <ChatSection
          boardId={boardId}
          isResolved={resolvedFlag}
          isOwner={OwnerFlag}
        />
      ) : (
        <div className="text-brown-B flex flex-1 flex-col items-center justify-center gap-4 text-4xl font-bold">
          เลือกคำถามจากด้านซ้ายเพื่อเริ่มแชท...
          <Image
            src="/qAndA/EmptyChatLogo.png"
            alt="Empty Chat Logo"
            width={200}
            height={200}
          />
        </div>
      )}
    </div>
  );
}
