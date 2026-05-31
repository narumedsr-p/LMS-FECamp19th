"use client";

import { ChevronLeft, ChevronRight, X } from "lucide-react";
import { useEffect, useState } from "react";

interface ImageLightboxProps {
  urls: Array<string>;
  initialIndex?: number;
  onClose: () => void;
}

export function ImageLightbox({
  urls,
  initialIndex = 0,
  onClose,
}: ImageLightboxProps) {
  const [currentIndex, setCurrentIndex] = useState(initialIndex);

  const hasPrev = currentIndex > 0;
  const hasNext = currentIndex < urls.length - 1;

  useEffect(() => {
    const handleKeyDown = (e: KeyboardEvent) => {
      if (e.key === "Escape") onClose();
      if (e.key === "ArrowLeft") setCurrentIndex((i) => Math.max(0, i - 1));
      if (e.key === "ArrowRight")
        setCurrentIndex((i) => Math.min(urls.length - 1, i + 1));
    };
    document.addEventListener("keydown", handleKeyDown);
    return () => document.removeEventListener("keydown", handleKeyDown);
  }, [onClose, urls.length]);

  return (
    <div
      className="fixed inset-0 z-50 flex flex-col items-center justify-center backdrop-blur-sm backdrop-brightness-50"
      onClick={onClose}
    >
      <button
        className="absolute top-4 right-4 flex h-9 w-9 cursor-pointer items-center justify-center rounded-full bg-white/20 text-white hover:bg-white/30"
        onClick={(e) => {
          e.stopPropagation();
          onClose();
        }}
      >
        <X className="h-5 w-5" />
      </button>

      <div
        className="flex w-full items-center justify-center gap-2 px-2 sm:gap-4 sm:px-6"
        onClick={(e) => e.stopPropagation()}
      >
        <div className="flex h-10 w-10 shrink-0 items-center justify-center sm:h-12 sm:w-12">
          {hasPrev && (
            <button
              className="flex h-10 w-10 cursor-pointer items-center justify-center rounded-full bg-white/20 text-white hover:bg-white/30 sm:h-12 sm:w-12"
              onClick={() => setCurrentIndex((i) => i - 1)}
            >
              <ChevronLeft className="h-5 w-5 sm:h-6 sm:w-6" />
            </button>
          )}
        </div>

        <div className="relative min-w-0 flex-1">
          <img
            src={urls[currentIndex] ?? ""}
            alt={`image ${currentIndex + 1} of ${urls.length}`}
            className="max-h-[80vh] w-full rounded-xl object-contain shadow-2xl sm:max-h-[88vh]"
          />
          {urls.length > 1 && (
            <div className="absolute bottom-3 left-1/2 -translate-x-1/2 rounded-full bg-black/50 px-3 py-1 text-sm text-white">
              {currentIndex + 1} / {urls.length}
            </div>
          )}
        </div>

        <div className="flex h-10 w-10 shrink-0 items-center justify-center sm:h-12 sm:w-12">
          {hasNext && (
            <button
              className="flex h-10 w-10 cursor-pointer items-center justify-center rounded-full bg-white/20 text-white hover:bg-white/30 sm:h-12 sm:w-12"
              onClick={() => setCurrentIndex((i) => i + 1)}
            >
              <ChevronRight className="h-5 w-5 sm:h-6 sm:w-6" />
            </button>
          )}
        </div>
      </div>
    </div>
  );
}
