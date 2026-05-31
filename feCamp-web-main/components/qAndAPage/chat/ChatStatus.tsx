import { Interact } from "@/types/messageTypes";
import Image from "next/image";
import { RefObject } from "react";
import { ChatInputHandle } from "./ChatInput";

interface ChatStatusProps {
  isResolved: boolean;
  isStaff: boolean;
  isCamper: boolean;
  isOwner: boolean;
  isUpdating: boolean;
  interactions: Array<Interact>;
  handleToggleResolved: (e: React.MouseEvent) => void;
  chatInputRef: RefObject<ChatInputHandle | null>;
}

export function ChatStatus({
  isResolved,
  isStaff,
  isCamper,
  isOwner,
  isUpdating,
  interactions,
  handleToggleResolved,
  chatInputRef,
}: ChatStatusProps) {
  if (interactions.length === 0) return null;

  const lastMessage = interactions[interactions.length - 1];
  const isLastMessageFromStaff = lastMessage?.author?.roles?.includes("VCK") ?? false;

  if (isResolved) {
    return (
      <div className="mt-4 flex items-center gap-4 py-2">
        <div className="bg-tan-B h-px flex-1" />
        <div className="text-tan-B text-sm font-semibold italic">
          น้องเข้าใจแล้ว!
        </div>
        <div className="bg-tan-B h-px flex-1" />
      </div>
    );
  }

  return (
    <div className="mt-4">
      {isStaff && (
        <div className="flex items-center gap-4 py-2">
          <div className="bg-tan-B h-px flex-1" />
          <div className="text-sm italic">
            {isLastMessageFromStaff ? (
              <span className="text-tan-B">กำลังรอน้องตอบกลับ...</span>
            ) : (
              <span className="animate-pulse font-medium text-tan-B">
                กำลังรอพี่วิชาการตอบกลับ...
              </span>
            )}
          </div>
          <div className="bg-tan-B h-px flex-1" />
        </div>
      )}

      {isCamper && (
        <div className="w-full">
          {!isLastMessageFromStaff ? (
            <div className="flex items-center gap-4 py-2">
              <div className="bg-tan-B h-px flex-1" />
              <div className="text-tan-B text-sm font-medium italic">
                กำลังรอพี่วิชาการ...
              </div>
              <div className="bg-tan-B h-px flex-1" />
            </div>
          ) : (
            <div className="border-tan-B flex flex-col items-center space-y-3 border-t py-4">
              <p className="text-tan-B text-xs font-semibold tracking-widest uppercase">
                พี่วิชาการตอบกลับแล้ว
              </p>

              {isOwner && (
                <div className="flex items-center gap-4">
                  <div
                    onClick={handleToggleResolved}
                    className={`cursor-pointer transition-all active:scale-95 ${
                      isUpdating ? "pointer-events-none opacity-50" : ""
                    }`}
                  >
                    <Image
                      src="/qAndA/ButtonUnderstand.png"
                      alt="Button Understand"
                      width={80}
                      height={80}
                      className="object-contain"
                    />
                  </div>
                  <div
                    onClick={() => chatInputRef.current?.focus()}
                    className={`cursor-pointer transition-all active:scale-95 ${
                      isUpdating ? "pointer-events-none opacity-50" : ""
                    }`}
                  >
                    <Image
                      src="/qAndA/ButtonMoreQuestion.png"
                      alt="Button More Question"
                      width={80}
                      height={80}
                      className="object-contain"
                    />
                  </div>
                </div>
              )}
            </div>
          )}
        </div>
      )}
    </div>
  );
}
