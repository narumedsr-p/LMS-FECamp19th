import { FC, useEffect, useMemo, useRef, useState } from "react";
import {
  Table,
  TableBody,
  TableCell,
  TableFooter,
  TableHead,
  TableHeader,
  TableRow,
} from "../ui/table";
import { NoteDialog } from "./NoteDialog";
import { cn } from "@/lib/utils";
import { AddNoteDialog } from "./AddNoteDialog";
import { NoteCount } from "./NoteCount";
import {
  CamperTableHeadProps,
  CamperTableCellProps,
  CamperTableProps,
} from "@/types/camperInfoTypes";
import { Button } from "../ui/button";
import { Camper } from "@/types/userTypes";
import { useCampers } from "@/hooks/useApi";
import Image from "next/image";
import { useSession } from "next-auth/react";

const CamperTableHead: FC<CamperTableHeadProps> = ({
  className,
  children,
}) => {
  return (
    <TableHead
      className={cn(
        "text-[16px] leading-6 h-6 font-normal text-muted-foreground",
        className
      )}
    >
      {children}
    </TableHead>
  );
};

const CamperTableCell: FC<CamperTableCellProps> = ({
  className,
  children,
}) => {
  return (
    <TableCell
      className={cn("text-[16px] leading-6 px-2 py-1 h-6 font-normal", className)}
    >
      {children}
    </TableCell>
  );
};

