import { auth } from "@/auth";
import { ChevronRight } from "lucide-react";
import Image from "next/image";
import Link from "next/link";
import { Button } from "../ui/button";
import { FaceBookIcon, InstragramIcon } from "./Icon";

export default async function PretestPage() {
  const session = await auth();
  return (
    <div className="flex min-h-screen flex-col bg-[url('/landingPage/bgMobile.png')] bg-size-[100%_100%] bg-no-repeat sm:bg-[url('/landingPage/bgDesktop.png')]">
      <main className="flex w-full flex-1 flex-col items-center pt-20 [@media(min-height:700px)]:pt-32">
        <section className="relative mb-8 aspect-[16/9] w-full overflow-hidden rounded-none shadow-lg md:aspect-[16/4] lg:aspect-[21/4] lg:w-[95%] lg:rounded-lg [@media(max-height:500px)]:aspect-[21/3] [@media(max-height:700px)]:aspect-[21/4] [@media(max-width:390px)]:aspect-[16/9]">
          <Image
            src="/landingPage/heroImageMobile.png"
            alt="Mobile"
            fill
            className="block object-cover md:hidden"
          />
          <Image
            src="/landingPage/heroImage.png"
            alt="Tablet/Desktop"
            fill
            className="hidden object-cover md:block"
          />
          <div className="text-cream-main absolute inset-0 flex flex-col items-center justify-center bg-transparent p-8 text-center">
            <h2 className="font-header mb-4 text-6xl">Coming Soon!</h2>
            <p className="text-lg font-medium">
              เว็บไซต์จะเปิดให้บริการเร็ว ๆ นี้ ติดตามประกาศได้ที่
            </p>
            <div className="flex shrink-0 items-center justify-center gap-2">
              <FaceBookIcon />
              <p className="text-lg font-medium [text-shadow:1px_1px_0_#000000,_-1px_1px_0_#000000,_1px_-1px_0_#000000,_-1px_-1px_0_#000000]">
                fecampcu
              </p>
            </div>
            <div className="flex shrink-0 items-center justify-center gap-2">
              <div className="flex shrink-0 items-center justify-center">
                <InstragramIcon />
              </div>
              <p className="text-lg font-medium [text-shadow:1px_1px_0_#000000,_-1px_1px_0_#000000,_1px_-1px_0_#000000,_-1px_-1px_0_#000000]">
                FECAMP
              </p>
            </div>
          </div>
        </section>
        {!session && (
          <section className="animate-in fade-in slide-in-from-bottom-4 duration-1400">
            <div className="bg-tan-main mt-4 mr-2 h-[58px] px-1.5 py-1 [clip-path:polygon(15%_0%,_85%_0%,_100%_50%,_85%_100%,_15%_100%,_0%_50%)]">
              <Button className="bg-brown-B text-cream-main h-[48px] w-[120px] cursor-pointer p-0 text-3xl font-bold [clip-path:polygon(15%_0%,_85%_0%,_100%_50%,_85%_100%,_15%_100%,_0%_50%)] hover:bg-[#5D4031]">
                <Link href="/login">Log in</Link>
              </Button>
            </div>
          </section>
        )}
        {session && (
          <section className="animate-in fade-in slide-in-from-bottom-4 duration-1400">
            <Link href="/pretest">
              <Button className="bg-brown-main text-tan-main mask-repeat-no-repeat h-10.5 w-54 cursor-pointer mask-[url('/Button-mask.svg')] mask-size-[100%_100%] p-0 text-2xl font-bold [-webkit-mask-image:url('/Button-mask.svg')] hover:bg-[#5D4031]">
                <div className="relative z-10 flex h-full w-full items-center justify-center gap-2">
                  <span>ดูห้องสอบ</span>
                  <ChevronRight size={20} className="stroke-tan-main" />
                </div>
              </Button>
            </Link>
          </section>
        )}
        <section className="mt-3 animate-in fade-in slide-in-from-bottom-4 duration-1400">
          <Link
            href="https://docs.google.com/forms/d/e/1FAIpQLSfR03Apzy243_-y1TPi0ohxklpF5H1wd_fdw3c8Gp8m6EuCpA/viewform"
            target="_blank"
            rel="noopener noreferrer"
            className="flex flex-col items-center"
          >
            <span className="text-red-500 font-semibold underline px-3 [@media(max-width:425px)]:hidden">หากพบปัญหาที่เกี่ยวข้องกับเว็บไซต์ สามารถแจ้งโดยการกดลิ้งก์นี้</span>
            <div className="text-red-500 font-semibold underline px-3 [@media(min-width:425px)]:hidden">หากพบปัญหาที่เกี่ยวข้องกับเว็บไซต์</div>
            <div className="text-red-500 font-semibold underline px-3 [@media(min-width:425px)]:hidden">สามารถแจ้งโดยการกดลิ้งก์นี้</div>
          </Link>
        </section>
      </main>
    </div>
  );
}
