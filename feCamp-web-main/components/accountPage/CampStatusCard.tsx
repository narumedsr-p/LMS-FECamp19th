import { Card, CardHeader, CardTitle, CardContent } from "@/components/ui/card";
import { Button } from "@/components/ui/button";
import { FileIcon } from "lucide-react";
import { usePhase } from "@/hooks/useApi";

export function CampStatusCard({ certificateUrl, topCertificateUrl }: { certificateUrl?: string; topCertificateUrl?: string }) {
  const { data: phaseData } = usePhase();
  const certReady = phaseData?.currentPhase === "Certificate";
  const mockedTopCertificateUrl = topCertificateUrl;
  return (
    <Card className="w-full bg-cream-A border border-tan-main rounded-xl">
      <CardHeader className="text-lg font-bold"><CardTitle>ประกาศนียบัตร</CardTitle></CardHeader>
      <CardContent className="flex flex-col items-center justify-center text-sm space-y-4 pb-8">
        <p className="text-muted-foreground text-center">
          {certReady && !certificateUrl
            ? <span className="text-red-main">หากไม่สามารถดาวน์โหลดได้ โปรดตรวจสอบเหตุผลและรายละเอียดเงื่อนไขที่ส่งไปทางอีเมลของคุณ</span>
            : certReady
              ? "คุณสำเร็จแคมป์แล้ว! ดาวน์โหลดใบประกาศนียบัตรได้ด้านล่าง"
              : "เข้าร่วมค่ายให้ครบเพื่อปลดล็อกใบประกาศนียบัตร"}
        </p>
        <Button
          disabled={!certReady || !certificateUrl}
          variant="default"
          className="bg-tan-main hover:bg-tan-B px-8 py-2 h-auto rounded-md transition-colors cursor-pointer"
          asChild={certReady && !!certificateUrl}
        >
          {certReady && certificateUrl ? (
            <a href={certificateUrl} target="_blank" rel="noopener noreferrer">
              <FileIcon className="h-6 w-6 text-cream-main" />
              ดาวน์โหลด ประกาศนียบัตร
            </a>
          ) : (
            <>
              <FileIcon className="h-6 w-6 text-cream-main" />
              ดาวน์โหลด ประกาศนียบัตร
            </>
          )}
        </Button>
        {certReady && mockedTopCertificateUrl && (
          <Button
            variant="default"
            className="relative px-10 py-3 h-auto rounded-md cursor-pointer font-bold text-base tracking-wide transition-all duration-300 bg-linear-to-r from-yellow-600 via-yellow-400 to-yellow-600 text-yellow-950 shadow-[0_0_16px_4px_rgba(234,179,8,0.5)] hover:shadow-[0_0_24px_8px_rgba(234,179,8,0.7)] hover:brightness-110  "
            asChild
          >
            <a href={mockedTopCertificateUrl} target="_blank" rel="noopener noreferrer">
              <FileIcon className="h-6 w-6" />
              ดาวน์โหลด ประกาศนียบัตรคะแนนสูงสุด 10 อันดับแรก
            </a>
          </Button>
        )}
      </CardContent>
    </Card>
  );
}