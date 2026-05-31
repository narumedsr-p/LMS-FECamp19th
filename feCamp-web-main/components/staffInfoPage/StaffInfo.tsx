"use client";

import { useBaans } from "@/hooks/useApi";
import { cn } from "@/lib/utils";
import { StaffInfoProps } from "@/types/componentTypes";
import { FC, useEffect, useState } from "react";
import { StaffBaanSelector } from "./StaffBaanSelector";
import { StaffCombineSelector } from "./StaffCombineSelector";
// import { StaffDepartmentSelector } from "./StaffDepartmentSelector";
import { StaffSearchBar } from "./StaffSearchBar";
import { StaffTable } from "./StaffTable";
import { Baan } from "@/types/classTypes";

export const StaffInfo: FC<StaffInfoProps> = ({ className }) => {
  // const allDepartments = ["staff", "Designer"];

  const { data: baanData } = useBaans();
  const baans = baanData?.data ?? [];

  const [searchString, setSearchString] = useState("");
  // const [departments, setDepartments] = useState<Array<Pair<string, boolean>>>(
  //   allDepartments.map((e) => [e, false] as Pair<string, boolean>),
  // );
  const [baanIds, setBaanIds] = useState<Array<Pair<number, boolean>>>(
    baans.map((e: Baan) => [e.baanId, false] as Pair<number, boolean>),
  );

  useEffect(() => {
    if (baans.length > 0) {
      setBaanIds(baans.map((e: Baan) => [e.baanId, false] as [number, boolean]).sort((a: [number, boolean], b: [number, boolean]) => a[0] - b[0]));
    }
  }, [baans]);
  return (
    <div
      className={cn(
        "bg-cream-main flex h-[calc(100vh-4rem)] flex-col",
        className,
      )}
    >
      <div className="flex min-h-0 flex-1 flex-col">
        <div className="mb-2 flex items-center justify-center gap-2 p-3 pb-0">
          <div className="hidden min-w-0 basis-2/6 [@media(min-width:507px)]:block">
            <StaffBaanSelector baanIds={baanIds} setBaanIds={setBaanIds} />
          </div>
          {/* <div className="hidden min-w-0 basis-2/6 [@media(min-width:507px)]:block">
            <StaffDepartmentSelector
              setDepartments={setDepartments}
              departments={departments}
            />
          </div> */}
          <div className="block max-w-6/12 basis-1/2 [@media(min-width:507px)]:hidden">
            <StaffCombineSelector
              baanIds={baanIds}
              setBaanIds={setBaanIds}
             //departments={departments}
              //setDepartments={setDepartments}
            />
          </div>
          <div className="basis:1/2 min-w-0 [@media(min-width:507px)]:basis-2/6">
            <StaffSearchBar setSearchString={setSearchString} />
          </div>
        </div>
        <div className="min-h-0 flex-1 p-0 [@media(min-width:507px)]:p-3 [@media(min-width:507px)]:pt-0">
          <StaffTable
            baanIds={baanIds}
           // departments={departments}
            searchString={searchString}
          />
        </div>
      </div>
    </div>
  );
};