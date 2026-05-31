"use client";

import { signOut, useSession } from "next-auth/react";
import { useEffect } from "react";
import { authApi } from "@/lib/api";

const redirect = async () => {
  try {
    await authApi.logout();
  } catch {
    // proceed even if backend logout fails
  }
  signOut({ redirectTo: "/" });
};

export function SessionGuard() {
  const { data: session, status } = useSession();

  useEffect(() => {
    if (status === "unauthenticated") {
      redirect();
      return;
    }

    if (!session?.expires) return;

    const delay = new Date(session.expires).getTime() - Date.now();

    if (delay <= 0) {
      redirect();
      return;
    }

    const timer = setTimeout(() => {
      redirect();
    }, delay);
    return () => clearTimeout(timer);
  }, [session?.expires, status]);

  return null;
}
