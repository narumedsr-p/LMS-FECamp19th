import { Card } from "@/components/ui/card";
import Image from "next/image";

interface FileDownloadCardProps {
  canManage?: boolean
  title?: string;
  description?: string;
  onDownload?: () => void;
  onDelete?: () => void;
}

export default function FileDownloadCard({
  canManage = false,
  title,
  description,
  onDownload,
  onDelete,
}: FileDownloadCardProps) {
  return (
    <Card 
      className="w-full p-4 mx-10 md:mx-30 border-none bg-transparent bg-[url('/classPage/downloadCard.png')] bg-cover bg-left bg-no-repeat shadow-none"
      style={{ backgroundImage: "url('/classPage/downloadCard.png')" }}
    >
      <div className="flex w-full items-center justify-between gap-4">
        <div className="flex min-w-0 items-center gap-4">
          <div className="shrink-0 flex items-center justify-center">
          </div>
          <div className="flex flex-col gap-1 overflow-hidden ml-20">
            <h3 className="text-foreground truncate text-xl font-semibold">
              {title}
            </h3>
            <p className="text-muted-foreground truncate text-xs leading-tight font-medium">
              {description}
            </p>
          </div>
        </div>

        <div className="flex shrink-0 flex-col items-end gap-2 sm:flex-row sm:items-center ">
          {!canManage ? (
            <button
              onClick={onDownload}
              className="relative shrink-0 transition-all duration-200 hover:scale-105 active:scale-95 drop-shadow-sm hover:drop-shadow-md"
            >
              <Image
                src="/classPage/downloadButton.png"
                alt="ดาวน์โหลด"
                width={152}
                height={42}
                className="object-contain hidden sm:block"
              />

              <Image
                src="/classPage/downloadButtonMobile.png"
                alt="ดาวน์โหลด"
                width={32}
                height={32}
                className="object-contain block sm:hidden"
              />
            </button>
          ) : (
            <>
              <button
                onClick={onDownload}
                className="relative shrink-0 transition-all duration-200 hover:scale-105 active:scale-95 drop-shadow-sm hover:drop-shadow-md"
              >
                <Image
                  src="/classPage/downloadButton.png"
                  alt="ดาวน์โหลด"
                  width={152}
                  height={42}
                  className="object-contain hidden sm:block"
                />

                <Image
                  src="/classPage/downloadButtonMobile.png"
                  alt="ดาวน์โหลด"
                  width={32}
                  height={32}
                  className="object-contain block sm:hidden"
                />
              </button>

              <button
                onClick={onDelete}
                className="relative shrink-0 transition-all duration-200 hover:scale-105 active:scale-95 drop-shadow-sm hover:drop-shadow-md"
              >
                <Image
                  src="/classPage/deleteAnnouncementButton.png"
                  alt="ลบไฟล์"
                  width={155}
                  height={42}
                  className="object-contain hidden sm:block"
                />

                <Image
                  src="/classPage/deleteAnnouncementButtonMobile.png"
                  alt="ลบไฟล์"
                  width={32}
                  height={32}
                  className="object-contain block sm:hidden"
                />
              </button>
            </>
          )}
        </div>
      </div>
    </Card>
  );
}
