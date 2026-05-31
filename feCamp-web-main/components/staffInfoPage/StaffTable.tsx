import { useStaffs } from "@/hooks/useApi";
import { cn } from "@/lib/utils";
import {
  StaffTableCellProps,
  StaffTableHeadProps,
  StaffTableProps,
} from "@/types/componentTypes";
import Image from "next/image";
import { FC, useEffect, useMemo, useRef } from "react";
import {
  Table,
  TableBody,
  TableCell,
  TableFooter,
  TableHead,
  TableHeader,
  TableRow,
} from "../ui/table";
import { InfoDialog } from "./InfoDialog";

const StaffTableHead: FC<StaffTableHeadProps> = ({ className, children }) => {
  return (
    <TableHead
      className={cn(
        "text-muted-foreground h-6 text-[16px] leading-6 font-normal",
        className,
      )}
    >
      {children}
    </TableHead>
  );
};

const StaffTableCell: FC<StaffTableCellProps> = ({ className, children }) => {
  return (
    <TableCell
      className={cn(
        "h-6 px-2 py-1 text-[16px] leading-6 font-normal",
        className,
      )}
    >
      {children}
    </TableCell>
  );
};

export const StaffTable: FC<StaffTableProps> = ({
  baanIds,
  searchString,
  // departments,
}) => {
  const baanIdsParam = useMemo(() => baanIds?.filter((e): e is [number, boolean] => !!e[1]).map(([str]) => str), [baanIds])
  // const departmentsParam = departments
  //   ?.filter((e): e is [string, boolean] => !!e[1])
  //   .map(([str]) => str); // It's actually roles, don't mind the name TT

  const { data, fetchNextPage, hasNextPage, isFetchingNextPage, isLoading} = useStaffs(
    baanIdsParam,
    // departmentsParam,
    [],
    searchString,
  );

  const loadMoreRef = useRef<HTMLDivElement | null>(null);
  const containerRef = useRef<HTMLDivElement | null>(null);
  const fetchingRef = useRef(false);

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

  const staffs = useMemo(() => {
    if (!data) return [];
    return data.pages.flatMap((page) => page.data);
  }, [data]);

  return (
    <div
      ref={containerRef}
      className="bg-cream-main border-tan-main flex h-full flex-col overflow-auto rounded-lg border-0 pt-6 [@media(min-width:507px)]:border-2"
    >
      <Table className="min-w-full bg-cream-main">
        <TableHeader className="bg-cream-main sticky top-0 z-10">
          <TableRow className="text-tan-main hover:bg-cream-main bg-cream-main border-tan-main h-fit border-b-2 border-dotted pl-6">
            <StaffTableHead className="text-tan-main hidden w-16 pr-0 pb-3 pl-3 font-semibold [@media(min-width:580px)]:table-cell">
              ลำดับ
            </StaffTableHead>
            <StaffTableHead className="text-tan-main w-70 px-0 pb-3 pl-2 font-semibold [@media(min-width:1177px)]:w-36 [@media(min-width:580px)]:pl-0 [@media(min-width:990px)]:w-60">
              ชื่อเล่น #ปี ภาค
            </StaffTableHead>
            <StaffTableHead className="text-tan-main w-30 px-0 pb-3 font-semibold [@media(min-width:990px)]:w-12">
              บ้าน
            </StaffTableHead>
            <StaffTableHead className="text-tan-main w-24 px-0 pb-3 font-semibold [@media(min-width:990px)]:w-24">
              คำนำหน้า
            </StaffTableHead>
            <StaffTableHead className="text-tan-main w-40 px-0 pb-3 font-semibold">
              ชื่อจริง
            </StaffTableHead>
            <StaffTableHead className="text-tan-main hidden w-40 px-0 pb-3 font-semibold [@media(min-width:440px)]:table-cell">
              นามสกุล
            </StaffTableHead>
            <StaffTableHead className="text-tan-main hidden w-40 px-0 pb-3 font-semibold [@media(min-width:1170px)]:w-30 [@media(min-width:490px)]:table-cell">
              <div className="flex items-center gap-1">
                <Image
                  src="/staffInfo/icon/phone.svg"
                  alt="Phone"
                  className="h-5 w-5"
                  width={20}
                  height={20}
                />
                เบอร์โทร
              </div>
            </StaffTableHead>
            <StaffTableHead className="text-tan-main hidden w-20 px-0 pb-3 font-semibold [@media(min-width:820px)]:table-cell [@media(min-width:990px)]:w-45">
              <div className="flex items-center gap-1">
                <Image
                  src="/staffInfo/icon/line.svg"
                  alt="Line"
                  className="h-5 w-5"
                  width={20}
                  height={20}
                />
                Line
              </div>
            </StaffTableHead>
            <StaffTableHead className="text-tan-main font-semibold w-30">
              {""}
            </StaffTableHead>
          </TableRow>
        </TableHeader>
        <TableBody>
          {staffs?.map((e) => {
            return (
              <TableRow
                key={e.userId}
                className="[&>td]:bg-cream-main [&>td]:text-brown-B [&>td]:border-tan-main text-foreground h-10 border-0 [&>td]:border-b"
              >
                <StaffTableCell className="hidden rounded-l-[10px] [@media(min-width:580px)]:table-cell">
                  {e.userId}
                </StaffTableCell>
                <StaffTableCell className="max-w-0 font-semibold wrap-break-word">
                  {`${e.nickname} #${e.feYear} ${e.engineerDepartment}`}
                </StaffTableCell>
                <StaffTableCell>{e.baan?.baan_id ?? "-"}</StaffTableCell>
                <StaffTableCell>
                  {!e.gender ? "-" : e.gender === "MALE" || e.gender === "Male" || e.gender === "M" ? "นาย" : "นางสาว"}
                </StaffTableCell>
                <StaffTableCell className="max-w-0 wrap-break-word">
                  {e.name || "-"}
                </StaffTableCell>
                <StaffTableCell className="hidden max-w-0 wrap-break-word [@media(min-width:440px)]:table-cell">
                  {e.surname || "-"}
                </StaffTableCell>
                <StaffTableCell className="hidden max-w-0 wrap-break-word [@media(min-width:490px)]:table-cell">
                  {e.contactTel || "-"}
                </StaffTableCell>
                <StaffTableCell className="hidden max-w-0 font-semibold wrap-break-word [@media(min-width:820px)]:table-cell">
                  {e.idLine || "-"}
                </StaffTableCell>
                <StaffTableCell className="max-w-0">
                  <InfoDialog staff={e} />
                </StaffTableCell>
              </TableRow>
            );
          })}
        </TableBody>
        <TableFooter>
          <TableRow>
            <TableCell colSpan={11} className="p-0 bg-cream-main">
              {hasNextPage ?
                <div
                  ref={loadMoreRef}
                  className="h-10 flex items-center justify-center"
                >
                  {isLoading || isFetchingNextPage && <div className="h-10 flex items-center justify-center font-bold">โหลดอยู่</div>}
                </div>
                :
                !isLoading && <div className="h-10 flex items-center justify-center font-bold"> ไม่มีเพิ่มแล้วจ้ะ </div>
              }
            </TableCell>
          </TableRow>
        </TableFooter>
      </Table>
    </div>
  );
};