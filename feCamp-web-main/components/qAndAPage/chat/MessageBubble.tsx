"use client";

import { Avatar, AvatarFallback } from "@/components/ui/avatar";
import { Button } from "@/components/ui/button";
import { Input } from "@/components/ui/input";
import type { MessageBubbleProps } from "@/types/messageTypes";
import { Check, FileText, X } from "lucide-react";
import Image from "next/image";
import { useState } from "react";
import { MessageOptions } from "./MessageOptions";

export function MessageBubble({
  content,
  timestamp,
  initials,
  attachments,
  onImageClick,
  isOwner,
  isStaff,
  conversationId,
  onEdit,
  onDelete,
}: MessageBubbleProps) {
  const [isEditing, setIsEditing] = useState(false);
  const [editedMessage, setEditedMessage] = useState(content);

  const handleSaveEdit = () => {
    if (conversationId && onEdit && editedMessage.trim()) {
      onEdit(conversationId, editedMessage.trim());
      setIsEditing(false);
    }
  };

  const handleCancelEdit = () => {
    setEditedMessage(content);
    setIsEditing(false);
  };

  const handleDelete = () => {
    if (conversationId && onDelete) {
      onDelete(conversationId);
    }
  };

  return (
    <div className="flex items-start gap-3">
      <svg width="0" height="0" className="absolute">
        <defs>
          <clipPath id="roundedDiamond" clipPathUnits="objectBoundingBox">
            <path d="M0.5,0 C0.54,0 0.58,0.02 0.62,0.06 L0.94,0.38 C0.98,0.42 1,0.46 1,0.5 C1,0.54 0.98,0.58 0.94,0.62 L0.62,0.94 C0.58,0.98 0.54,1 0.5,1 C0.46,1 0.42,0.98 0.38,0.94 L0.06,0.62 C0.02,0.58 0,0.54 0,0.5 C0,0.46 0.02,0.42 0.06,0.38 L0.38,0.06 C0.42,0.02 0.46,0 0.5,0 Z" />
          </clipPath>
        </defs>
      </svg>
      <div className="drop-shadow-xl">
        <div
          className={`${isStaff ? "bg-tan-B" : "bg-cream-main"} flex h-12 w-12 items-center justify-center [clip-path:url(#roundedDiamond)]`}
        >
          <Avatar className="h-10 w-10 [clip-path:url(#roundedDiamond)]">
            <AvatarFallback
              className={`text-sm font-semibold ${isStaff ? "bg-brown-main text-tan-B" : "bg-cream-C text-brown-main"}`}
            >
              {isStaff ? "VCK" : initials}
            </AvatarFallback>
          </Avatar>
        </div>
      </div>
      <div className="flex flex-col items-start">
        <div className="group relative flex items-end gap-2">
          {content ? (
            isEditing ? (
              <div className="bg-cream-main flex items-center gap-2 rounded-2xl border px-4 py-2">
                <Input
                  value={editedMessage}
                  onChange={(e) => setEditedMessage(e.target.value)}
                  onKeyDown={(e) => {
                    if (e.key === "Enter" && !e.shiftKey) {
                      e.preventDefault();
                      handleSaveEdit();
                    } else if (e.key === "Escape") {
                      handleCancelEdit();
                    }
                  }}
                  className="bg-cream-A h-8 min-w-[200px]"
                  autoFocus
                />
                <Button
                  size="icon"
                  variant="ghost"
                  onClick={handleSaveEdit}
                  className="h-8 w-8 cursor-pointer text-green-600 hover:bg-cream-C hover:text-green-700"
                >
                  <Check className="h-4 w-4" />
                </Button>
                <Button
                  size="icon"
                  variant="ghost"
                  onClick={handleCancelEdit}
                  className="h-8 w-8 cursor-pointer text-red-600 hover:bg-cream-C hover:text-red-700"
                >
                  <X className="h-4 w-4" />
                </Button>
              </div>
            ) : (
              <>
                <div className="flex items-center gap-4">
                  <div className={`bg-cream-main rounded-2xl px-4 py-2`}>
                    <p className="text-brown-main text-sm">{content}</p>
                  </div>
                  <span className="text-brown-main mb-0.5 text-xs font-medium">
                    {timestamp}
                  </span>
                </div>

                {isOwner && conversationId && (
                  <MessageOptions
                    onEdit={() => setIsEditing(true)}
                    onDelete={handleDelete}
                  />
                )}
              </>
            )
          ) : null}
        </div>
        {(() => {
          const images = attachments?.filter((a) => a.type === "image") ?? [];
          const files = attachments?.filter((a) => a.type !== "image") ?? [];
          return (
            <>
              {images.length > 0 && (
                <div
                  className={`mt-1 ${
                    images.length > 1
                      ? "bg-cream-C grid grid-cols-2 gap-1 overflow-hidden rounded-xl border border-gray-200 p-1 shadow-sm"
                      : ""
                  }`}
                >
                  {images.slice(0, 4).map((attachment, index) => {
                    const isLastVisible = index === 3 && images.length > 4;
                    const remaining = images.length - 4;
                    return (
                      <div
                        key={attachment.id}
                        className={`relative cursor-zoom-in overflow-hidden ${images.length > 1 ? "rounded-lg" : "rounded-xl"}`}
                        onClick={() => onImageClick?.(attachment.url)}
                      >
                        <Image
                          src={attachment.url}
                          alt={attachment.name}
                          width={200}
                          height={200}
                          className={`h-50 w-50 object-cover ${isLastVisible ? "opacity-50" : ""}`}
                        />
                        {isLastVisible && (
                          <div className="absolute inset-0 flex items-center justify-center">
                            <span className="text-lg font-semibold text-white">
                              +{remaining} more
                            </span>
                          </div>
                        )}
                      </div>
                    );
                  })}
                </div>
              )}
              {files.map((attachment, index) => (
                <a
                  key={index}
                  href={attachment.url}
                  download={attachment.name}
                  className="bg-cream-A mt-1 flex items-center gap-2 rounded-xl px-4 py-2"
                >
                  <FileText className="h-4 w-4 shrink-0" />
                  <span className="line-clamp-2 max-w-37.5 break-all text-sm">
                    {attachment.name}
                  </span>
                </a>
              ))}
            </>
          );
        })()}
      </div>
    </div>
  );
}
