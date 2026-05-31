"use client";

import {
  Dialog,
  DialogContent,
  DialogHeader,
  DialogTitle,
} from "@/components/ui/dialog";
import { Input } from "@/components/ui/input";
import { Label } from "@/components/ui/label";
import { Textarea } from "@/components/ui/textarea";
import {
  ChevronDown,
  ChevronUp,
  Loader2,
  Star,
  Check,
} from "lucide-react";
import { useState } from "react";
import Image from "next/image";
import { toast } from "sonner";

interface AddAnnouncementDialogProps {
  isOpen: boolean;
  onClose: () => void;
  onSubmit: (data: {
    topic: string;
    message: string;
    baanIds: Array<number>;
  }) => Promise<void>;
}

export default function AddAnnouncementDialog({
  isOpen,
  onClose,
  onSubmit,
}: AddAnnouncementDialogProps) {
  const [title, setTitle] = useState("");
  const [description, setDescription] = useState("");
  const [isLoading, setIsLoading] = useState(false);
  const [selectedBaans, setSelectedBaans] = useState<Array<number>>([]);

  // เพิ่ม State สำหรับเปิด-ปิด Dropdown
  const [isBaanDropdownOpen, setIsBaanDropdownOpen] = useState(false);

  const groups = [
    { id: "1", name: "Euler" },
    { id: "2", name: "Gauss" },
    { id: "3", name: "Newton" },
    { id: "4", name: "Nobel" },
    { id: "5", name: "Archimedes" },
    { id: "6", name: "Pythagoras" },
    { id: "7", name: "Dalton" },
    { id: "8", name: "Fourier" },
  ];

  const allBaanIds = groups.map((g) => Number(g.id));

  const toggleBaan = (id: number) => {
    setSelectedBaans((prev) =>
      prev.includes(id) ? prev.filter((b) => b !== id) : [...prev, id]
    );
  };

  const handleSelectAll = () => {
    if (selectedBaans.length === groups.length) {
      setSelectedBaans([]);
    } else {
      setSelectedBaans(allBaanIds);
    }
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    if (!title || !description) {
      toast.warning("กรุณากรอกข้อมูลให้ครบถ้วน");
      return;
    }
    setIsLoading(true);
    try {
      await onSubmit({
        topic: title,
        message: description,
        baanIds: selectedBaans,
      });
      setTitle("");
      setDescription("");
      setSelectedBaans([]);
      setIsBaanDropdownOpen(false);
    } finally {
      setIsLoading(false);
    }
  };

  return (
    <Dialog open={isOpen} onOpenChange={onClose}>
      <DialogContent className="max-h-[90vh] overflow-y-auto sm:max-w-[425px] bg-[#FFF3CC]">
        <DialogHeader>
          <div className="flex flex-col items-center pt-4">
            <Image
              src="/classPage/noti.svg"
              alt="ไอคอนแจ้งเตือน"
              width={50}
              height={50}
              className="object-contain"
            />
            <DialogTitle className="mt-2 text-2xl font-bold text-[#5C2D2D]">
              เพิ่มประกาศ
            </DialogTitle>
          </div>
        </DialogHeader>

        <form onSubmit={handleSubmit} className="grid gap-4 py-4">
          <div className="grid gap-2">
            <Label htmlFor="title" className="text-[#5C2D2D] font-bold">หัวข้อ</Label>
            <Input
              id="title"
              placeholder="เช่น เนื้อเพลง หมูเด้ง"
              value={title}
              onChange={(e) => setTitle(e.target.value)}
              className="rounded-2xl border-[#C2855C] bg-transparent focus:border-[#C2855C]"
            />
          </div>

          <div className="grid gap-2">
            <Label htmlFor="desc" className="text-[#5C2D2D] font-bold">ข้อความประกาศ</Label>
            <Textarea
              id="desc"
              placeholder="รายละเอียดเพิ่มเติม..."
              className="h-24 resize-none rounded-2xl border-[#C2855C] bg-transparent focus:border-[#C2855C] focus:ring-1 focus:ring-[#C2855C] transition-all"
              value={description}
              onChange={(e) => setDescription(e.target.value)}
            />
          </div>

          
          <div className="space-y-2">
            <Label className="text-[#5C2D2D] font-bold">แสดงให้ใครเห็น</Label>

            
            <div
              onClick={() => setIsBaanDropdownOpen(!isBaanDropdownOpen)}
              className={`flex cursor-pointer items-center justify-between rounded-full border-2 p-3 transition-all ${isBaanDropdownOpen ? "border-[#A84448] bg-transparent" : "border-[#A84448]/40 bg-transparent"
                }`}
            >
              <div className="flex items-center gap-3">
                <Star className="h-5 w-5 text-[#A84448]" fill={isBaanDropdownOpen ? "#A84448" : "none"} />
                <span className="text-lg font-bold text-[#5C2D2D]">เลือกบ้าน</span>
              </div>
              {isBaanDropdownOpen ? (
                <ChevronUp className="h-5 w-5 text-[#A84448]" />
              ) : (
                <ChevronDown className="h-5 w-5 text-[#A84448]" />
              )}
            </div>

            
            {isBaanDropdownOpen && (
              <div className="mt-2 space-y-3 rounded-2xl bg-transparent p-4 animate-in fade-in slide-in-from-top-2">
                
                <div
                  onClick={handleSelectAll}
                  className="flex cursor-pointer items-center justify-between group"
                >
                  <div className="flex items-center gap-3">
                    <Star className="h-4 w-4 text-[#A84448]/60" />
                    <span className="text-[#A84448]/80 font-medium">ทุกบ้าน</span>
                  </div>
                  
                  <div className={`flex h-4 w-4 rotate-45 items-center justify-center border-2 transition-colors rounded ${selectedBaans.length === groups.length
                    ? "bg-[#5C2D2D] border-[#5C2D2D]"
                    : "border-[#C2855C]"
                    }`}>
                    {selectedBaans.length === groups.length && (
                      <Check className="h-3 w-3 -rotate-45 text-white" />
                    )}
                  </div>
                </div>

                
                <div className="grid grid-cols-2 gap-x-8 gap-y-3">
                  {groups.map((group) => (
                    <div
                      key={group.id}
                      onClick={() => toggleBaan(Number(group.id))}
                      className="flex cursor-pointer items-center justify-between group"
                    >
                      <div className="flex items-center gap-3">
                        <Star className="h-4 w-4 text-[#A84448]/60" />
                        <span className={`text-sm font-bold ${selectedBaans.includes(Number(group.id)) ? "text-[#5C2D2D]" : "text-[#A84448]/60"
                          }`}>
                          {group.name}
                        </span>
                      </div>
                      <div className={`flex h-4 w-4 rotate-45 items-center justify-center border-2 transition-colors rounded ${selectedBaans.includes(Number(group.id))
                          ? "bg-[#5C2D2D] border-[#5C2D2D]"
                          : "border-[#C2855C]"
                        }`}>
                        {selectedBaans.includes(Number(group.id)) && (
                          <Check className="h-3 w-3 -rotate-45 text-white" />
                        )}
                      </div>
                    </div>
                  ))}
                </div>
              </div>
            )}
          </div>

          
          <div className="flex justify-center pt-4">
            <div className="flex w-full items-center justify-center gap-4">
              
              <button
                type="button"
                onClick={onClose}
                disabled={isLoading}
                className="transition-transform hover:scale-105 active:scale-95 disabled:opacity-50"
              >
                <Image
                  src="/classPage/cancelAddAnnouncementButton.png" // ตรวจสอบ path อีกครั้งนะครับ
                  alt="ยกเลิก"
                  width={96}
                  height={42}
                  className="object-contain"
                />
              </button>

              
              <button
                type="submit"
                disabled={isLoading}
                className="relative transition-transform hover:scale-105 active:scale-95 disabled:opacity-50"
              >
                {isLoading ? (
                  // แสดง Loader แทนรูปภาพขณะกำลังโหลด เพื่อป้องกันการกดซ้ำ
                  <div className="flex h-[42px] w-[139px] items-center justify-center rounded-full bg-[#A84448]">
                    <Loader2 className="h-6 w-6 animate-spin text-white" />
                  </div>
                ) : (
                  <Image
                    src="/classPage/confirmAddAnnouncementButton.png" // ตรวจสอบ path อีกครั้งนะครับ
                    alt="เพิ่มประกาศ"
                    width={139}
                    height={42}
                    className="object-contain"
                  />
                )}
              </button>
            </div>
          </div>
        </form>
      </DialogContent>
    </Dialog>
  );
}