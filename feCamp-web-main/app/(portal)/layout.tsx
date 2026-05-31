import NotiIcon from "@/components/qAndAPage/NotiIcon";
import { Navbar } from "@/components/shared/Navbar";
import { SessionGuard } from "@/components/shared/SessionGuard";

export default function PortalLayout({
  children,
}: {
  children: React.ReactNode;
}) {
  return (
    <>
      <SessionGuard />
      <Navbar />
      <div className="pt-16">{children}</div>
      <div className="fixed right-6 bottom-6 z-50">
        <NotiIcon />
      </div>
    </>
  );
}
