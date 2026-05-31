import { FC, useState } from "react";
import { Button } from "../ui/button";
import { cn, toEnglishOnlyString } from "@/lib/utils";
import { CamperBaanSelectorProps } from "@/types/camperInfoTypes";
import { useBaans } from "@/hooks/useApi";
import type { Baan } from "@/types/classTypes";
import { DropdownMenu, DropdownMenuContent, DropdownMenuGroup, DropdownMenuTrigger } from "../ui/dropdown-menu";
import Image from "next/image";

export const CamperBaanSelector: FC<CamperBaanSelectorProps> = ({ baanId, setBaanId }) => {
  const { data } = useBaans();
  const [open, setOpen] = useState(false);
  return (
    <>
      <div className="flex items-center [@media(max-width:700px)]:hidden overflow-x-auto no-scrollbar">
        {data?.data.map((e: Baan) => (
          <Button
            variant="secondary"
            key={e.baanId}
            onClick={() => {
              if (e.baanId === baanId) {
                setBaanId(undefined);
              } else {
                setBaanId(e.baanId);
              }
            }}
            className={cn(
              "text-xl text-cream-main font-semibold hover:bg-brown-B [clip-path:polygon(10%_0%,90%_0%,100%_50%,90%_100%,10%_100%,0%_50%)] flex justify-center items-center bg-tan-main p-2 px-4 whitespace-nowrap",
              baanId === e.baanId && "hover:bg-brown-A bg-brown-main text-tan-main"
            )}
          >
            {toEnglishOnlyString(e.title)}
          </Button>
        ))}
      </div>
      <DropdownMenu open={open} onOpenChange={setOpen}>
        <DropdownMenuTrigger asChild>
          <Button
            variant="secondary"
            className={cn("text-xl w-full relative z-30 text-cream-main [@media(max-width:700px)]:flex hidden font-semibold hover:bg-brown-B [clip-path:polygon(10%_0%,90%_0%,100%_50%,90%_100%,10%_100%,0%_50%)] items-center bg-tan-main p-2 px-4 whitespace-nowrap",
              open && "bg-brown-main text-tan-main"
            )}
          >
            <div className="truncate">
              {data?.data.find((e: Baan) => e.baanId === baanId)?.title ? toEnglishOnlyString(data.data.find((e: Baan) => e.baanId === baanId)?.title ?? "") : "เลือกบ้าน"}
            </div>
            <Image src="/camperInfo/arrowDown.svg" width={24} height={24} alt="down arrow" className={cn("duration-300 pt-0.5", open && "rotate-180")} />
          </Button>
        </DropdownMenuTrigger>
        <DropdownMenuContent className="bg-transparent z-30 flex flex-col outline-none border-none ring-none shadow-none">
          {data?.data.map((e: Baan) => (
            <DropdownMenuGroup key={e.baanId} className="bg-transparent">
              <Button
                variant="secondary"
                onClick={() => {
                  if (e.baanId === baanId) {
                    setBaanId(undefined);
                  } else {
                    setBaanId(e.baanId);
                  }
                }}
                className={cn(
                  "text-xl text-cream-main mb-1 font-semibold hover:bg-brown-B [clip-path:polygon(10%_0%,90%_0%,100%_50%,90%_100%,10%_100%,0%_50%)] flex justify-center items-center bg-tan-main p-2 px-8 whitespace-nowrap",
                  baanId === e.baanId && "hover:bg-brown-A bg-brown-main text-tan-main"
                )}
              >
                {toEnglishOnlyString(e.title)}
              </Button>
            </DropdownMenuGroup>
          ))}
        </DropdownMenuContent>
      </DropdownMenu>
      {open && (
        <div className="fixed inset-0 z-20 backdrop-blur-sm bg-cream-main/20" />
      )}

    </>
  );
};