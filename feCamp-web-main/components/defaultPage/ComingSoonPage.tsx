import Image from "next/image";
import { FaceBookIcon, InstragramIcon } from "./Icon";

export default function ComingSoonPage() {
  return (
    <div className="flex min-h-screen flex-col bg-[url('/landingPage/bgMobile.png')] bg-size-[100%_100%] bg-no-repeat sm:bg-[url('/landingPage/bgDesktop.png')]">
      <main className="flex w-full flex-1 flex-col items-center pt-20 [@media(min-height:700px)]:pt-32">
        <section className="relative mb-8 aspect-[16/9] w-full overflow-hidden rounded-none shadow-lg md:aspect-[16/4] lg:aspect-[21/4] lg:w-[95%] lg:rounded-lg [@media(max-height:500px)]:aspect-[21/3] [@media(max-height:700px)]:aspect-[21/4] [@media(max-width:390px)]:aspect-[16/9] ">
          <Image
            src="/landingPage/heroImageMobile.png"
            alt="Mobile"
            fill
            className="block object-cover  md:hidden"
          />
          <Image
            src="/landingPage/heroImage.png"
            alt="Tablet/Desktop"
            fill
            className="hidden object-cover md:block"
          />
          <div className="text-cream-main absolute inset-0 flex flex-col items-center justify-center bg-transparent p-8 text-center">
            <h2 className="font-header mb-4 text-6xl ">
              Coming Soon!
            </h2>
            <p className="text-lg font-medium ">
              เว็บไซต์จะเปิดให้บริการเร็ว ๆ นี้ ติดตามประกาศได้ที่
            </p>
            <div className="flex shrink-0 items-center justify-center gap-2">
              <FaceBookIcon/>
              <p className="text-lg font-medium [text-shadow:1px_1px_0_#000000,_-1px_1px_0_#000000,_1px_-1px_0_#000000,_-1px_-1px_0_#000000]">
                fecampcu
              </p>
            </div>
            <div className="flex shrink-0 items-center justify-center gap-2">
              <div className="flex shrink-0 items-center justify-center">
                <InstragramIcon/>
              </div>
              <p className="text-lg font-medium [text-shadow:1px_1px_0_#000000,_-1px_1px_0_#000000,_1px_-1px_0_#000000,_-1px_-1px_0_#000000]">
                FECAMP
              </p>
            </div>
          </div>
        </section>
      </main>
    </div>
  );
}
