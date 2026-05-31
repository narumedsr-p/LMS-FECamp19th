"use client";

import {
  Dialog,
  DialogContent,
  DialogFooter,
  DialogHeader,
  DialogTitle,
} from "@/components/ui/dialog";
import { Loader2 } from "lucide-react";
import Image from "next/image";

interface DeleteAnnouncementDialogProps {
  isOpen: boolean;
  onClose: () => void;
  onConfirm: () => void;
  isLoading: boolean;
  count: number; // จำนวนรายการที่จะลบ
}

export default function DeleteAnnouncementDialog({
  isOpen,
  onClose,
  onConfirm,
  isLoading,
  count,
}: DeleteAnnouncementDialogProps) {
  return (
    <Dialog open={isOpen} onOpenChange={onClose}>
      <DialogContent className="rounded-3xl p-6 sm:max-w-[400px] bg-[#FFF3CC] border-none">
        <DialogHeader className="flex flex-col items-center justify-center gap-4 pt-4">
          <div className="flex h-12 w-12 items-center justify-center rounded-full">
            <Image
              src="/classPage/trash.svg"
              alt="ถังขยะ"
              width={48}
              height={48}
              className="h-12 w-12 object-contain"
            />
          </div>

          <DialogTitle className="text-center text-xl font-bold">
            ยืนยันการลบประกาศ
          </DialogTitle>

          <div className="px-4 text-center text-sm text-gray-500">
            คุณแน่ใจหรือว่าต้องการลบ <br />
            <span className="font-bold text-black">
              "จำนวน {count} รายการที่เลือก"
            </span>{" "}
            ใช่หรือไม่?
          </div>
        </DialogHeader>

        
        <DialogFooter className="mt-4 flex w-full flex-row items-center justify-center gap-4 sm:justify-center">
          
          <button
            type="button"
            onClick={onClose}
            disabled={isLoading}
            className="transition-opacity hover:opacity-80 disabled:cursor-not-allowed disabled:opacity-50"
          >
            <Image
              src="/classPage/cancelDeletingAnnouncementButton.png"
              alt="ยกเลิก"
              width={96}
              height={42}
              className="h-[42px] w-[96px] object-contain"
            />
          </button>

          
          <button
            type="button"
            onClick={onConfirm}
            disabled={isLoading}
            className="flex items-center justify-center transition-opacity hover:opacity-80 disabled:cursor-not-allowed disabled:opacity-50"
          >
            {isLoading ? (
              <div className="flex h-[42px] w-[67px] items-center justify-center bg-white/50 rounded-lg">
                <Loader2 className="h-5 w-5 animate-spin text-black" />
              </div>
            ) : (
              <Image
                src="/classPage/confirmDeletingAnnouncementButton.png"
                alt="ลบ"
                width={67}
                height={42}
                className="h-[42px] w-[67px] object-contain"
              />
            )}
          </button>
        </DialogFooter>
      </DialogContent>
    </Dialog>
  );
}