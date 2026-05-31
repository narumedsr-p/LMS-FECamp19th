"use client";

import { useSession } from "next-auth/react";
import Link from "next/link";
import { Button } from "../ui/button";
import { ChevronRight } from "lucide-react";

export function RoomAnnouncementButton() {
  const { data: session } = useSession();

  if (session?.user?.profileType !== "CAMPER") return null;

  return (
    <div className="animate-in fade-in slide-in-from-bottom-4 duration-2000 fill-mode-both delay-700">
      <Link href="/room-announcement">
        <Button className="bg-brown-main text-tan-main mask-repeat-no-repeat h-10.5 w-64 mt-4 cursor-pointer mask-[url('/Button-mask.svg')] mask-size-[100%_100%] p-0 text-xl font-bold [-webkit-mask-image:url('/Button-mask.svg')] hover:bg-[#5D4031]">
          <div className="relative z-10 flex h-full w-full items-center justify-center gap-2">
            <span>ผลการคัดสรรบ้าน</span>
            <ChevronRight size={20} className="stroke-tan-main" />
          </div>
        </Button>
      </Link>
    </div>
  );
}
