"use client";

import { Button } from "@/components/ui/button";
import type { ChatInputProps } from "@/types/messageTypes";
import {
  FilePlusCorner,
  FileText,
  Image as ImageIcon,
  Send,
  X,
} from "lucide-react";
import Image from "next/image";
import { forwardRef, useEffect, useImperativeHandle, useRef } from "react";

export interface ChatInputHandle {
  focus: () => void;
}

export const ChatInput = forwardRef<ChatInputHandle, ChatInputProps>(
  (props, ref) => {
    const {
      value,
      onChange,
      onSend,
      onFileSelect,
      pendingAttachments,
      onRemoveAttachment,
      disabled,
    } = props;

    const fileInputRef = useRef<HTMLInputElement>(null);
    const imageInputRef = useRef<HTMLInputElement>(null);
    const textareaRef = useRef<HTMLTextAreaElement>(null);

    // ส่งเฉพาะคำสั่ง focus ออกไปให้ข้างนอกใช้ผ่าน ref
    useImperativeHandle(ref, () => ({
      focus: () => {
        textareaRef.current?.focus();
      },
    }));

    // Auto-expand textarea height
    useEffect(() => {
      const textarea = textareaRef.current;
      if (textarea) {
        textarea.style.height = "inherit";
        const scrollHeight = textarea.scrollHeight;
        textarea.style.height = `${Math.min(scrollHeight, 200)}px`;
      }
    }, [value]);

    const handleKeyDown = (e: React.KeyboardEvent<HTMLTextAreaElement>) => {
      if (e.key === "Enter" && !e.shiftKey) {
        e.preventDefault();
        onSend();
      }
    };

    const canSend = value.trim().length > 0 || pendingAttachments.length > 0;

    return (
      <footer className="bg-brown-main border-t px-4 pt-3 pb-4">
        <input
          ref={fileInputRef}
          type="file"
          multiple
          className="hidden"
          onChange={(e) => {
            if (e.target.files) onFileSelect(e.target.files, "file");
            e.target.value = "";
            textareaRef.current?.focus();
          }}
        />
        <input
          ref={imageInputRef}
          type="file"
          accept="image/*"
          multiple
          className="hidden"
          onChange={(e) => {
            if (e.target.files) onFileSelect(e.target.files, "image");
            e.target.value = "";
            textareaRef.current?.focus();
          }}
        />

        {pendingAttachments.length > 0 && (
          <div className="mx-auto mb-2 flex max-w-4xl flex-wrap gap-2">
            {pendingAttachments.map((attachment, index) =>
              attachment.type === "image" ? (
                <div
                  key={index}
                  className="relative h-16 w-16 overflow-hidden rounded-lg border border-gray-200"
                >
                  <Image
                    src={attachment.url}
                    alt={attachment.name}
                    fill
                    className="object-cover"
                  />
                  <button
                    onClick={() => onRemoveAttachment(index)}
                    className="absolute top-0.5 right-0.5 flex h-4 w-4 cursor-pointer items-center justify-center rounded-full bg-black/60 text-white hover:bg-black/80"
                  >
                    <X className="h-2.5 w-2.5" />
                  </button>
                </div>
              ) : (
                <div
                  key={index}
                  className="relative flex max-w-40 items-center gap-1.5 rounded-lg border border-gray-200 bg-gray-50 px-2.5 py-1.5 pr-6"
                >
                  <FileText className="h-4 w-4 shrink-0 text-gray-500" />
                  <span className="truncate text-xs text-gray-700">
                    {attachment.name}
                  </span>
                  <button
                    onClick={() => onRemoveAttachment(index)}
                    className="absolute top-1/2 right-1 flex h-4 w-4 -translate-y-1/2 cursor-pointer items-center justify-center rounded-full bg-gray-200 text-gray-600 hover:bg-gray-300"
                  >
                    <X className="h-2.5 w-2.5" />
                  </button>
                </div>
              ),
            )}
          </div>
        )}

        <div className="text-cream-B mx-auto flex max-w-4xl items-center gap-4">
          <Button
            variant="ghost"
            size="sm"
            className="border-brown-B hover:text-cream-B flex h-10 cursor-pointer items-center gap-2 rounded-3xl border-2 px-3 hover:bg-white/10"
            onClick={() => fileInputRef.current?.click()}
          >
            <FilePlusCorner className="h-5 w-5" />
            <span className="hidden sm:inline">File</span>
          </Button>
          <Button
            variant="ghost"
            size="sm"
            className="border-brown-B hover:text-cream-B flex h-10 cursor-pointer items-center gap-2 rounded-3xl border-2 px-3 hover:bg-white/10"
            onClick={() => imageInputRef.current?.click()}
          >
            <ImageIcon className="h-5 w-5" />
            <span className="hidden sm:inline">Image</span>
          </Button>
          <textarea
            ref={textareaRef}
            placeholder="พิมพ์ข้อความ..."
            className="border-cream-B bg-cream-B text-brown-main max-h-50 min-h-10 flex-1 resize-none rounded-2xl border px-4 py-2 [-ms-overflow-style:none] [scrollbar-width:none] focus:outline-none [&::-webkit-scrollbar]:hidden"
            value={value}
            onChange={(e) => onChange(e.target.value)}
            onKeyDown={handleKeyDown}
            disabled={disabled}
            rows={1}
          />
          <Button
            size="icon"
            className="bg-brown-main hover:bg-brown-A cursor-pointer rounded-full"
            onClick={onSend}
            disabled={disabled || !canSend}
          >
            <Send className="h-5 w-5" />
          </Button>
        </div>
      </footer>
    );
  },
);
