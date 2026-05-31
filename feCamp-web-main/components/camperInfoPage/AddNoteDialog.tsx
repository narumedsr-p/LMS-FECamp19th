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

export const AddNoteDialog: FC<AddNoteDialogProps> = ({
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
        <Button variant="secondary" className={cn("h-6 p-2 flex cursor-pointer gap-1 absolute top-2 [@media(max-width:1419px)]:left-15 [@media(min-width:1420px)]:-left-5 rounded-full text-cream-B hover:bg-tan-B border-neutral-200 bg-tan-main items-center font-semibold", className)}>
          <Image src="/camperInfo/smallPlus.svg" className="pt-0.5" alt="info" width={8} height={8}/>
          <div className="[@media(min-width:1420px)]:block hidden">เพิ่มโน๊ต</div>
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