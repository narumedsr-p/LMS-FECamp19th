import { FC, useEffect, useMemo, useState } from "react";
import Image from "next/image";
import { Note } from "./Note";
import { CamperFieldCard } from "./CamperFieldCard";
import { cn, toEnglishOnlyString } from "@/lib/utils";
import { useCountRemark, useRemarks, useUpsertRemarkVisitTime } from "@/hooks/useApi";
import { NoteDialogProps } from "@/types/camperInfoTypes";
import { RemarkVisitTime } from "@/types/classTypes";
import { BigAddNoteDialog } from "./BigAddNoteDialog";
import { Button } from "../ui/button";
import { useSession } from "next-auth/react";

export const NoteDialog: FC<NoteDialogProps> = ({ camper, setCurrentCamper }) => {
  if (!camper) return null;
  const camperId = camper.userId;
  const sortByOrder = undefined;

  const { data: remarksData, isLoading } = useRemarks(camperId, sortByOrder);
  const { data: remarkCount } = useCountRemark(camperId);
  const { data: sessionData } = useSession();
  const isInfoStaff = useMemo(() => {
    if (!sessionData) return false;
    return sessionData.user.roles.some((e) => e === "ROLE_INFO_STAFF")
  }, [sessionData])

  const [remarkVisitTime, setRemarkVisitTime] = useState<RemarkVisitTime | null>(null);
  const { mutateAsync } = useUpsertRemarkVisitTime(camperId);

  useEffect(() => {
    async function upsertRemarkVisitTime() {
      try {
        const response = await mutateAsync();
        setRemarkVisitTime(response.data);
      } catch (error) {
        // console.error("Failed to upsert remark visit time:", error);
      }
    }
    upsertRemarkVisitTime();
  }, [camperId, mutateAsync]);

  return (
    <div className="flex overflow-y-scroll z-40 no-scrollbar justify-center fixed inset-0 items-center w-screen min-h-screen">
      <div className="[@media(min-width:730px)]:w-245.25 h-fit [@media(max-width:730px)]:w-full [@media(max-width:730px)]:absolute top-15 [@media(min-width:730px)]:h-156.5 px-6 pt-9 pb-6 bg-(--color-cream-main) rounded-none [@media(min-width:730px)]:rounded-bl-3xl [@media(min-width:730px)]:rounded-br-3xl shadow-[0px_8px_12px_6px_rgba(0,0,0,0.15)] [@media(min-width:730px)]:border-l-2 [@media(min-width:730px)]:border-r-2 [@media(min-width:730px)]:border-t-8 [@media(min-width:730px)]:border-b-2 border-(--color-tan-main) z-60 grid [@media(min-width:730px)]:grid-cols-2 gap-6 max-w-none">
        <Button className="text-tan-main [@media(min-width:730px)]:hidden bg-cream-main border-2 py-5 px-3 hover:bg-cream-B w-fit cursor-pointer text-lg leading-6 font-semibold border-cream-B" onClick={() => setCurrentCamper(undefined)}>
          <Image src="/camperInfo/arrowLeft.svg" alt="back" width={24} height={24} />
          กลับ
        </Button>
        <div className="h-full">
          <div className="mb-2.5 text-[24px] leading-7 truncate font-bold">{`ข้อมูลน้อง ${camper.nickname}`}</div>
          <div className="flex gap-6">
            <div className="shrink-0">
              <div className="text-(--color-tan-main) font-semibold text-sm h-6">ชื่อ-นามสกุล</div>
              <div className="text-lg h-7 text-(--color-brown-B) font-bold mb-2.5">{`${!camper.gender ? "-" : camper.gender === "M" || camper.gender === "Male" || camper.gender === "MALE" ? "นาย" : "นางสาว"} ${camper.name} ${camper.surname}`}</div>
            </div>
            <div className="shrink-0">
              <div className="text-(--color-tan-main) font-semibold text-sm h-6">บ้าน</div>
              <div className="text-lg h-7 text-(--color-brown-B) font-bold mb-2.5">{`${toEnglishOnlyString(camper?.baan?.baan_name || "-")}`}</div>
            </div>
          </div>
          <div className="flex flex-col gap-2 w-full">
            <CamperFieldCard
              fields={[
                ["/camperInfo/user.svg", "student ID", camper.examId || '-'],
                ["", "ลำดับที่", camper.userId || '-'],
                ["", "ไซส์เสื้อ", camper.shirtSize || '-'],
              ]}
              imgClassName="pt-2.5 mr-1"
            />
            {
              isInfoStaff && <CamperFieldCard
                fields={[
                  ["/camperInfo/phone.svg", "เบอร์โทรน้อง", camper.contactTel || '-'],
                  ["", "เบอร์โทร ผปค.", `${camper.parentTel || '-'} [${camper.parentRelation || '-'}]`],
                ]}
                imgClassName="pt-3 mr-1"
              />
            }
            {isInfoStaff && <CamperFieldCard
              fields={[
                ["/camperInfo/clutery.svg", "ข้อจำกัดด้านอาหาร", camper.foodInfo || '-'],
                ["/camperInfo/medicine.svg", "ยาประจำตัว", camper.medicine || '-'],
                ["/camperInfo/trekking.svg", "โรคประจำตัว", camper.medicalCondition || '-'],
                ["/camperInfo/radiation.svg", "ยาที่แพ้", camper.drugAllergy || '-'],
              ]}
              className={cn(
                "grid-cols-2 grid-rows-2 gap-2",
                "[&>div:last-child>div:first-child)]:text-(--color-main-red)",
              )}
            />}
          </div>
        </div>
        <div className="h-full">
          <div className="flex justify-between mb-3">
            <div className="text-lg inline-flex items-center gap-2.5 font-bold">
              <Image src="/camperInfo/note.svg" className="w-4 h-4" height={15} width={15} alt="note" />
              <div className="text-[24px] leading-7">โน๊ต</div>
              <span className="text-(--color-tan-main) px-2.5 text-[19px] py-0.75 rounded-lg bg-(--color-cream-B) leading-6">{remarkCount?.data.count || 0}</span>
            </div>
            <button className="px-3 mb-3 [@media(max-width:730px)]:hidden hover:bg-cream-B font-semibold duration-200 leading-0 h-8.5 bg-cream-main text-tan-main rounded-full outline-2 -outline-offset-2 outline-cream-B inline-flex justify-center items-center" onClick={() => setCurrentCamper(undefined)}>
              X
            </button>
          </div>
          <div className="mb-3 max-h-115 overflow-auto flex flex-col gap-3">
            {remarksData?.data.length ? (
              remarksData.data.map((note) => (
                <Note
                  key={note.remarkId}
                  id={note.remarkId}
                  content={note.note}
                  staffId={note.staffId}
                  createdAt={note.createdAt}
                  staffNickname={note.staffNickname || "ไม่ทราบชื่อสตาฟ"}
                  remarkVisitTime={remarkVisitTime}
                />
              ))
            ) : isLoading ? (
              <div className="text-cream-C font-semibold text-center py-10">กำลังโหลดโน๊ต...</div>
            ) : (
              <div className="text-cream-C font-semibold text-center py-10">ยังไม่มีโน๊ตสำหรับน้องคนนี้</div>
            )}
          </div>
          <BigAddNoteDialog className="w-full" nickname={camper.nickname} camperId={camper.userId} />
        </div>
      </div>
      <div onClick={() => setCurrentCamper(undefined)} className="fixed inset-0 [@media(min-width:730px)]:block hidden z-50 bg-black/50" />
    </div>
  );
};