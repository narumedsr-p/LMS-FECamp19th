"use client";

import {
  DropdownMenu,
  DropdownMenuContent,
  DropdownMenuGroup,
  DropdownMenuItem,
  DropdownMenuLabel,
  DropdownMenuSub,
  DropdownMenuSubContent,
  DropdownMenuSubTrigger,
  DropdownMenuTrigger,
} from "@/components/ui/dropdown-menu";
import { Skeleton } from "@/components/ui/skeleton";
import { cn } from "@/lib/utils";
import type {
  Classroom,
  ClassroomsBySubjectResponse,
} from "@/types/classTypes";
import { AlertCircle } from "lucide-react";
import Link from "next/link";
import { useEffect, useState } from "react";

interface ClassroomDropdownProps {
  className?: string;
  children: (isOpen: boolean) => React.ReactNode;
  classroomsData?: ClassroomsBySubjectResponse;
  flatClassrooms?: Array<Classroom>;
  isLoading?: boolean;
  isError?: boolean;
}

export function ClassroomDropdown({
  className,
  children,
  classroomsData,
  flatClassrooms,
  isLoading,
  isError,
}: ClassroomDropdownProps) {
  const [isOpen, setIsOpen] = useState(false);
  const [isClient, setIsClient] = useState(false);
  useEffect(() => {
    setIsClient(true)
  }, [])
  return (
    <DropdownMenu onOpenChange={setIsOpen}>
      {isClient && <DropdownMenuTrigger asChild>
        <button
          className={cn(
            className,
            isOpen && "bg-red-main text-cream-main hover:bg-red-main/80",
          )}
        >
          {children(isOpen)}
        </button>
      </DropdownMenuTrigger>}
      <DropdownMenuContent className="bg-red-main border-red-main text-cream-main">
        <DropdownMenuGroup>
          {isLoading && (
            <>
              <DropdownMenuLabel>
                <Skeleton className="h-4 w-20" />
              </DropdownMenuLabel>
              <DropdownMenuItem disabled>
                <Skeleton className="h-4 w-32" />
              </DropdownMenuItem>
              <DropdownMenuItem disabled>
                <Skeleton className="h-4 w-28" />
              </DropdownMenuItem>
            </>
          )}

          {isError && (
            <DropdownMenuItem disabled className="text-cream-main opacity-70">
              <AlertCircle className="mr-2 h-4 w-4" />
              <span>Failed to load classes</span>
            </DropdownMenuItem>
          )}

          {!isLoading &&
            !isError &&
            flatClassrooms !== undefined &&
            flatClassrooms.length === 0 && (
              <DropdownMenuItem disabled className="text-cream-main opacity-70">
                <span>No classes available</span>
              </DropdownMenuItem>
            )}

          {!isLoading &&
            !isError &&
            flatClassrooms !== undefined &&
            flatClassrooms.map((classroom) => (
              <DropdownMenuItem
                key={classroom.classId}
                asChild
                className="text-cream-main hover:bg-brown-A focus:bg-brown-A focus:text-cream-main cursor-pointer"
              >
                <Link href={`/home/class/${classroom.classId}`}>
                  {classroom.subject}
                </Link>
              </DropdownMenuItem>
            ))}

          {!isLoading &&
            !isError &&
            flatClassrooms === undefined &&
            classroomsData?.data.length === 0 && (
              <DropdownMenuItem disabled className="text-cream-main opacity-70">
                <span>No classes available</span>
              </DropdownMenuItem>
            )}

          {!isLoading &&
            !isError &&
            flatClassrooms === undefined &&
            classroomsData?.data.map((subjectGroup) => (
              <DropdownMenuSub key={subjectGroup.subject}>
                <DropdownMenuSubTrigger className="text-cream-main hover:bg-brown-A focus:bg-brown-A focus:text-cream-main data-[state=open]:bg-brown-A data-[state=open]:text-cream-main">
                  {subjectGroup.subject}
                </DropdownMenuSubTrigger>
                <DropdownMenuSubContent className="bg-red-main border-red-main text-cream-main">
                  {subjectGroup.classrooms.length === 0 ? (
                    <DropdownMenuItem
                      disabled
                      className="text-cream-main opacity-70"
                    >
                      <span className="text-sm">No classes</span>
                    </DropdownMenuItem>
                  ) : (
                    subjectGroup.classrooms.map((classroom) => (
                      <DropdownMenuItem
                        key={classroom.classId}
                        asChild
                        className="text-cream-main hover:bg-brown-A focus:bg-brown-A focus:text-cream-main cursor-pointer"
                      >
                        <Link href={`/home/class/${classroom.classId}`}>
                          {classroom.baanTitle}
                        </Link>
                      </DropdownMenuItem>
                    ))
                  )}
                </DropdownMenuSubContent>
              </DropdownMenuSub>
            ))}
        </DropdownMenuGroup>
      </DropdownMenuContent>
    </DropdownMenu>
  );
}
