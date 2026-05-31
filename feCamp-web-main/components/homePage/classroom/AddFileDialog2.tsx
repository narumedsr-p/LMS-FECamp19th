"use client";

import {
  Dialog,
  DialogContent,
  DialogHeader,
  DialogTitle,
} from "@/components/ui/dialog";
import { Input } from "@/components/ui/input";
import { Label } from "@/components/ui/label";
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

interface AddFileDialogProps {
  isOpen: boolean;
  onClose: () => void;
  onSubmit: (data: {
    title: string;
    file: File | null;
    baanIds: Array<number>;
  }) => Promise<void>;
}

export default function AddFileDialog({
  isOpen,
  onClose,
  onSubmit,
}: AddFileDialogProps) {
  const [title, setTitle] = useState("");
  const [file, setFile] = useState<File | null>(null);
  const [isLoading, setIsLoading] = useState(false);
  const [selectedBaans, setSelectedBaans] = useState<Array<number>>([]);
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

  const handleFileChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    if (e.target.files && e.target.files[0]) {
      setFile(e.target.files[0]);
    }
  };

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
    if (!title || !file) {
      toast.warning("กรุณากรอกชื่อไฟล์และเลือกไฟล์");
      return;
    }

    setIsLoading(true);
    try {
      await onSubmit({
        title,
        file,
        baanIds: selectedBaans,
      });
      setTitle("");
      setFile(null);
      setSelectedBaans([]);
      setIsBaanDropdownOpen(false);
    } finally {
      setIsLoading(false);
    }
  };

  return (
    <Dialog open={isOpen} onOpenChange={onClose}>
      <DialogContent className="max-h-[90vh] overflow-y-auto sm:max-w-[480px] bg-[#FFF3CC] border-none shadow-xl">
        <DialogHeader>
          <div className="flex flex-col items-center pt-4 ">
            <div className="flex h-16 w-16 items-center justify-center pt-3">
              <Image
                src="/classPage/doc.svg"
                alt="ไอคอนไฟล์"
                width={40}
                height={40}
                className="object-contain"
              />
            </div>
            <DialogTitle className="text-2xl font-bold text-[#5C2D2D]">
              เพิ่มไฟล์
            </DialogTitle>
          </div>
        </DialogHeader>

        <form onSubmit={handleSubmit} className="grid gap-6 py-4">
          
          <div className="grid gap-2">
            <div className="flex w-full items-center justify-center">
              <label
                htmlFor="fileUpload"
                className="group relative flex h-44 w-full cursor-pointer flex-col items-center justify-center rounded-3xl border-2 border-dashed border-[#C2855C] bg-transparent transition-all hover:bg-white/20"
              >
                <div className="flex flex-col items-center justify-center px-4 text-center">
                  {file ? (
                    <>
                      <div className="mb-2 rounded-full bg-green-100 p-2 text-green-600">
                        <Check className="h-8 w-8" />
                      </div>
                      <p className="mb-1 text-sm font-bold text-[#5C2D2D] break-all px-4">
                        {file.name}
                      </p>
                      <p className="text-xs text-[#5C2D2D]/60">
                        {(file.size / 1024 / 1024).toFixed(2)} MB
                      </p>
                    </>
                  ) : (
                    <>
                      <p className="mb-1 text-base font-bold text-[#5C2D2D]">
                        คลิกหรือลากไฟล์มาวางไว้ที่นี่
                      </p>
                      <p className="mb-4 text-xs text-[#5C2D2D]/60">
                        [ขนาดไฟล์ไม่เกิน 50MB]
                      </p>
                      <div className="rounded-full border border-[#C2855C] bg-white px-5 py-2 text-sm font-bold text-[#C2855C] shadow-sm transition-colors group-hover:bg-[#C2855C] group-hover:text-white">
                        เลือกไฟล์จากเครื่อง
                      </div>
                    </>
                  )}
                </div>
                <input
                  id="fileUpload"
                  type="file"
                  className="hidden"
                  onChange={handleFileChange}
                />
              </label>
            </div>
          </div>

          <div className="grid gap-2">
            <Label htmlFor="fileName" className="text-[#5C2D2D] font-bold">
              ชื่อไฟล์ <span className="text-red-500">*</span>
            </Label>
            <Input
              id="fileName"
              placeholder="เช่น รวมรูปหมีเนย"
              value={title}
              onChange={(e) => setTitle(e.target.value)}
              className="h-12 rounded-2xl border-[#C2855C] bg-transparent focus:border-[#C2855C] focus:ring-1 focus:ring-[#C2855C]"
            />
          </div>

          
          <div className="space-y-2">
            <Label className="text-[#5C2D2D] font-bold">แสดงไฟล์นี้ให้ใครเห็น</Label>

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
              <div className="mt-2 space-y-3 rounded-2xl bg-transparent p-4 animate-in fade-in slide-in-from-top-2 border border-[#A84448]/10">
                
                <div
                  onClick={handleSelectAll}
                  className="flex cursor-pointer items-center justify-between group"
                >
                  <div className="flex items-center gap-3">
                    <Star className="h-4 w-4 text-[#A84448]/60" />
                    <span className="text-[#A84448]/80 font-medium">ทุกบ้าน</span>
                  </div>
                  <div className={`flex h-4 w-4 rotate-45 items-center justify-center border-2 rounded-sm transition-colors ${selectedBaans.length === groups.length ? "bg-[#5C2D2D] border-[#5C2D2D]" : "border-[#C2855C]"
                    }`}>
                    {selectedBaans.length === groups.length && <Check className="h-3 w-3 -rotate-45 text-white" />}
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
                      <div className={`flex h-4 w-4 rotate-45 items-center justify-center border-2 rounded-sm transition-colors ${selectedBaans.includes(Number(group.id)) ? "bg-[#5C2D2D] border-[#5C2D2D]" : "border-[#C2855C]"
                        }`}>
                        {selectedBaans.includes(Number(group.id)) && <Check className="h-3 w-3 -rotate-45 text-white" />}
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
                  src="/classPage/cancelAddAnnouncementButton.png"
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
                  <div className="flex h-[42px] w-[139px] items-center justify-center rounded-full bg-[#A84448]">
                    <Loader2 className="h-6 w-6 animate-spin text-white" />
                  </div>
                ) : (
                  <Image
                    src="/classPage/confirmAddAnnouncementButton.png"
                    alt="เพิ่มไฟล์"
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