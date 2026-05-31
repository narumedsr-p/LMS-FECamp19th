import { auth } from "@/auth";
import { Toaster } from "@/components/ui/sonner";
import { QueryProvider } from "@/lib/react-query";
import type { Metadata } from "next";
import { SessionProvider } from "next-auth/react";
import { Anton, Athiti, Blaka, Lacquer } from "next/font/google";
import "./globals.css";

const blaka = Blaka({
  weight: "400",
  subsets: ["latin"],
  variable: "--font-blaka",
});
const anton = Anton({
  weight: "400",
  subsets: ["latin"],
  variable: "--font-anton",
});
const athiti = Athiti({
  weight: ["400", "500", "600", "700"],
  subsets: ["thai", "latin"],
  variable: "--font-athiti",
});
const lacquer = Lacquer({
  weight: "400",
  subsets: ["latin"],
  variable: "--font-lacquer",
});

export const metadata: Metadata = {
  title: "FE Camp LMS",
  description: "Internal Learning Management System (LMS)",
  icons: {
    icon: "/logoFeCamp.png",
    shortcut: "/logoFeCamp.png",
    apple: "/logoFeCamp.png",
  },
};
export default async function RootLayout({
  children,
}: Readonly<{
  children: React.ReactNode;
}>) {
  const session = await auth();
  return (
    //คนที่ลง extension ใน chrome ไว้มันจะมี error เด้ง เพราะ hydration เลยปิดไว้ด้วย suppressHydrationWarning
    <html lang="th" suppressHydrationWarning>
      <body
        className={`${blaka.variable} ${anton.variable} ${athiti.variable} ${lacquer.variable} antialiased`}
        suppressHydrationWarning
      >
        <SessionProvider session={session}>
          <QueryProvider>
            <main className="flex-1">{children}</main>
            <Toaster />
          </QueryProvider>
        </SessionProvider>
      </body>
    </html>
  );
}
