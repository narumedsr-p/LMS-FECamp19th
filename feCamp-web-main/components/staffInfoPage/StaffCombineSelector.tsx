"use client"
import { FC, useMemo, useState } from "react";
import { Button } from "../ui/button";
import { cn } from "@/lib/utils";
import { DropdownMenu, DropdownMenuContent } from "../ui/dropdown-menu";
import Image from "next/image";
import { StaffBaanSelectorProps /*, StaffDepartmentSelectorProps*/ } from "@/types/componentTypes";
import { StaffSelectorTrigger } from "./StaffSelectorTrigger";

type StaffCombineSelectorProps = StaffBaanSelectorProps

export const StaffCombineSelector: FC<StaffCombineSelectorProps> = ({ baanIds, setBaanIds, /*departments, setDepartments */}) => {
  const [isOpen, setIsOpen] = useState(false)
  const noBaanSelected = useMemo(() => baanIds.every((e) => e[1] === false), [baanIds])

  const toggleBaanId = (target: Pair<number, boolean>) => {
    setBaanIds(baanIds.map((e) => [e[0], target[0] === e[0] ? !e[1] : e[1]]))
  }

  const resetBaanIds = () => {
    setBaanIds(baanIds.map((e) => [e[0], false]))
  }

  // const noDepartmentSelected = useMemo(() => departments.every((e) => e[1] === false), [departments])

  // const toggleDepartment = (target: Pair<string, boolean>) => {
  //   setDepartments(departments.map((e) => [e[0], target[0] === e[0] ? !e[1] : e[1]]))
  // }

  // const resetDepartments = () => {
  //   setDepartments(departments.map((e) => [e[0], false]))
  // }

  const combineSelected = useMemo(() => {
    if (noBaanSelected /*&&  noDepartmentSelected */) {
      return "ทุกคน"
    // } else if (noBaanSelected) {
    //   const selectedDepartments = departments.filter((e) => e[1]).map((e) => e[0])
    //   return selectedDepartments.length > 0 ? selectedDepartments.join(", ") : "ทุกคน"
    //  } else if (noDepartmentSelected) {
    //    const selectedBaans = baanIds.filter((e) => e[1]).map((e) => `บ้าน ${e[0]}`)
    //    return selectedBaans.length > 0 ? selectedBaans.join(", ") : "ทุกคน"
    } else {
      const selectedBaans = baanIds.filter((e) => e[1]).map((e) => `บ้าน ${e[0]}`)
      // const selectedDepartments = departments.filter((e) => e[1]).map((e) => e[0])
      const combined = [...selectedBaans/* , ...selectedDepartments */]
      return combined.length > 0 ? combined.join(", ") : "ทุกคน"
    }
  }, [baanIds, noBaanSelected, /*departments, noDepartmentSelected*/])
  return (
    <DropdownMenu open={isOpen} onOpenChange={setIsOpen}>
      <StaffSelectorTrigger
        noSelected={noBaanSelected}
        iconFileName={isOpen ? "filterDark" : "filter"}
        selectorName="คน"
        itemPrefix=""
        isOpen={isOpen}
        selectorList={combineSelected === "ทุกคน" ? [] : [...baanIds.filter((e) => e[1]).map((e) => `บ้าน ${e[0]}`)/*, ...departments.filter((e) => e[1]).map((e) => e[0])*/].map((e) => [e, true] as Pair<string, boolean>)}
      />
      <DropdownMenuContent className="bg-cream-main border-none" sideOffset={0} asChild>
        <div className="mt-6 w-screen">
          <div className="w-full m-0 rounded-none border-t-0 p-4">
            <div className="flex gap-3 items-center mb-4 font-semibold text-xl">
              <Image src={`/staffInfo/icon/home.svg`} alt={`homeicon`} height={24} width={24} />
              ทุกบ้าน
            </div>
            <div className="flex gap-1 flex-wrap">
              {
                baanIds.map((e) => (
                  <Button
                    key={e[0]}
                    variant="secondary"
                    onClick={() => toggleBaanId(e)}
                    className={cn("rounded-lg cursor-pointer bg-cream-B text-sm text-tan-main hover:bg-cream-C hover:text-cream-A font-semibold px-2 h-6", e[1] && "bg-brown-B text-cream-main hover:bg-orange-main")}
                  >
                    บ้าน {e[0]}
                  </Button>
                ))
              }
            </div>
            <div className="mt-4 inline-flex gap-1">
              <Button
                variant="outline"
                onClick={resetBaanIds}
                disabled={noBaanSelected}
                className="border-cream-B cursor-pointer bg-cream-main border-2 rounded-full p-1 hover:bg-cream-main hover:text-tan-main hover:border-cream-C text-tan-main px-3 items-center gap-1.5 font-semibold select-none"
              >
                <Image src="/staffInfo/icon/cancel.svg" height={14} width={14} alt="cross" />
                <span className="text-[16px] leading-7">ล้าง</span>
              </Button>
            </div>
          </div>
          {/* <div className="w-full m-0 rounded-none border-t-0 rounded-b-[22px] p-4">
            <div className="flex gap-3 items-center mb-4 font-semibold text-xl">
              <Image src={`/staffInfo/icon/tools.svg`} alt={`toolsicon`} height={24} width={24} />
              เลือกฝ่าย
            </div>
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
          </div> */}
        </div>
      </DropdownMenuContent>
    </DropdownMenu>
  )
}