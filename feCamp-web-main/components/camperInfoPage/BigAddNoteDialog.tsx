import { FC, useState } from "react";
import { Button } from "../ui/button";
import { cn } from "@/lib/utils";
import {
  Dialog,
  DialogOverlay,
  DialogTrigger,
} from "../ui/dialog";
import { AddNoteDialogProps } from "@/types/camperInfoTypes";
import { useCreateRemark } from "@/hooks/useApi";
import { AddNoteDialogContent } from "./AddNoteDialogContent";
import Image from "next/image";

export const BigAddNoteDialog: FC<AddNoteDialogProps> = ({
  nickname,
  camperId,
  className,
}) => {
  const [noteContent, setNoteContent] = useState("");
  const [isOpen, setIsOpen] = useState(false);

  const { mutateAsync, isPending } = useCreateRemark(camperId);

  const onSubmit = async () => {
    if (!noteContent.trim()) return;
    await mutateAsync({ note: noteContent });
    setNoteContent("");
    setIsOpen(false);
  };

  return (
    <Dialog open={isOpen} onOpenChange={setIsOpen}>
      <DialogTrigger asChild>
        <Button variant="secondary" className={cn("h-6 py-5 [clip-path:polygon(10%_0%,90%_0%,100%_50%,90%_100%,10%_100%,0%_50%)] text-lg flex cursor-pointer gap-1 text-cream-B hover:bg-brown-B bg-tan-main items-center font-semibold", className)}>
          <Image src="/camperInfo/plus.svg" className="pt-0.5" alt="info" width={24} height={24}/>
          <div>เพิ่มโน๊ต</div>
        </Button>
      </DialogTrigger>
      
      <AddNoteDialogContent
        noteContent={noteContent}
        setNoteContent={setNoteContent}
        onSubmit={onSubmit}
        isPending={isPending}
        nickname={nickname}
      />

      <DialogOverlay />
    </Dialog>
  );
};