import { auth } from "@/auth";
import { ChevronRight } from "lucide-react";
import Image from "next/image";
import Link from "next/link";
import { Button } from "../ui/button";
import { RoomAnnouncementButton } from "./RoomAnnouncementButton";
import { SponsorSection } from "./SponsorSection";

export default async function WelcomePage() {
  const session = await auth();

  return (
    <div className="flex min-h-screen flex-col bg-[url('/landingPage/bgMobile.png')] bg-size-[100%_100%] bg-no-repeat sm:bg-[url('/landingPage/bgDesktop.png')]">
      <header className="mt-16 flex justify-between px-4 sm:px-16 [@media(min-height:700px)]:mt-28">
        <Image
          src="/landingPage/Icon.png"
          alt="LMS Logo"
          width={80}
          height={40}
          className="object-contain"
          priority
        />
        {!session && (
          <div className="bg-tan-main mt-4 mr-2 h-[58px] px-1.5 py-1 [clip-path:polygon(15%_0%,_85%_0%,_100%_50%,_85%_100%,_15%_100%,_0%_50%)]">
            <Button className="bg-brown-B text-cream-main h-[48px] w-[120px] cursor-pointer p-0 text-3xl font-bold [clip-path:polygon(15%_0%,_85%_0%,_100%_50%,_85%_100%,_15%_100%,_0%_50%)] hover:bg-[#5D4031]">
              <Link href="/login">Log in</Link>
            </Button>
          </div>
        )}
        <RoomAnnouncementButton />
      </header>
      <main className="flex w-full flex-1 flex-col items-center pt-6 [@media(min-height:700px)]:pt-12">
        <section className="relative mb-8 aspect-[16/9] w-full rounded-none shadow-lg md:aspect-[16/4] lg:aspect-[21/4] lg:w-[95%] lg:rounded-lg">
          <Image
            src="/landingPage/heroImageMobile.png"
            alt="Mobile"
            fill
            className="block object-cover brightness-[1.1] md:hidden"
          />

          <Image
            src="/landingPage/heroImage.png"
            alt="Tablet/Desktop"
            fill
            className="hidden object-cover brightness-[1.3] md:block"
          />

          <div className="text-cream-main absolute inset-0 flex flex-col items-center justify-center bg-transparent p-4 text-center sm:p-8">
            <h2 className="font-header mb-2 text-3xl [text-shadow:4px_4px_0_#000000,-4px_4px_0_#000000,4px_-4px_0_#000000,-4px_-4px_0_#000000] sm:mb-4 sm:text-6xl">
              Welcome to FE 19th Camp!
            </h2>
            <p className="text-lg font-medium [text-shadow:1px_1px_0_#000000,-1px_1px_0_#000000,1px_-1px_0_#000000,-1px_-1px_0_#000000]">
              ล็อคอินเข้าสู่ระบบค่าย FE Camp 19th
            </p>
            <p className="text-lg font-medium [text-shadow:1px_1px_0_#000000,-1px_1px_0_#000000,1px_-1px_0_#000000,-1px_-1px_0_#000000]">
              แล้วพบกับเนื้อหาที่พี่ๆ เตรียมไว้ให้ได้เลย!
            </p>
          </div>
        </section>
        {session && (
          <section className="animate-in fade-in slide-in-from-bottom-4 duration-1400">
            <Link href="/home">
              <Button className="bg-brown-main text-tan-main mask-repeat-no-repeat h-10.5 w-54 cursor-pointer mask-[url('/Button-mask.svg')] mask-size-[100%_100%] p-0 text-2xl font-bold [-webkit-mask-image:url('/Button-mask.svg')] hover:bg-[#5D4031]">
                <div className="relative z-10 flex h-full w-full items-center justify-center gap-2">
                  <span>เข้าสู่เว็บไซต์</span>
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
      <SponsorSection />
    </div>
  );
}
