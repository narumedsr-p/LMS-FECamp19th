import { FC } from "react";
import { Button } from "../ui/button";
import { DialogHeader, DialogContent, DialogTitle, DialogClose } from "../ui/dialog";
import { Textarea } from "../ui/textarea";
import Image from "next/image";

interface AddNoteDialogContentProps {
  noteContent: string;
  setNoteContent: (content: string) => void;
  onSubmit: () => void;
  isPending: boolean;
  nickname: string;
}

export const AddNoteDialogContent: FC<AddNoteDialogContentProps> = ({ noteContent, setNoteContent, onSubmit, isPending, nickname }) => {
  return (
    <DialogContent className="[&>button]:hidden w-96 px-8 pt-8 pb-4 bg-(--color-cream-main) rounded-none rounded-bl-[32px] rounded-br-[32px] gap-0 shadow-[0px_4px_4px_0px_rgba(0,0,0,0.30)] border-l-2 border-r-2 border-t-8 border-b-2 border-(--color-tan-main) inline-flex flex-col justify-center items-center">
      <DialogHeader className="flex flex-col items-center mb-8">
        <Image src="/camperInfo/artWritingIcon.svg" alt="Writing Icon" width={80} height={80} />
        <DialogTitle className="text-center text-2xl text-(--color-brown-B) truncate leading-7">
          {`เพิ่มโน๊ตให้น้อง ${nickname}`}
        </DialogTitle>
      </DialogHeader>

      <Textarea
        value={noteContent}
        onChange={(e) => setNoteContent(e.target.value)}
        className="p-3.75 rounded-3xl border-(--color-tan-main) border-2 text-xl text-(--color-cream-C) text-semibold bg-(--color-cream-main) placeholder:text-[16px] w-full h-24.75 focus-visible:ring-0 focus-visible:ring-cream-main outline-0 mb-4"
        placeholder={"พิมพ์โน๊ต..."}
      />

      <div className="flex gap-4 flex-nowrap">

        <DialogClose asChild>
          <Button className="bg-cream-main border border-tan-main rounded-full text-tan-main w-26 cursor-pointer p-0 h-11 text-xl font-bold flex items-center justify-center gap-1">
            <Image src="/camperInfo/cancel.svg" alt="Cancel Icon" width={24} height={24} className="mr-1" />
            ยกเลิก
          </Button>
        </DialogClose>
        <Button
          onClick={onSubmit}
          disabled={!noteContent.trim() || isPending}
          className="[clip-path:polygon(10%_0%,90%_0%,100%_50%,90%_100%,10%_100%,0%_50%)] flex justify-center select-none items-center h-11 w-26 text-xl leading-6 px-4 py-2 font-semibold gap-0 bg-(--color-tan-main) text-(--color-cream-main) transition-all hover:bg-(--color-tan-B) disabled:opacity-50"
        >
          <Image src="/camperInfo/check.svg" alt="Cancel Icon" width={24} height={24} className="mr-1" />
          เพิ่ม
        </Button>
      </div>
    </DialogContent>
  )
}