"use client"

import { cn } from "@/lib/utils"
import { FC, useState } from "react"
import { CamperTable } from "./CamperTable";
import { CamperSearchBar } from "./CamperSearchBar";
import { CamperBaanSelector } from "./CamperBaanSelector";

interface CamperInfoProps {
  className?: string;
}

export const CamperInfo: FC<CamperInfoProps> = ({ className }) => {
  const [searchString, setSearchString] = useState("")
  const [baanId, setBaanId] = useState<number | undefined>(undefined)
  return (
    <div className={cn("bg-cream-main h-[calc(100vh-4rem)] flex flex-col", className)}>
      <div className="flex flex-col min-h-0 flex-1 w-full">
        <div className="w-full flex items-center justify-center gap-3 p-6 px-10 [@media(min-width:1117px)]:px-25">
          <div className="min-w-30">
            <CamperBaanSelector baanId={baanId} setBaanId={setBaanId} />
          </div>
          <div className="min-w-0 grow">
            <CamperSearchBar setSearchString={setSearchString} />
          </div>
        </div>
        <div className="min-h-0 flex-1 pb-6 [@media(min-width:507px)]:px-6">
          <CamperTable 
            baanId={baanId}
            searchString={searchString} 
          />
        </div>
      </div>
    </div>
  )
}


