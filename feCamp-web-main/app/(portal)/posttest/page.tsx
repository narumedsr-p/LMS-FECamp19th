"use client";

import { useMyExamVenue, useProfileMe } from "@/hooks/useApi";
import Image from "next/image";
import { useState } from "react";

export default function PosttestPage() {
  const { data, isLoading, error } = useMyExamVenue();
  const [selectedImage, setSelectedImage] = useState<string | null>(null);
  const [roomImageError, setRoomImageError] = useState(false);
  const { data: profile } = useProfileMe() as {
    data:
    | {
      name: string;
      surname: string;
      userId: number;
    }
    | undefined;
  };
  const venue = data?.data?.[1];

  return (
    <div className="bg-cream-main flex min-h-screen flex-col font-text">

      <main className="mx-auto w-full max-w-[1440px] flex-1 px-4 py-8">
        <h1 className="mb-8 text-xl font-bold md:text-2xl">
          ประกาศห้องสอบและเลขที่นั่งสอบ
        </h1>
        {isLoading && (
          <div className="space-y-4 animate-pulse">
            <div className="h-5 w-48 rounded bg-gray-200" />
            <div className="h-5 w-32 rounded bg-gray-200" />
            <div className="h-5 w-40 rounded bg-gray-200" />
            <div className="h-64 w-72 rounded bg-gray-200" />
          </div>
        )}

        {error && (
          <div className="flex flex-col gap-3">
            <p className="text-red-500">เกิดข้อผิดพลาดในการโหลดข้อมูล</p>
          </div>
        )}

        {!isLoading && !error && !venue && (
          <p className="text-gray-500">ยังไม่มีข้อมูลห้องสอบของคุณในระบบ</p>
        )}

        {!isLoading && !error && venue && (
          <div className="grid grid-cols-1 gap-8 md:grid-cols-2 lg:grid-cols-[250px_300px_1fr]">

            {/* ข้อมูลผู้เข้าสอบ */}
            <section className="space-y-6">
              <div className="space-y-1 text-sm font-bold">
                <h2 className="text-lg">ข้อมูลส่วนตัว</h2>

                <p>
                  ชื่อ: {profile?.name} {profile?.surname}
                </p>
                <p>เลขประจำตัว: {profile?.userId}</p>

                <p>ห้องสอบ: {venue.room}</p>
                <p>ตึก: {venue.building}</p>
                <p>เลขที่นั่งสอบ: {venue.seat}</p>
              </div>
            </section>

            {/* แผนที่ */}
            <section className="space-y-6">
              <div className="space-y-2">
                <h2 className="text-lg font-bold">
                  แผนผังการมาสถานที่สอบ
                </h2>
                <h3 className="font-medium">แผนผังคณะ</h3>
                <Image
                  src="/pretestPage/FacultyMap.png"
                  alt="Faculty Map"
                  width={450}
                  height={300}
                  className="rounded-md border"
                  onClick={() =>
                    setSelectedImage("/pretestPage/FacultyMap.png")
                  }
                />
              </div>

              <div className="space-y-2">
                <h3 className="font-medium">แผนผังอาคารสอบ</h3>
                {roomImageError ? (
                  <p className="text-sm text-gray-400">ไม่พบแผนผังห้อง {venue.room}</p>
                ) : (
                  <Image
                    src={`/pretestPage/Room${venue.room}.png`}
                    alt={`Room ${venue.room}`}
                    width={450}
                    height={300}
                    className="rounded-md border"
                    onError={() => setRoomImageError(true)}
                    onClick={() =>
                      setSelectedImage(
                        `/pretestPage/Room${venue.room}.png`,
                      )
                    }
                  />
                )}
              </div>
            </section>
          </div>
        )}
      </main>
      {selectedImage && (
        <div
          className="fixed inset-0 z-50 flex items-center justify-center bg-black/85 p-4 backdrop-blur-sm transition-opacity duration-300 md:p-8"
          onClick={() => setSelectedImage(null)}
        >
          <div
            className="relative flex w-full max-w-3xl flex-col items-center justify-center"
            onClick={(e) => e.stopPropagation()}
          >
            <button
              className="absolute -top-12 right-0 flex h-9 w-9 items-center justify-center rounded-full bg-white/20 text-white backdrop-blur-md transition-all hover:bg-white/40 hover:scale-105 active:scale-95"
              onClick={() => setSelectedImage(null)}
              aria-label="Close modal"
            >
              <svg
                xmlns="http://www.w3.org/2000/svg"
                className="h-5 w-5"
                fill="none"
                viewBox="0 0 24 24"
                stroke="currentColor"
                strokeWidth={2.5}
              >
                <path strokeLinecap="round" strokeLinejoin="round" d="M6 18L18 6M6 6l12 12" />
              </svg>
            </button>

            <Image
              src={selectedImage}
              alt="Expanded Map"
              width={1920}
              height={1080}
              className="h-auto max-h-[80vh] w-full rounded-lg object-contain shadow-2xl md:max-h-[90vh]"
              priority
            />
          </div>
        </div>
      )}
    </div>
  );
}
