"use client";

import { Button } from "@/components/ui/button";
import {
  Dialog,
  DialogContent,
  DialogHeader,
  DialogTitle,
} from "@/components/ui/dialog";
import { Input } from "@/components/ui/input";
import { usePhase } from "@/hooks/useApi";
import { phaseApi } from "@/lib/api";
import { cn } from "@/lib/utils";
import type { BoardPhase } from "@/types/boardOfficeTypes";
import type { Phase } from "@/types/phaseTypes";
import { useMutation } from "@tanstack/react-query";
import { KeyRound } from "lucide-react";
import Link from "next/link";
import { useSession } from "next-auth/react";
import { useMemo, useState } from "react";

const PHASES: BoardPhase[] = [
  { id: 0, label: "Phase 0: Closed", value: "Closed" },
  { id: 1, label: "Phase 1: Pretest", value: "Pretest" },
  { id: 2, label: "Phase 2: Camp", value: "Camp" },
  { id: 3, label: "Phase 3: Posttest", value: "Posttest" },
  { id: 4, label: "Phase 4: Certificate", value: "Certificate" },
  { id: 5, label: "Phase 5: Archived", value: "Archived" },
];

type ChangePhasePayload = {
  new_phase: Phase;
  password: string;
};

export default function BoardOfficePage() {
  const { data: session, status } = useSession();
  const [nextPhase, setNextPhase] = useState<BoardPhase | null>(null);
  const [password, setPassword] = useState("");

  const phaseQuery = usePhase();
  const updatePhaseMutation = useMutation({
    mutationFn: (payload: ChangePhasePayload) =>
      phaseApi.updatePhase(payload),
  });

  const isAdmin = session?.user?.roles?.includes("ROLE_ADMIN") ?? false;

  if (status === "loading") {
    return (
      <main className="bg-orange-B min-h-[calc(100vh-4rem)] w-full px-4 py-8 text-[14px] md:px-8 md:py-10 lg:px-16">
        <div className="mx-auto max-w-350">
          <p className="text-brown-main text-xl font-semibold">กำลังตรวจสอบสิทธิ์...</p>
        </div>
      </main>
    );
  }

  if (status !== "authenticated") {
    return (
      <main className="bg-orange-B min-h-[calc(100vh-4rem)] w-full px-4 py-8 text-[14px] md:px-8 md:py-10 lg:px-16">
        <div className="mx-auto max-w-350 space-y-3">
          <p className="text-brown-main text-xl font-semibold">กรุณาเข้าสู่ระบบก่อนใช้งาน Board Office</p>
          <Link href="/login" className="text-brown-B underline underline-offset-4">
            ไปหน้าเข้าสู่ระบบ
          </Link>
        </div>
      </main>
    );
  }

  if (!isAdmin) {
    return (
      <main className="bg-orange-B min-h-[calc(100vh-4rem)] w-full px-4 py-8 text-[14px] md:px-8 md:py-10 lg:px-16">
        <div className="mx-auto max-w-350">
          <p className="text-brown-main text-xl font-semibold">หน้านี้สำหรับผู้ดูแลระบบ (Admin) เท่านั้น</p>
        </div>
      </main>
    );
  }

  const phaseData = phaseQuery.data as
    | { currentPhase?: Phase; current_phase?: Phase }
    | undefined;
  const currentPhase =
    (phaseData?.currentPhase ?? phaseData?.current_phase ?? "Closed") as Phase;

  const currentPhaseInfo = useMemo(
    () => PHASES.find((phase) => phase.value === currentPhase),
    [currentPhase],
  );

  const confirmPhaseChange = () => {
    if (!nextPhase || !password.trim()) {
      return;
    }

    const payload: ChangePhasePayload = {
      new_phase: nextPhase.value,
      password,
    };

    updatePhaseMutation.mutate(payload, {
      onSuccess: () => {
        phaseQuery.refetch();
        setPassword("");
        setNextPhase(null);
      },
    });
  };

  const cancelPhaseChange = () => {
    setPassword("");
    setNextPhase(null);
  };

  return (
    <main className="bg-orange-B min-h-[calc(100vh-4rem)] w-full px-4 py-8 text-[14px] md:px-8 md:py-10 lg:px-16">
      <div className="mx-auto max-w-350 space-y-8">
        <section className="space-y-8 md:space-y-10">
          <p className="text-brown-main text-xl font-semibold md:text-3xl">
            State currently: {currentPhaseInfo?.label ?? "-"}
          </p>

          {phaseQuery.isLoading && (
            <p className="text-brown-B text-sm font-semibold md:text-base">
              กำลังโหลดสถานะ Phase...
            </p>
          )}

          <div className="grid grid-cols-1 gap-6 md:grid-cols-2 md:gap-8">
            {PHASES.map((phase) => {
              const isActive = phase.value === currentPhase;

              return (
                <button
                  key={phase.id}
                  type="button"
                  onClick={() => {
                    if (!isActive && !updatePhaseMutation.isPending) {
                      setNextPhase(phase);
                    }
                  }}
                  className={cn(
                    "h-20 w-full text-2xl font-semibold transition-all [clip-path:polygon(8%_0%,92%_0%,100%_50%,92%_100%,8%_100%,0%_50%)] md:h-28 md:text-4xl",
                    isActive
                      ? "bg-brown-main text-tan-main"
                      : "bg-tan-main text-orange-B hover:bg-tan-A disabled:opacity-60",
                  )}
                  disabled={updatePhaseMutation.isPending}
                >
                  {phase.label}
                </button>
              );
            })}
          </div>

          {updatePhaseMutation.isError && (
            <p className="text-red-main text-sm font-semibold md:text-base">
              เปลี่ยน Phase ไม่สำเร็จ กรุณาตรวจสอบรหัสผ่านและลองอีกครั้ง
            </p>
          )}
        </section>
      </div>

      <Dialog
        open={!!nextPhase}
        onOpenChange={(open) => !open && cancelPhaseChange()}
      >
        <DialogContent className="bg-orange-B border-tan-A font-text text-brown-main rounded-3xl p-4 shadow-[0_10px_30px_rgba(0,0,0,0.2)] sm:max-w-130 [&>button.absolute]:hidden">
          <DialogHeader>
            <DialogTitle className="flex items-center gap-2 text-3xl font-semibold">
              <KeyRound className="h-5 w-5" />
              Confirm changing to {nextPhase?.label}
            </DialogTitle>
          </DialogHeader>

          <Input
            type="password"
            placeholder="password"
            value={password}
            onChange={(event) => setPassword(event.target.value)}
            className="border-tan-main placeholder:text-tan-main h-10 rounded-full bg-transparent px-4 text-xl"
          />

          <div className="grid grid-cols-2 gap-3">
            <Button
              onClick={confirmPhaseChange}
              disabled={!password.trim() || updatePhaseMutation.isPending}
              className="bg-tan-main text-orange-B hover:bg-tan-A h-10 text-xl font-semibold [clip-path:polygon(8%_0%,92%_0%,100%_50%,92%_100%,8%_100%,0%_50%)] disabled:opacity-45"
            >
              {updatePhaseMutation.isPending ? "Updating..." : "Confirm"}
            </Button>
            <Button
              variant="outline"
              onClick={cancelPhaseChange}
              disabled={updatePhaseMutation.isPending}
              className="border-orange-A text-tan-main hover:bg-orange-A/30 h-10 bg-transparent text-xl font-semibold [clip-path:polygon(8%_0%,92%_0%,100%_50%,92%_100%,8%_100%,0%_50%)]"
            >
              Cancel
            </Button>
          </div>
        </DialogContent>
      </Dialog>
    </main>
  );
}
