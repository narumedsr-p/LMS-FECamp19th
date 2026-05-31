"use client"

import { FC, useCallback, useState } from "react";
import { Input } from "../ui/input";
import { cn } from "@/lib/utils";
import Image from "next/image";
import { StaffSearchBarProps } from "@/types/componentTypes";

export const StaffSearchBar: FC<StaffSearchBarProps> = ({ setSearchString, className }) => {
  const [string, setString] = useState(""); 

  // Debounce search to avoid excessive re-renders
  const debouncedSearch = useCallback(
    (() => {
      let timeoutId: NodeJS.Timeout;
      return (value: string) => {
        clearTimeout(timeoutId);
        timeoutId = setTimeout(() => {
          setSearchString(value);
        }, 300);
      };
    })(),
    [setSearchString]
  );

  const handleChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    const value = e.target.value;
    setString(value);
    debouncedSearch(value);
  };
  
  return (
    <div className="items-center px-4 rounded-full h-10.5 select-none border-2 border-tan-main inline-items flex gap-2.5">
      <Image src="/staffInfo/icon/search.svg" width={24} height={24} alt="search" />
      <Input placeholder={"ค้นหา"} value={string} onChange={handleChange} className={cn("p-0 pt-1 h-fit placeholder:font-semibold placeholder:text-xl text-xl placeholder:text-cream-C rounded-none shadow-none border-0 focus-visible:ring-0", className)}/>
    </div>
  )
}