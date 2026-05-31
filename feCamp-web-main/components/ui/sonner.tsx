"use client";

import {
  CircleCheckIcon,
  InfoIcon,
  Loader2Icon,
  OctagonXIcon,
  TriangleAlertIcon,
} from "lucide-react";
import { useTheme } from "next-themes";
import { Toaster as Sonner, type ToasterProps } from "sonner";

const Toaster = ({ ...props }: ToasterProps) => {
  const { theme = "system" } = useTheme();

  return (
    <Sonner
      theme={theme as ToasterProps["theme"]}
      className="toaster group"
      icons={{
        success: <CircleCheckIcon className="size-4" />,
        info: <InfoIcon className="size-4" />,
        warning: <TriangleAlertIcon className="size-4" />,
        error: <OctagonXIcon className="size-4 text-red-main" />,
        loading: <Loader2Icon className="size-4 animate-spin" />,
      }}
      style={
        {
          "--normal-bg": "var(--color-cream-main)",
          "--normal-text": "var(--color-brown-main)",
          "--normal-border": "var(--color-tan-B)",
          "--success-bg": "var(--color-cream-main)",
          "--success-text": "var(--color-brown-main)",
          "--success-border": "var(--color-tan-B)",
          "--error-bg": "var(--color-cream-main)",
          "--error-text": "var(--color-red-main)",
          "--error-border": "var(--color-tan-B)",
          "--warning-bg": "var(--color-cream-main)",
          "--warning-text": "var(--color-brown-main)",
          "--warning-border": "var(--color-tan-B)",
          "--border-radius": "var(--radius)",
        } as React.CSSProperties
      }
      toastOptions={{ className: "font-text" }}
      {...props}
    />
  );
};

export { Toaster };
