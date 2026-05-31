import { cn } from "@/lib/utils"
import { DropdownMenuTrigger } from "../ui/dropdown-menu"
import { FC, useEffect, useRef, useState } from "react"
import { Button } from "../ui/button";
import Image from "next/image";
import { StaffSelectorTriggerProps } from "@/types/componentTypes";

export const StaffSelectorTrigger: FC<StaffSelectorTriggerProps> = ({ noSelected, iconFileName, selectorName, itemPrefix, isOpen, selectorList }) => {
  const ref = useRef<HTMLDivElement>(null)
  const [isOverflowing, setIsOverflowing] = useState(false)

  useEffect(() => {
    const el = ref.current
    if (!el) return
    const check = () => {
      setIsOverflowing(el.scrollWidth > el.clientWidth)
    }
    check()
    const resizeObserver = new ResizeObserver(check)
    resizeObserver.observe(el)
    return () => resizeObserver.disconnect()
  }, [selectorList])
  return (
    <div className="cursor-pointer relative">
      <DropdownMenuTrigger asChild>
        <div
          className={cn(
            "w-full m-0 rounded-[22px] cursor-pointer border-2 h-10.5 shadow-none px-4 py-1 select-none border-tan-main transition-[border-color,border-radius] duration-200 inline-flex items-center",
            "[@media(min-width:507px)]:data-[state=open]:rounded-b-none [@media(min-width:507px)]:data-[state=open]:border-b-0",
            "focus:outline-none focus:ring-0 focus:ring-offset-0 focus-visible:outline-none focus-visible:ring-0",
            isOpen && "border-brown-B",
          )}
        >
          <Image src={`/staffInfo/icon/${iconFileName}.svg`} alt={`${iconFileName}_icon`} height={24} width={24} />
          {
            noSelected || isOpen ?
              <div className={cn("text-xl truncate leading-7 text-cream-C font-semibold ml-3", isOpen && "text-brown-main")}>{`ทุก${selectorName}`}</div>
              :
              <div className="flex items-center ml-3 pt-0.5 max-w-full overflow-scroll no-scrollbar gap-1" ref={ref}>
                {
                  selectorList.filter((e) => e[1] === true).map((e) => (
                    <Button key={e[0]} variant="secondary" className="text-xs rounded-lg hover:bg-orange-main bg-brown-B text-cream-main font-semibold px-2 h-6">{`${itemPrefix} ${e[0]}`}</Button>
                  ))
                }
                {isOverflowing && (
                  <div className="pointer-events-none absolute right-0 rounded-r-full top-0 h-full w-40 bg-[linear-gradient(to_left,rgba(255,255,255,0.5),rgba(255,255,255,0))]" />
                )}
              </div>
          }
          <div className="grow"></div>
          <Image
            src="/staffInfo/icon/nav-arrow-down.svg"
            alt="crossicon"
            height={24}
            width={24}
            className={cn("transition-all top-0.5 relative left-0.5 duration-200 rotate-0", isOpen && "-rotate-180")}
          />
        </div>
      </DropdownMenuTrigger>
    </div>
  )
}