export const CamperTable: FC<CamperTableProps> = ({
  baanId,
  searchString,
}) => {
  const [currentCamper, setCurrentCamper] = useState<Camper | undefined>(undefined);
  const [currentRow, setCurrentRow] = useState<number | undefined>(undefined);

  const { data, fetchNextPage, hasNextPage, isFetchingNextPage, isLoading } = useCampers(baanId, searchString);

  const loadMoreRef = useRef<HTMLDivElement | null>(null);
  const containerRef = useRef<HTMLDivElement | null>(null);
  const fetchingRef = useRef(false);

  const { data: sessionData } = useSession();
  const isInfoStaff = useMemo(() => {
    if (!sessionData) return false;
    return sessionData.user.roles.some((e) => e === "ROLE_INFO_STAFF")
  }, [sessionData])

  useEffect(() => {
    const el = loadMoreRef.current;
    const container = containerRef.current;
    if (!el || !container) return;
    const observer = new IntersectionObserver(
      async ([entry]) => {
        if (
          entry?.isIntersecting &&
          hasNextPage &&
          !isFetchingNextPage &&
          !fetchingRef.current
        ) {
          try {
            fetchingRef.current = true;
            await fetchNextPage();
          } finally {
            fetchingRef.current = false;
          }
        }
      },
      {
        root: container,
        rootMargin: "200px",
        threshold: 0,
      }
    );
    observer.observe(el);
    return () => {
      observer.disconnect();
    };
  }, [hasNextPage, isFetchingNextPage, fetchNextPage]);

  const campers = useMemo(() => {
    return data?.pages.flatMap((page) => page.data) ?? [];
  }, [data]);

  useEffect(() => {
    document.body.style.overflow = currentCamper ? "hidden" : "";
    return () => {
      document.body.style.overflow = "";
    };
  }, [currentCamper]);

  return (
    <>
      <div
        ref={containerRef}
        className="bg-cream-main border-tan-main flex h-full flex-col overflow-auto rounded-lg border-0 pt-6 [@media(min-width:507px)]:border-2"
      >
        <Table className="min-w-full">
          <TableHeader className="sticky top-0 z-10 bg-cream-main border-0">
            <TableRow className="text-tan-main h-fit hover:bg-cream-main pl-6 border-b-2 border-dotted border-tan-main">
              <CamperTableHead className="text-tan-main font-semibold pb-3 pl-6 pr-0 w-18 [@media(min-width:570px)]:table-cell hidden">
                ลำดับ
              </CamperTableHead>
              <CamperTableHead className="text-tan-main font-semibold pb-3 px-0 pl-1 w-27 [@media(min-width:440px)]:table-cell hidden">
                Student ID
              </CamperTableHead>
              <CamperTableHead className="text-tan-main  px-0 [@media(min-width:480px)]:pl-0 pl-1 font-semibold pb-3  w-24">
                ชื่อเล่น
              </CamperTableHead>
              <CamperTableHead className="text-tan-main font-semibold pb-3 px-0 w-20 [@media(min-width:480px)]:pl-1 pl-0 [@media(min-width:480px)]:table-cell hidden">
                คำนำหน้า
              </CamperTableHead>
              <CamperTableHead className="text-tan-main font-semibold pb-3 px-0 w-20 [@media(min-width:607px)]:w-36">
                ชื่อจริง
              </CamperTableHead>
              <CamperTableHead className="text-tan-main font-semibold pb-3 px-0 w-30 [@media(min-width:880px)]:table-cell hidden">
                นามสกุล
              </CamperTableHead>
              <CamperTableHead className="text-tan-main [@media(min-width:940px)]:table-cell hidden font-semibold pb-3 px-0 w-15">
                ไซส์เสื้อ
              </CamperTableHead>
              {isInfoStaff &&
                (
                  <>
                    <CamperTableHead className="text-tan-main font-semibold pb-3 px-0 w-28 [@media(min-width:699px)]:table-cell hidden [@media(min-width:980px)]:w-26">
                      เบอร์โทรน้อง
                    </CamperTableHead>
                    <CamperTableHead className="text-tan-main font-semibold pb-3 px-0 [@media(min-width:790px)]:table-cell hidden [@media(min-width:980px)]:w-38 w-25">
                      เบอร์โทร ผปค
                    </CamperTableHead>
                  </>
                )
              }
              {isInfoStaff && <CamperTableHead className="text-tan-main font-semibold hidden [@media(min-width:980px)]:table-cell pb-3 px-0 w-6 [@media(min-width:1420px)]:w-33">
                <div className="[@media(min-width:1420px)]:block hidden">ข้อจำกัดอื่นๆ</div>
              </CamperTableHead> }
              <CamperTableHead className="text-tan-main [@media(min-width:440px)]:w-40 w-25 font-semibold pb-3 pr-3 pl-0">
                {""}
              </CamperTableHead>
            </TableRow>
          </TableHeader>

          <TableBody>
            {campers.map((e, i) => (
              <TableRow
                key={e.userId}
                className={cn(
                  "[&>td]:bg-cream-main [&>td]:text-brown-B [&>td]:border-b [&>td]:border-tan-main text-foreground border-0",
                  e.unreadRemarks > 0 && "[&>td]:bg-orange-B",
                )}
              >
                <CamperTableCell className="p-0 pl-6 [@media(min-width:570px)]:table-cell hidden">
                  {e.userId}
                </CamperTableCell>
                <CamperTableCell className="p-0 pl-1 [@media(min-width:440px)]:table-cell hidden">
                  {e.examId}
                </CamperTableCell>
                <CamperTableCell className="h-6 p-0 max-w-0 wrap-break-word [@media(min-width:480px)]:pl-0 pl-1 font-semibold">
                  {e.nickname}
                </CamperTableCell>
                <CamperTableCell className="p-0 [@media(min-width:480px)]:table-cell hidden">
                  {!e.gender ? "-" : e.gender === "M" || e.gender === "Male" || e.gender === "MALE" ? "นาย" : "นางสาว"}
                </CamperTableCell>
                <CamperTableCell className="p-0 max-w-0 wrap-break-word">
                  {e.name || "-"}
                </CamperTableCell>
                <CamperTableCell className="p-0 max-w-0 wrap-break-word [@media(min-width:880px)]:table-cell hidden">
                  {e.surname || "-"}
                </CamperTableCell>
                <CamperTableCell className="p-0 max-w-0 wrap-break-word [@media(min-width:940px)]:table-cell hidden">
                  {e.shirtSize || "-"}
                </CamperTableCell>
                {isInfoStaff &&
                  (
                    <>
                      <CamperTableCell className="p-0 max-w-0 wrap-break-word [@media(min-width:699px)]:table-cell hidden">
                        {e.contactTel || "-"}
                      </CamperTableCell>
                      <CamperTableCell className="p-0 max-w-0 wrap-break-word [@media(min-width:790px)]:table-cell hidden">
                        {`${e.parentTel} [${e.parentRelation}]`}
                      </CamperTableCell>
                    </>
                  )
                }
                {isInfoStaff && (<CamperTableCell className="p-0 hidden [@media(min-width:980px)]:table-cell">
                  <div className="w-full flex gap-1">
                    <div className="w-6 h-6">
                      {e.foodInfo && e.foodInfo !== "-" && e.foodInfo !== "" && e.foodInfo !== "ไม่มี" && e.foodInfo !== "ไม่มีข้อจำกัด" && <Image src="/camperInfo/clutery.svg" alt="Field" width={24} height={24} />}
                    </div>
                    <div className="w-6 h-6 hidden [@media(min-width:1420px)]:table-cell">
                      {e.medicalCondition && e.medicalCondition !== "-" && e.medicalCondition !== "" && e.medicalCondition !== "ไม่มี" && <Image src="/camperInfo/trekking.svg" alt="Field" width={24} height={24} />}
                    </div>
                    <div className="w-6 h-6 hidden [@media(min-width:1420px)]:table-cell">
                      {e.medicine && e.medicine !== "-" && e.medicine !== "" && e.medicine !== "ไม่มี" && <Image src="/camperInfo/medicine.svg" alt="Field" width={24} height={24} />}
                    </div>
                    <div className="w-6 h-6 hidden [@media(min-width:1420px)]:table-cell">
                      {e.drugAllergy && e.drugAllergy !== "-" && e.drugAllergy !== "" && e.drugAllergy !== "ไม่มี" && <Image src="/camperInfo/radiation.svg" alt="Field" width={24} height={24} />}
                    </div>
                  </div>
                </CamperTableCell>
              )}
                <CamperTableCell className="relative p-0 pl-3 h-10">
                  <AddNoteDialog
                    nickname={e.nickname}
                    camperId={e.userId}
                  />
                  <Button
                    onClick={() => {
                      if (currentCamper?.userId === e.userId) {
                        setCurrentCamper(undefined);
                        setCurrentRow(undefined);
                      } else {
                        setCurrentCamper(e);
                        setCurrentRow(i);
                      }
                    }}
                    variant="secondary"
                    className="h-6 p-2 flex cursor-pointer gap-1 absolute top-2 [@media(max-width:1419px)]:left-22 [@media(min-width:1420px)]:left-17 rounded-full text-cream-B hover:bg-tan-B border-neutral-200 bg-tan-main items-center font-semibold"
                  >
                    <Image src="/camperInfo/arrow.svg" className="pt-0.5" alt="info" width={8} height={8} />
                    <div className="[@media(min-width:1420px)]:block hidden">ดูข้อมูล</div>
                  </Button>
                  <NoteCount userId={e.userId} unreadRemarks={e.unreadRemarks} />
                </CamperTableCell>
              </TableRow>
            ))}
          </TableBody>
          <TableFooter>
            <TableRow>
              <TableCell colSpan={11} className="p-0 bg-cream-main">
                {hasNextPage ?
                  <div
                    ref={loadMoreRef}
                    className="h-10 flex items-center justify-center"
                  >
                    {isFetchingNextPage && <div className="font-bold">Loading...</div>}
                  </div>
                  : isLoading || isFetchingNextPage ?
                    <div className="h-10 flex items-center justify-center font-bold">
                      โหลดอยู่
                    </div>
                    : <div className="h-10 flex items-center justify-center font-bold">
                      ไม่มีเพิ่มแล้วจ้ะ
                    </div>
                }
              </TableCell>
            </TableRow>
          </TableFooter>
        </Table>
      </div>
      {currentCamper && <NoteDialog row={currentRow} camper={currentCamper} setCurrentCamper={setCurrentCamper} />}
    </>
  );
};