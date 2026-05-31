import { QAndASidebar } from "@/components/qAndAPage/Board/QAndASidebar";
import { SidebarProvider } from "@/components/ui/sidebar";

export default function QAndALayout({
  children,
}: {
  children: React.ReactNode;
}) {
  return (
    <SidebarProvider
      className="h-[calc(100dvh-4rem)] min-h-0"
      style={
        {
          "--sidebar-width": "30rem",
          "--sidebar-width-mobile": "18rem",
        } as React.CSSProperties
      }
    >
      <QAndASidebar />
      <main className="h-full flex-1">{children}</main>
    </SidebarProvider>
  );
}
