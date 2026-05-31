"use client";

import { Button } from "@/components/ui/button";
import {
  DropdownMenu,
  DropdownMenuContent,
  DropdownMenuItem,
  DropdownMenuTrigger,
} from "@/components/ui/dropdown-menu";
import { MoreVertical, Pencil, Trash2 } from "lucide-react";

interface MessageOptionsProps {
  onEdit: () => void;
  onDelete: () => void;
}

export function MessageOptions({ onEdit, onDelete }: MessageOptionsProps) {
  return (
    <DropdownMenu>
      <DropdownMenuTrigger asChild>
        <Button
          variant="ghost"
          size="icon"
          className="h-8 w-8 shrink-0 cursor-pointer opacity-0 transition-opacity group-hover:opacity-100 hover:bg-cream-C"
          onClick={(e) => e.stopPropagation()}
        >
          <MoreVertical className="h-4 w-4 text-brown-main" />
        </Button>
      </DropdownMenuTrigger>
      <DropdownMenuContent align="end" className="border-cream-C bg-cream-main">
        <DropdownMenuItem
          onClick={onEdit}
          className="cursor-pointer text-brown-main focus:bg-cream-C focus:text-brown-main"
        >
          <Pencil className="mr-2 h-4 w-4" />
          แก้ไข
        </DropdownMenuItem>
        <DropdownMenuItem
          onClick={onDelete}
          className="cursor-pointer text-red-600 focus:bg-cream-C focus:text-red-600"
        >
          <Trash2 className="mr-2 h-4 w-4" />
          ลบ
        </DropdownMenuItem>
      </DropdownMenuContent>
    </DropdownMenu>
  );
}
