"use client";

import { Skeleton } from "@/components/ui/skeleton";
import { useClassroomsByBaanId, useClassroomsBySubject } from "@/hooks/useApi";
import type { MenuItem } from "@/hooks/useMenuItems";
import { AlertCircle, ChevronDown, Menu, TriangleAlert, X } from "lucide-react";
import { useSession } from "next-auth/react";
import Link from "next/link";
import { useState } from "react";
import {
  AskVckIcon,
  BoardIconPng,
  ClassroomIcon,
  PeopleIconPng,
  StaffInfoIconPng,
  UserCircleIcon,
} from "./NavbarIcon";

interface MobileMenuProps {
  menuItems: Array<MenuItem>;
  phase?: string;
}

export function MobileMenu({ menuItems, phase }: MobileMenuProps) {
  const { data: session } = useSession();
  // const isCamper = session?.user?.profileType !== "STAFF";
  const canAccessAllClass =
    session?.user?.roles?.some((r) => r === "ROLE_VCK" || r === "ROLE_ADMIN") ??
    false;
  const isVCK = session?.user.roles.some((r) => r === "ROLE_VCK");
  const [isOpen, setIsOpen] = useState(false);
  const [isClassroomOpen, setIsClassroomOpen] = useState(false);
  const [openSubjects, setOpenSubjects] = useState<Set<string>>(new Set());

  const {
    data: classroomsData,
    isLoading: isLoadingBySubject,
    isError: isErrorBySubject,
  } = useClassroomsBySubject();
  const {
    data: classroomsByBaan,
    isLoading: isLoadingByBaan,
    isError: isErrorByBaan,
  } = useClassroomsByBaanId(session?.user?.baanId ?? 0);

  const isLoading = canAccessAllClass ? isLoadingBySubject : isLoadingByBaan;
  const isError = canAccessAllClass ? isErrorBySubject : isErrorByBaan;
  const flatClassrooms = !canAccessAllClass
    ? (classroomsByBaan?.data ?? [])
    : undefined;

  if (!session) {
    return null;
  }

  const toggleMenu = () => setIsOpen(!isOpen);
  const toggleClassroom = () => setIsClassroomOpen(!isClassroomOpen);

  const toggleSubject = (subject: string) => {
    setOpenSubjects((prev) => {
      const newSet = new Set(prev);
      if (newSet.has(subject)) {
        newSet.delete(subject);
      } else {
        newSet.add(subject);
      }
      return newSet;
    });
  };

  const getIcon = (iconName: string) => {
    switch (iconName) {
      case "people":
        return PeopleIconPng;
      case "smile":
        return StaffInfoIconPng;
      case "board":
        return BoardIconPng;
      default:
        return PeopleIconPng;
    }
  };

  return (
    <>
      <button
        onClick={toggleMenu}
        className="bg-red-main text-cream-main hover:bg-red-main/70 flex h-10 w-10 cursor-pointer items-center justify-center transition-all duration-200 [clip-path:polygon(10%_0%,90%_0%,100%_50%,90%_100%,10%_100%,0%_50%)]"
        aria-label="Toggle menu"
      >
        {isOpen ? (
          <X className="stroke-cream-main h-6 w-6" />
        ) : (
          <Menu className="stroke-cream-main h-6 w-6" />
        )}
      </button>

      {isOpen && (
        <>
          <div
            className="fixed inset-0 z-40 bg-black/50"
            onClick={toggleMenu}
          />
          <div className="bg-orange-main fixed top-16 right-0 z-50 max-h-[calc(100vh-4rem)] w-64 overflow-y-auto shadow-lg">
            <nav className="flex flex-col gap-2 p-4">
              {(phase === "Camp" || phase === "Posttest" || phase === "Certificate") &&
                <Link
                  href="/qAndA"
                  onClick={toggleMenu}
                  className="bg-red-main text-cream-main hover:bg-red-main/70 flex items-center gap-3 rounded-lg px-4 py-3 transition-all duration-200"
                >
                  <AskVckIcon className="stroke-cream-main" />
                  <span className="font-bold">Ask Vck</span>
                </Link>
              }

              {((phase === "Camp" || phase === "Posttest" || phase === "Certificate") || (phase === "Pretest" && isVCK)) && <div className="bg-red-main text-cream-main overflow-hidden rounded-lg">
                <button
                  onClick={toggleClassroom}
                  className="hover:bg-red-main/70 flex w-full items-center gap-3 px-4 py-3 transition-all duration-200"
                >
                  <ClassroomIcon className="stroke-cream-main" />
                  <span className="flex-1 text-left font-bold">Class</span>
                  <ChevronDown
                    className={`stroke-cream-main h-5 w-5 transition-transform duration-200 ${isClassroomOpen ? "rotate-180" : ""
                      }`}
                  />
                </button>

                {isClassroomOpen && (
                  <div className="bg-brown-A/30 border-brown-A/50 border-t">
                    {isLoading && (
                      <div className="space-y-2 p-3">
                        <Skeleton className="h-4 w-20" />
                        <Skeleton className="h-4 w-32" />
                      </div>
                    )}

                    {isError && (
                      <div className="text-cream-main/70 flex items-center gap-2 p-3">
                        <AlertCircle className="h-4 w-4" />
                        <span className="text-sm">Failed to load classes</span>
                      </div>
                    )}

                    {!isLoading &&
                      !isError &&
                      flatClassrooms !== undefined &&
                      flatClassrooms.length === 0 && (
                        <div className="text-cream-main/70 p-3">
                          <span className="text-sm">No classes available</span>
                        </div>
                      )}

                    {!isLoading &&
                      !isError &&
                      flatClassrooms !== undefined &&
                      flatClassrooms.map((classroom) => (
                        <Link
                          key={classroom.classId}
                          href={`/home/class/${classroom.classId}`}
                          onClick={toggleMenu}
                          className="hover:bg-brown-A text-cream-main block px-4 py-2 text-sm transition-colors duration-150"
                        >
                          {classroom.subject}
                        </Link>
                      ))}

                    {!isLoading &&
                      !isError &&
                      flatClassrooms === undefined &&
                      classroomsData?.data.length === 0 && (
                        <div className="text-cream-main/70 p-3">
                          <span className="text-sm">No classes available</span>
                        </div>
                      )}

                    {!isLoading &&
                      !isError &&
                      flatClassrooms === undefined &&
                      classroomsData?.data.map((subjectGroup) => {
                        const isSubjectOpen = openSubjects.has(
                          subjectGroup.subject,
                        );
                        return (
                          <div
                            key={subjectGroup.subject}
                            className="border-brown-A/30 border-b last:border-0"
                          >
                            <button
                              onClick={() =>
                                toggleSubject(subjectGroup.subject)
                              }
                              className="hover:bg-brown-A/50 text-cream-main/90 flex w-full items-center justify-between px-4 py-2 text-sm font-semibold transition-colors duration-150"
                            >
                              <span>{subjectGroup.subject}</span>
                              <ChevronDown
                                className={`h-4 w-4 transition-transform duration-200 ${isSubjectOpen ? "rotate-180" : ""
                                  }`}
                              />
                            </button>
                            {isSubjectOpen && (
                              <div className="pb-2">
                                {subjectGroup.classrooms.length === 0 ? (
                                  <div className="text-cream-main/60 px-6 py-1 text-xs">
                                    No classes
                                  </div>
                                ) : (
                                  subjectGroup.classrooms.map((classroom) => (
                                    <Link
                                      key={classroom.classId}
                                      href={`/home/class/${classroom.classId}`}
                                      onClick={toggleMenu}
                                      className="hover:bg-brown-A text-cream-main block px-6 py-2 text-sm transition-colors duration-150"
                                    >
                                      {classroom.baanTitle}
                                    </Link>
                                  ))
                                )}
                              </div>
                            )}
                          </div>
                        );
                      })}
                  </div>
                )}
              </div>
              }

              {
                (phase === "Camp" || phase === "Posttest" || phase === "Certificate") && (<>{menuItems.map((item, index) => {
                  const IconComponent = getIcon(item.icon);
                  return (
                    <Link
                      key={index}
                      href={item.href}
                      onClick={toggleMenu}
                      className="bg-red-main text-cream-main hover:bg-red-main/70 flex items-center gap-3 rounded-lg px-4 py-3 transition-all duration-200"
                    >
                      <IconComponent className="fill-cream-main" />
                      <span className="font-bold">{item.label}</span>
                    </Link>
                  );
                })}

                  {/* {phase === "Posttest" && isCamper && (
                <Link
                  href="/posttest"
                  onClick={toggleMenu}
                  className="bg-red-main text-cream-main hover:bg-red-main/70 flex items-center gap-3 rounded-lg px-4 py-3 transition-all duration-200"
                >
                  <span className="font-bold">ดูห้องสอบ</span>
                </Link>
              )} */}
                  <Link
                    href="https://docs.google.com/forms/d/e/1FAIpQLSfR03Apzy243_-y1TPi0ohxklpF5H1wd_fdw3c8Gp8m6EuCpA/viewform"
                    target="_blank"
                    rel="noopener noreferrer"
                    onClick={toggleMenu}
                    className="bg-red-main text-cream-main hover:bg-red-main/70 flex items-center gap-3 rounded-lg px-4 py-3 transition-all duration-200"
                  >
                    <TriangleAlert className="stroke-cream-main" />
                    <span className="font-bold">แจ้งเว็ปบั๊ก</span>
                  </Link>
                  <Link
                    href="/account"
                    onClick={toggleMenu}
                    className="bg-red-main text-cream-main hover:bg-red-main/70 flex items-center gap-3 rounded-lg px-4 py-3 transition-all duration-200"
                  >
                    <UserCircleIcon className="stroke-cream-main" />
                    <span className="font-bold">Profile</span>
                  </Link>
                </>
                )}
            </nav>
          </div>
        </>
      )}
    </>
  );
}