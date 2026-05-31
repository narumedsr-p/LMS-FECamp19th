"use client"

import { useState, useEffect, useCallback } from "react";
import { useRouter } from "next/navigation";
import confetti from "canvas-confetti";
import { useMyBaan } from "@/hooks/useApi";

// Component เสริมสำหรับทำ Typewriter Effect
const TypewriterText = ({
  text,
  speed = 60,
  onComplete
}: {
  text: string;
  speed?: number;
  onComplete?: () => void;
}) => {
  const [displayed, setDisplayed] = useState("");

  useEffect(() => {
    let i = 0;
    setDisplayed("");
    const timer = setInterval(() => {
      setDisplayed(text.slice(0, i + 1));
      i++;
      if (i >= text.length) {
        clearInterval(timer);
        if (onComplete) {
          setTimeout(onComplete, 1000);
        }
      }
    }, speed);

    return () => clearInterval(timer);
  }, [text, speed]);

  return <>{displayed}</>;
};
const BAAN_RULES = [
  { keyword: "Euler", display: "นักคณิตศาสตร์ออยเลอร์" },
  { keyword: "Gauss", display: "นักคณิตศาสตร์เกาส์" },
  { keyword: "Newton", display: "นักฟิสิกส์นิวตัน" },
  { keyword: "Nobel", display: "นักเคมีโนเบล" },
  { keyword: "Dalton", display: "นักเคมีดอลตัน" },
  { keyword: "Fourier", display: "นักฟิสิกส์ฟูเรียร์" },
  { keyword: "Pythagoras", display: "นักคณิตศาสตร์พีทากอรัส" },
  { keyword: "Archimedes", display: "นักฟิสิกส์อาร์คีมิดีส" },
];

const getFullBaanName = (title: string | undefined) => {
  if (!title) return "ไม่พบบ้าน";

  const match = BAAN_RULES.find((rule) =>
    title.toLowerCase().includes(rule.keyword.toLowerCase())
  );

  return match ? match.display : `นัก...${title}`;
};
const getEnglishName = (title: string | undefined) => {
  if (!title) return "default";
  const match = BAAN_RULES.find((rule) =>
    title.toLowerCase().includes(rule.keyword.toLowerCase())
  );

  return match ? match.keyword : title;
};
export default function RevealSection() {
  const router = useRouter();
  const { data: baanData, isLoading } = useMyBaan();
  const [step, setStep] = useState(0);

  const [shrink1, setShrink1] = useState(false);
  const [shrink2, setShrink2] = useState(false);
  const [boom, setBoom] = useState(false);
  const handleFirstComplete = useCallback(() => {
    setShrink1(true);
    setTimeout(() => setStep(2), 500);
  }, []);

  useEffect(() => {
    if (!isLoading && baanData && step === 0) {
      setStep(1);
    }
  }, [isLoading, baanData, step]);

  const handleFinalSequence = () => {
    setShrink2(true);

    // จุดไข่ปลา (ขยับเวลาให้กระชับขึ้นนิดนึง)
    setTimeout(() => setStep(3), 500);
    setTimeout(() => setStep(4), 1300);
    setTimeout(() => setStep(5), 2100);

    // จังหวะ "หน่วง" ก่อนประกาศผล (เคลียร์จุดไข่ปลาออกก่อน)
    setTimeout(() => setStep(6), 3000);

    // หลังจาก Step 6 มาแล้ว (จอว่าง) อีกครึ่งวินาทีค่อย "Boom" ผลลัพธ์
    setTimeout(() => {
      setBoom(true);
      const duration = 2000;
      const end = Date.now() + duration;
      const frame = () => {
        confetti({ particleCount: 5, angle: 60, spread: 55, origin: { x: 0 } });
        confetti({ particleCount: 5, angle: 120, spread: 55, origin: { x: 1 } });
        confetti({ particleCount: 5, spread: 160, startVelocity: 45, origin: { x: 0.5, y: 1 } });
        if (Date.now() < end) requestAnimationFrame(frame);
      };
      frame();
    }, 3500); // ห่างจากจุดไข่ปลาตัวสุดท้ายประมาณ 1.4 วินาที

    setTimeout(() => setStep(7), 5500);
  };

  return (
    <div className="flex min-h-screen flex-col bg-[url('/landingPage/bgMobile.png')] bg-size-[100%_100%] bg-no-repeat sm:bg-[url('/landingPage/bgDesktop.png')]">
      <main className="mx-auto flex w-full max-w-[1440px] flex-1 justify-center px-4 py-8">
        <div className="flex flex-col items-center justify-center gap-6 text-center">


          {isLoading && step === 0 && <div className="text-xl animate-pulse">...</div>}


          {step === 1 && (
            <div key="text1" className={`text-3xl font-bold transition-all duration-500 ease-in-out ${shrink1 ? "scale-0 opacity-0" : "scale-100 opacity-100"}`}>
              <TypewriterText
                text="ผลการทดสอบเพื่อเฟ้นหาลูกศิษย์ได้ออกมาแล้ว..."
                onComplete={handleFirstComplete}
              />
            </div>
          )}


          {step === 2 && (
            <div key="text2" className={`text-2xl font-bold transition-all duration-500 ease-in-out ${shrink2 ? "scale-0 opacity-0" : "scale-100 opacity-100"}`}>
              <TypewriterText
                text="น้องได้เข้ารับการศึกษากับ"
                onComplete={handleFinalSequence}
              />
            </div>
          )}


          <div
            className={`
    text-4xl font-bold transition-opacity duration-500
    ${step >= 3 && step <= 5 ? "opacity-100 animate-pulse" : "opacity-0 pointer-events-none absolute"}
  `}
          >
            {step >= 3 && step <= 5 ? ".".repeat(step - 2) : "..."}
          </div>

          {step >= 6 && (
            <div className="flex h-full w-full flex-col items-center justify-center gap-8">


              <div className={`
  absolute top-30 text-5xl md:text-6xl font-extrabold
  text-brown-main  
  [-webkit-text-stroke:1px_white] md:[-webkit-text-stroke:2px_white]
  transition-all duration-1000 ease-out 
  ${boom ? "scale-100 opacity-100" : "scale-50 opacity-0"}
`}>
                "{getFullBaanName(baanData?.title)}"
              </div>


              <div className={`
      transition-all duration-1000 delay-500 mt-30
      ${boom ? "scale-100 opacity-100 translate-y-0" : "scale-90 opacity-0 translate-y-10"}
    `}>
                <img
                  src={`/roomAnnouncement/${getEnglishName(baanData?.title)}.png`}
                  alt="Scientist"
                  className="max-h-[50vh] w-auto object-contain"
                />
              </div>


              <button
                onClick={() => step === 7 && router.push("/")}
                className={`
        relative z-50 mt-4 mb-10 transition-all duration-1000 ease-in-out
        ${step === 7 ? "opacity-100 scale-100 cursor-pointer" : "opacity-0 scale-95 pointer-events-none"}
        hover:scale-110 active:scale-95
      `}
              >
                <img
                  src="/roomAnnouncement/backToHome.png"
                  alt="กลับสู่หน้าหลัก"
                  className="h-auto w-44 md:w-48 object-contain"
                />
              </button>
            </div>
          )}
        </div>


      </main>
    </div>
  );
}