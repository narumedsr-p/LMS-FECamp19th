import { Staff } from "@/types/userTypes";
import Image from "next/image";
import { FC, useState } from "react";
import { Button } from "../ui/button";
import {
  Dialog,
  DialogContent,
  DialogOverlay,
  DialogTitle,
  DialogTrigger,
} from "../ui/dialog";
import { StaffFieldCard } from "./StaffFieldCard";

interface InfoDialogProps {
  staff: Staff;
}

export const InfoDialog: FC<InfoDialogProps> = ({ staff }) => {
  const [isOpen, setIsOpen] = useState(false);
  return (
    <Dialog open={isOpen} onOpenChange={setIsOpen}>
      <DialogTrigger asChild>
        <Button
          variant="secondary"
          className="text-cream-B hover:bg-tan-B bg-tan-main flex h-6 cursor-pointer items-center gap-1 rounded-full border-neutral-200 p-2 font-semibold [@media(min-width:1200px)]:-left-13"
        >
          <Image
            src="/staffInfo/icon/arrow.svg"
            className="pt-0.5"
            alt="info"
            width={8}
            height={8}
          />
          <div className="hidden [@media(min-width:1200px)]:block">
            ดูข้อมูล
          </div>
        </Button>
      </DialogTrigger>

      <DialogContent className="[&>button]:text-brown-B [&>button]:focus-within:ring-cream-B [&>button]:border-cream-B bg-cream-main border-tan-main inline-flex h-screen flex-col items-start justify-start overflow-auto rounded-none rounded-br-3xl rounded-bl-3xl border-t-8 border-r-2 border-b-2 border-l-2 px-6 pt-9 pb-6 outline-0 focus-visible:ring-0 [&>button]:invisible [&>button]:mt-5 [&>button]:mr-2 [@media(max-width:510px)]:top-16 [@media(max-width:510px)]:translate-y-0 [&>button]:rounded-full [&>button]:border-2 [&>button]:p-1 [&>button]:focus-within:ring-0 [@media(max-width:510px)]:rounded-none [@media(max-width:510px)]:border-none [@media(min-width:510px)]:max-h-8/10 [@media(min-width:510px)]:w-155 [@media(min-width:510px)]:shadow-[0px_8px_12px_6px_rgba(0,0,0,0.15)] [@media(min-width:510px)]:[&>button]:visible">
        <div className="hidden h-full w-full [@media(min-width:510px)]:block">
          <DialogTitle className="text-brown-main mb-6 text-2xl leading-7 font-bold wrap-break-word">{`ข้อมูลพี่ ${staff.nickname}`}</DialogTitle>
          <div className="mb-4 flex w-full min-w-0 gap-2.5">
            <div className="mr-10 min-w-0 shrink">
              <div className="text-tan-main h-5 text-sm font-semibold">
                ชื่อ-นามสกุล
              </div>
              <div className="text-brown-B mb-2.5 text-lg leading-7 font-semibold wrap-break-word">{`${!staff.gender ? "-" : staff.gender === "MALE" || staff.gender === "Male" || staff.gender === "M" ? "นาย" : "นางสาว"} ${staff.name} ${staff.surname}`}</div>
            </div>
            <div className="min-w-20 shrink-0">
              <div className="text-tan-main h-5 text-sm font-semibold">
                บ้าน
              </div>
              <div className="text-brown-B mb-2.5 text-lg leading-7 font-semibold wrap-break-word">{staff.baan?.baan_name ?? "-"}</div>
            </div>
          </div>
          <div className="flex w-full flex-col gap-3">
            <StaffFieldCard
              fields={[
                ["/staffInfo/icon/user.svg", "ลำดับที่", staff.userId],
                ["", "ปี", staff.feYear],
                ["", "ภาค", staff.engineerDepartment],
              ]}
              className="flex gap-10.5"
              imgClassName="shrink-0 pt-2"
            />
            <StaffFieldCard
              fields={[
                ["/staffInfo/icon/phone.svg", "เบอร์โทร", staff.contactTel],
                ["/staffInfo/icon/line.svg", "Line", staff.idLine],
              ]}
              className="flex gap-5"
              imgClassName="shrink-0 pt-3"
            />
          </div>
        </div>
        <div className="block h-full w-full [@media(min-width:510px)]:hidden">
          <Button
            className="text-tan-main bg-cream-main hover:bg-cream-B border-cream-B mb-6 cursor-pointer border-2 px-3 py-5 text-lg leading-6 font-semibold"
            onClick={() => setIsOpen(false)}
          >
            <Image
              src="/staffInfo/icon/arrowLeft.svg"
              alt="back"
              width={24}
              height={24}
            />
            กลับ
          </Button>
          <DialogTitle className="text-brown-main mb-6 wrap-break-word text-2xl leading-7 font-bold">{`ข้อมูลพี่ ${staff.nickname}`}</DialogTitle>
          <div className="mb-1 flex w-full min-w-0 gap-2.5">
            <div className="mr-10 min-w-0 shrink">
              <div className="text-tan-main h-5 text-sm font-semibold">
                ชื่อ-นามสกุล
              </div>
              <div className="text-brown-B mb-2.5 text-lg leading-7 font-semibold wrap-break-word">{`${!staff.gender ? "-" : staff.gender === "MALE" || staff.gender === "Male" || staff.gender === "M" ? "นาย" : "นางสาว"} ${staff.name} ${staff.surname}`}</div>
            </div>
            <div className="w-20 shrink-0">
              <div className="text-tan-main h-5 text-sm font-semibold">
                บ้าน
              </div>
              <div className="text-brown-B mb-2.5 text-lg leading-7 font-semibold wrap-break-word">{staff.baan?.baan_name ?? "-"}</div>
            </div>
            {/* <div className="min-w-12 shrink-0">
              <div className="text-tan-main h-5 text-sm font-semibold">
                ฝ่าย
              </div>
              <div className="text-brown-B mb-2.5 text-lg leading-7 font-semibold wrap-break-word">{`วิชาการ, IT`}</div>
            </div> */}
          </div>
          <div className="flex w-full flex-col gap-3">
            <StaffFieldCard
              fields={[
                ["/staffInfo/icon/user.svg", "ลำดับที่", 1],
                ["", "ปี", 1],
                ["", "ภาค", staff.engineerDepartment],
              ]}
              className="flex gap-10.5"
              imgClassName="shrink-0 pt-2"
            />
            <StaffFieldCard
              fields={[
                ["/staffInfo/icon/phone.svg", "เบอร์โทร", staff.contactTel],
                ["/staffInfo/icon/line.svg", "Line", staff.idLine],
              ]}
              className="flex w-full flex-col gap-5"
              imgClassName="shrink-0 pt-3"
            />
          </div>
        </div>
      </DialogContent>

      <DialogOverlay className="z-20" />
    </Dialog>
  );
};