"use client";

import { useState } from "react";
import { signOut } from "next-auth/react";
import { authApi } from "@/lib/api";
import { Loader2, LogOut } from "lucide-react";

export function LogoutButton() {
  const [isLoading, setIsLoading] = useState(false);

  const handleLogout = async () => {
    setIsLoading(true);
    try {
      await authApi.logout();
    } catch {
      // proceed with NextAuth signOut even if backend logout fails
    }
    await signOut({ redirectTo: "/" });
  };

  return (
    <button
      onClick={handleLogout}
      disabled={isLoading}
      className="w-full rounded-xl border border-red-main bg-red-main py-3 font-semibold text-cream-main transition-colors hover:bg-red-main/80 disabled:opacity-60 flex items-center justify-center gap-2"
    >
      {isLoading ? <Loader2 className="h-4 w-4 animate-spin" /> : <LogOut className="h-4 w-4" />}
      ออกจากระบบ
    </button>
  );
}
