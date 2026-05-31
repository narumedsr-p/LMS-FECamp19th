"use client";
import {
  NavigationMenu,
  NavigationMenuItem,
  NavigationMenuLink,
  NavigationMenuList,
  navigationMenuTriggerStyle,
} from "@/components/ui/navigation-menu";

import { useClassroomsByBaanId, useClassroomsBySubject } from "@/hooks/useApi";
import { useMenuItems } from "@/hooks/useMenuItems";
import { phaseApi } from "@/lib/api";
import { useQuery } from "@tanstack/react-query";
import { ChevronDown, ChevronUp, TriangleAlert } from "lucide-react";
import { signOut, useSession } from "next-auth/react";
import Link from "next/link";
import { authApi } from "@/lib/api";
import { LogOut } from "lucide-react";
import { ClassroomDropdown } from "./ClassroomDropdown";
import { MobileMenu } from "./MobileMenu";
import {
  AskVckIcon,
  BoardIconPng,
  ClassroomIcon,
  CustomLogoIcon,
  PeopleIconPng,
  StaffInfoIconPng,
  UserCircleIcon,
} from "./NavbarIcon";

export function Navbar() {
  const { data: session, status } = useSession();
  const { data: phaseData } = useQuery({
    queryKey: ["phase"],
    queryFn: () => phaseApi.getPhase(),
  });
  const phase = phaseData?.currentPhase;

  // const isCamper = session?.user?.profileType !== "STAFF";
  const isAdmin = session?.user?.roles?.includes("ROLE_ADMIN") ?? false;
  const canAccessAllClass =
    session?.user?.roles?.some((r) => r === "ROLE_VCK" || r === "ROLE_ADMIN" || r === "ROLE_NORMAL_STAFF" || r === "ROLE_INFO_STAFF") ??
    false;
  const isVCK = session?.user.roles.some((r) => r === "ROLE_VCK");
  const menuItems = useMenuItems();

  const {
    data: classroomsBySubject,
    isLoading: isLoadingBySubject,
    isError: isErrorBySubject,
  } = useClassroomsBySubject();
  const {
    data: classroomsByBaan,
    isLoading: isLoadingByBaan,
    isError: isErrorByBaan,
  } = useClassroomsByBaanId(session?.user?.baanId ?? 0);

  const flatClassrooms = !canAccessAllClass
    ? (classroomsByBaan?.data ?? [])
    : undefined;
  const classroomsData = canAccessAllClass ? classroomsBySubject : undefined;

  const isLoading = canAccessAllClass ? isLoadingBySubject : isLoadingByBaan;
  const isError = canAccessAllClass ? isErrorBySubject : isErrorByBaan;

  return (
    <header className="bg-orange-main font-text border-orange-main fixed top-0 right-0 left-0 z-50 flex h-16 w-full items-center justify-between border-b px-6 py-4">
      <div className="text-lg font-medium">
        <div className="w-15 overflow-hidden">
          <Link href="/" className="">
            <CustomLogoIcon className="h-10" />
          </Link>
        </div>
      </div>
      <div className="flex items-center gap-6">
        {status !== "unauthenticated" && phase === "Pretest" && (
          <button
            onClick={async () => {
              try { await authApi.logout(); } catch { /* continue */ }
              signOut({ redirectTo: "/" });
            }}
            className="bg-red-main text-cream-main hover:bg-red-main/70 flex h-10 cursor-pointer items-center justify-center gap-2 px-6 font-bold transition-all duration-200 [clip-path:polygon(10%_0%,90%_0%,100%_50%,90%_100%,10%_100%,0%_50%)]"
          >
            <LogOut className="h-4 w-4" />
            <span className="hidden [@media(min-width:507px)]:block">ออกจากระบบ</span>
          </button>
        )}
        {status !== "unauthenticated" &&
          isAdmin &&
          phase !== "Camp" &&
          phase !== "Posttest" &&
          phase !== "Certificate" && (
            <Link
              href="/boardOffice"
              className="bg-red-main text-cream-main hover:bg-red-main/70 flex h-10 cursor-pointer items-center justify-center px-6 font-bold transition-all duration-200 [clip-path:polygon(10%_0%,90%_0%,100%_50%,90%_100%,10%_100%,0%_50%)]"
            >
              <div className="flex items-center gap-2 text-lg">
                <BoardIconPng className="fill-cream-main" />
                <span>Board Office</span>
              </div>
            </Link>
          )}
        {status !== "unauthenticated" &&
          (
            <>
              <div className="xl:hidden">
                <MobileMenu menuItems={menuItems} phase={phase} />
              </div>
              <NavigationMenu className="hidden xl:flex">
                <NavigationMenuList className="gap-2 md:gap-4 lg:gap-6">
                  {((phase === "Camp" || phase === "Posttest" || phase === "Certificate") || (phase === "Pretest" && isVCK)) && <NavigationMenuItem>
                    <ClassroomDropdown
                      classroomsData={classroomsData}
                      flatClassrooms={flatClassrooms}
                      isLoading={isLoading}
                      isError={isError}
                      className="bg-brown-main text-cream-main hover:bg-brown-main/70 flex h-10 cursor-pointer items-center justify-center px-6 transition-all duration-200 [clip-path:polygon(10%_0%,90%_0%,100%_50%,90%_100%,10%_100%,0%_50%)]"
                    >
                      {(isOpen) => (
                        <div className="flex items-center gap-2 text-lg">
                          <ClassroomIcon
                            className={
                              isOpen ? "stroke-cream-main" : "stroke-cream-main"
                            }
                          />
                          <span>Class</span>
                          {isOpen ? (
                            <ChevronDown className="stroke-cream-main" />
                          ) : (
                            <ChevronUp className="stroke-cream-main" />
                          )}
                        </div>
                      )}
                    </ClassroomDropdown>
                  </NavigationMenuItem>
                  }
                  {(phase === "Camp" || phase === "Posttest" || phase === "Certificate") && (<> <NavigationMenuItem>
                    <NavigationMenuLink
                      asChild
                      className={navigationMenuTriggerStyle()}
                    >
                      <Link
                        href="/qAndA"
                        className="bg-red-main text-cream-main hover:bg-red-main/70 flex h-10 cursor-pointer items-center justify-center px-6 font-bold transition-all duration-200 [clip-path:polygon(10%_0%,90%_0%,100%_50%,90%_100%,10%_100%,0%_50%)]"
                      >
                        <div className="flex items-center gap-2 text-lg">
                          <AskVckIcon className="stroke-cream-main" />
                          <span>Ask Vck</span>
                        </div>
                      </Link>
                    </NavigationMenuLink>
                  </NavigationMenuItem>
                    {menuItems.map((item, index) => {
                      const IconComponent =
                        item.icon === "people"
                          ? PeopleIconPng
                          : item.icon === "smile"
                            ? StaffInfoIconPng
                            : BoardIconPng;
                      return (
                        <NavigationMenuItem key={index}>
                          <NavigationMenuLink
                            asChild
                            className={navigationMenuTriggerStyle()}
                          >
                            <Link
                              href={item.href}
                              className="bg-red-main text-cream-main hover:bg-red-main/70 flex h-10 cursor-pointer items-center justify-center px-6 font-bold transition-all duration-200 [clip-path:polygon(10%_0%,90%_0%,100%_50%,90%_100%,10%_100%,0%_50%)]"
                            >
                              <div className="flex items-center gap-2 text-lg">
                                <IconComponent className="fill-cream-main" />
                                <span>{item.label}</span>
                              </div>
                            </Link>
                          </NavigationMenuLink>
                        </NavigationMenuItem>
                      );
                    })}
                    {/* {phase === "Posttest" && isCamper && (
                    <NavigationMenuItem>
                      <NavigationMenuLink
                        asChild
                        className={navigationMenuTriggerStyle()}
                      >
                        <Link
                          href="/posttest"
                          className="bg-red-main text-cream-main hover:bg-red-main/70 flex h-10 cursor-pointer items-center justify-center px-6 font-bold transition-all duration-200 [clip-path:polygon(10%_0%,90%_0%,100%_50%,90%_100%,10%_100%,0%_50%)]"
                        >
                          <div className="flex items-center gap-2 text-lg">
                            <span>ดูห้องสอบ</span>
                          </div>
                        </Link>
                      </NavigationMenuLink>
                    </NavigationMenuItem>
                  )} */}
                    <NavigationMenuItem>
                      <NavigationMenuLink
                        asChild
                        className={navigationMenuTriggerStyle()}
                      >
                        <Link
                          href="https://docs.google.com/forms/d/e/1FAIpQLSfR03Apzy243_-y1TPi0ohxklpF5H1wd_fdw3c8Gp8m6EuCpA/viewform"
                          target="_blank"
                          rel="noopener noreferrer"
                          className="bg-red-main text-cream-main hover:bg-red-main/70 flex h-10 cursor-pointer items-center justify-center px-6 font-bold transition-all duration-200 [clip-path:polygon(10%_0%,90%_0%,100%_50%,90%_100%,10%_100%,0%_50%)]"
                        >
                          <div className="flex items-center gap-2 text-lg">
                            <TriangleAlert className="stroke-cream-main" />
                            <span>แจ้งเว็ปบั๊ก</span>
                          </div>
                        </Link>
                      </NavigationMenuLink>
                    </NavigationMenuItem>
                    <NavigationMenuItem>
                      <NavigationMenuLink
                        asChild
                        className={navigationMenuTriggerStyle()}
                      >
                        <Link
                          href="/account"
                          className="bg-red-main text-cream-main hover:bg-red-main/70 flex h-10 cursor-pointer items-center justify-center px-6 font-bold transition-all duration-200 [clip-path:polygon(10%_0%,90%_0%,100%_50%,90%_100%,10%_100%,0%_50%)]"
                        >
                          <div className="flex items-center gap-2 text-lg">
                            <UserCircleIcon className="stroke-cream-main" />
                            <span>Profile</span>
                          </div>
                        </Link>
                      </NavigationMenuLink>
                    </NavigationMenuItem>
                  </>
                  )
                  }
                </NavigationMenuList>
              </NavigationMenu>
            </>
          )}
      </div>
    </header>
  );
}