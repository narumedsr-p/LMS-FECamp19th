"use client";
import { HomeSection } from "@/components/homePage/HomeSection";
import { SponsorSection } from "@/components/defaultPage/SponsorSection";

export const Home = () => {
  return (
    <div className="flex flex-col w-full min-h-screen items-center bg-cream-main font-sans dark:bg-black">
      <div className="w-full px-32.5 relative py-7.5 overflow-x-hidden max-lg:px-10">
        <HomeSection />
        <div className="absolute right-0 bg-cream-main z-10 h-full top-0 w-7.5 max-lg:w-10"></div>
      </div>
      <SponsorSection />
    </div>
  );
}