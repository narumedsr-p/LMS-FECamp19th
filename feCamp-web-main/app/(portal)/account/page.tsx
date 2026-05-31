"use client";

import { Loader2 } from "lucide-react";
import { Navbar } from "@/components/shared/Navbar";
import { BasicInfoCard } from "@/components/accountPage/BasicInfoCard";
import { CamperInfoCard } from "@/components/accountPage/CamperInfoCard";
import { HealthInfoCard } from "@/components/accountPage/HealthInfoCard";
import { ScoreStatCard } from "@/components/accountPage/ScoreStatCard";
import { CampStatusCard } from "@/components/accountPage/CampStatusCard";
import { LogoutButton } from "@/components/accountPage/LogoutButton";
import { useMyProfile } from "@/hooks/useApi";
import type { CamperProfile, UserProfile, BaanData } from "@/types/accountTypes";

export default function AccountPage() {
  const { data: profileRaw, isLoading, error } = useMyProfile();
  const profile = ((profileRaw as any)?.data ?? profileRaw) as UserProfile | undefined;
  const isCamper = profile?.profileType === "CAMPER";

  const baanObj = (profileRaw as any)?.baan;
  const baan: BaanData | null = baanObj ? {
    baanId: baanObj.baan_id,
    title: baanObj.baan_name ?? "-"
  } : null;

  

  // ── Loading ──────────────────────────────────────────────────────────────────
  if (isLoading) {
    return (
      <div className="flex flex-col w-full min-h-screen bg-cream-main">
        <Navbar />
        <main className="flex flex-1 items-center justify-center">
          <Loader2 className="h-8 w-8 animate-spin text-tan-main" />
        </main>
      </div>
    );
  }

  // ── Error ────────────────────────────────────────────────────────────────────
  if (error || !profile) {
    return (
      <div className="flex flex-col w-full min-h-screen bg-cream-main">
        <Navbar />
        <main className="flex flex-1 items-center justify-center">
          <p className="text-destructive">Failed to load profile. Please refresh the page.</p>
        </main>
      </div>
    );
  }

  // ── Main ─────────────────────────────────────────────────────────────────────
  return (
    <div className="flex flex-col w-full min-h-screen bg-cream-main font-text">
      <Navbar />
      <main className="flex flex-col w-full max-w-2xl mx-auto px-4 py-8 space-y-4">
        <BasicInfoCard profile={profile} />
        {isCamper && <CamperInfoCard camper={profile as CamperProfile} baan={baan} />}
        <HealthInfoCard profile={profile} />
        {isCamper && <ScoreStatCard />}
        {isCamper && <CampStatusCard certificateUrl={(profile as CamperProfile)?.certificate} topCertificateUrl={(profile as CamperProfile)?.topCertificate} />}
        <LogoutButton />
      </main>
    </div>
  );
}