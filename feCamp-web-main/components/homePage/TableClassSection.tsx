import { TopicBox } from "./TopicBox"
import Image from "next/image"

interface TableClassSectionProps {
  scheduleUrl?: string;
}

export const TableClassSection = ({ scheduleUrl }: TableClassSectionProps = {}) => {
  return (
    <div className="w-full h-fit mb-7 relative pt-30">
      <TopicBox src="/home/title/tableTitle.svg"/>
      {scheduleUrl ? (
        <img src={scheduleUrl} alt="ตารางเรียน" className="w-full object-contain" />
      ) : (
        <Image src="/home/horizontalCard.svg" alt="home" className="" width={1122} height={900} />
      )}
    </div>
  )
}