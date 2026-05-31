import { useSession } from "next-auth/react";
import { useMemo } from "react";

export interface MenuItem {
  label: string;
  href: string;
  icon: "people" | "smile" | "board";
}

export function useMenuItems() {
  const { data: session } = useSession();

  const menuItems = useMemo(() => {
    if (!session?.user?.roles) return [];

    const roles = session.user.roles;
    const itemsMap = new Map<string, MenuItem>();

    if (roles.includes("ROLE_NORMAL_STAFF") || roles.includes("ROLE_INFO_STAFF")) {
      itemsMap.set("staff-info", {
        label: "Staff Info",
        href: "/staffInfo",
        icon: "smile",
      });
      itemsMap.set("student-info", {
        label: "Student Info",
        href: "/camperInfo",
        icon: "people",
      });
    }

    if (roles.includes("ROLE_VCK")) {
      itemsMap.set("staff-info", {
        label: "Staff Info",
        href: "/staffInfo",
        icon: "smile",
      });
    }

    if (roles.includes("ROLE_BAAN_STAFF")) {
      itemsMap.set("student-info", {
        label: "Student Info",
        href: "/camperInfo",
        icon: "people",
      });
      itemsMap.set("staff-info", {
        label: "Staff Info",
        href: "/staffInfo",
        icon: "smile",
      });
    }

    if (roles.includes("ROLE_ADMIN")) {
      itemsMap.set("staff-info", {
        label: "Staff Info",
        href: "/staffInfo",
        icon: "smile",
      });
      itemsMap.set("student-info", {
        label: "Student Info",
        href: "/camperInfo",
        icon: "people",
      });
      itemsMap.set("board-office", {
        label: "Board Office",
        href: "/boardOffice",
        icon: "board",
      });
    }

    return Array.from(itemsMap.values());
  }, [session?.user?.roles]);

  return menuItems;
}
