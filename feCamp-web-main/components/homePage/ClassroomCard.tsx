import Link from "next/link";
import { FC } from "react";

interface ClassroomCardProps {
  classId: number;
  baanId: number;
  subjectName: string;
  description: string;
  location: string;
}

export const ClassroomCard: FC<ClassroomCardProps> = ({
  classId,
  subjectName,
  description,
}) => {
  return (
    <Link href={`/home/class/${classId}`}>
        <div className="w-50 [@media(min-width:1200px)]:w-60 [@media(max-width:870px)]:w-45 cursor-pointer relative">
          <img
            src="/home/verticalCard.png"
            alt="vertical card"
            className="object-contain"
          />
          <div className="absolute inset-0 flex pt-7 items-center flex-col justify-between p-5">
            <div className="w-30 mb-4 h-30 [@media(min-width:1200px)]:w-40 [@media(min-width:1200px)]:h-40 flex items-center justify-center rounded-full">
              <img src={`/home/icon/${subjectName.toLocaleLowerCase()}Icon.png`} alt="class icon" className="self-start" />
            </div>
            <div className="rounded-xl h-40 flex flex-col items-center gap-1 justify-start">
              <div className="self-stretch text-center justify-start text-stone-50 text-2xl font-semibold font-text [text-shadow:0px_7px_4px_rgb(0_0_0/0.25)]">
                {subjectName}
              </div>
              <div className="w-36 mb-2 h-0 border-t border-cream-main" />
              <div className="text-stone-50 text-sm  line-clamp-3 font-text">
                {description + "ขอให้สนุกกับการเรียนในค่ายนี้นะเด็กๆ"}
              </div>
            </div>
          </div>


        </div>
    </Link>
  );
};