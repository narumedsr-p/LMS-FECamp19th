"use client"
import { FC, useMemo, useState } from "react";
import { Button } from "../ui/button";
import { cn } from "@/lib/utils";
import { DropdownMenu, DropdownMenuContent } from "../ui/dropdown-menu";
import Image from "next/image";
import { StaffDepartmentSelectorProps } from "@/types/componentTypes";
import { StaffSelectorTrigger } from "./StaffSelectorTrigger";

export const StaffDepartmentSelector: FC<StaffDepartmentSelectorProps> = ({ departments, setDepartments }) => {
  const [isOpen, setIsOpen] = useState(false)
  const noDepartmentSelected = useMemo(() => departments.every((e) => e[1] === false), [departments])

  const toggleDepartment = (target: Pair<string, boolean>) => {
    setDepartments(departments.map((e) => [e[0], target[0] === e[0] ? !e[1] : e[1]]))
  }

  const resetDepartments = () => {
    setDepartments(departments.map((e) => [e[0], false]))
  }
  return (
    <DropdownMenu open={isOpen} onOpenChange={setIsOpen}>
      <StaffSelectorTrigger
        noSelected={noDepartmentSelected}
        iconFileName="tools"
        selectorName="ฝ่าย"
        itemPrefix=""
        isOpen={isOpen}
        selectorList={departments}
      />
      <DropdownMenuContent className="bg-cream-main border-2 border-brown-B" sideOffset={0} asChild>
        <div className="w-(--radix-dropdown-menu-trigger-width) m-0 bg-cream-main shadow-b-[0px_4px_8px_3px_rgba(0,0,0,0.50)] rounded-none border-t-0 rounded-b-[22px] p-4">
          <div className="flex gap-1 flex-wrap">
            {
              departments.map((e) => (
                <Button
                  key={e[0]}
                  variant="secondary"
                  onClick={() => toggleDepartment(e)}
                  className={cn("rounded-lg cursor-pointer bg-cream-B text-sm text-tan-main hover:bg-cream-C hover:text-cream-A font-semibold px-2 h-6", e[1] && "bg-brown-B text-cream-main hover:bg-orange-main")}
                >
                  {e[0]}
                </Button>
              ))
            }
          </div>
          <div className="mt-4 inline-flex gap-1">
            <Button
              variant="outline"
              onClick={resetDepartments}
              disabled={noDepartmentSelected}
              className="border-cream-B cursor-pointer bg-cream-main border-2 rounded-full p-1 hover:bg-cream-main hover:text-tan-main hover:border-cream-C text-tan-main px-3 items-center gap-1.5 font-semibold select-none"
            >
              <Image src="/staffInfo/icon/cancel.svg" height={14} width={14} alt="cross" />
              <span className="text-[16px] leading-7">ล้าง</span>
            </Button>
          </div>
        </div>
      </DropdownMenuContent>
    </DropdownMenu>
  )
}