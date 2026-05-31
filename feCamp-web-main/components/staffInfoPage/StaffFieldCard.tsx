import { cn } from "@/lib/utils";
import { FC } from "react";
import Image from "next/image";

interface StaffFieldCardProps {
  fields: Array<[src: string, label: string, value: number | string]>;
  className?: string;
  imgClassName?: string;
}

export const StaffFieldCard: FC<StaffFieldCardProps> = ({ fields, className, imgClassName }) => {
  return (
    <div className={cn("p-3 border rounded-[10px] border-(--color-cream-B) bg-(--color-cream-A) w-full grid grid-flow-col", className)}>
      {fields?.map((field) => (
        <div key={`${field[1]} ${field[2]}`} className="flex gap-2.5">
          {field[0] && (
            <div className={cn("shrink-0 pt-2", imgClassName)}>
              <Image src={field[0]} alt="Field" width={24} height={24} />
            </div>
          )}
          <div>
            <div className={cn("text-(--color-tan-main) font-semibold text-sm leading-6", (field[1] === "ยาที่แพ้") && "text-(--color-red-main)")}>
              {field[1]}
            </div>
            <div className="text-(--color-brown-B) [@media(min-width:510px)]:max-w-30 wrap-break-word font-semibold min-h-6 text-sm leading-6">
              {!field[2] ? "-" : field[2]}
            </div>
          </div>
        </div>
      )
      )}
    </div>
  )
}