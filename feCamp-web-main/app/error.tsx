"use client";

import { useRouter } from "next/navigation";
import { useEffect } from "react";

export default function GlobalError() {
  const router = useRouter();

  useEffect(() => {
    router.replace("/unavailable");
  }, [router]);

  return null;
}
