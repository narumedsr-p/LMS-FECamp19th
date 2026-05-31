import { FC } from "react";
import Image from "next/image";
import { cn } from "@/lib/utils";

interface TopicBoxProps {
  src: string;
  className?: string;
}

export const TopicBox: FC<TopicBoxProps> = ({ src, className }) => {
  return (
    <div className={cn("flex absolute -left-3 top-0 justify-center w-500", className)}>
      {src && <Image src={src} alt="Topic Icon" className="absolute w-280 shrink-0 -left-2" width={1000} height={900}/>}
    </div>
  )
}