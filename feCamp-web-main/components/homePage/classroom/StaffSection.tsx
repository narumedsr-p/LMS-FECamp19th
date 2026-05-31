"use client";

import { useClassroomById } from "@/hooks/useApi";
interface StaffMember {
    name: string;
    engineerDepartment: string;
}
export default function StaffSection({ classId }: { classId: string }) {
    const { data: classRes, isLoading } = useClassroomById(classId);

    const classroom = classRes?.data;
    const staffs = classroom?.staffs || [];

    // ใส่ Loading State สั้นๆ เพื่อไม่ให้หน้ากระตุกตอนกำลังดึงข้อมูล
    if (isLoading) {
        return (
            <div className="flex flex-col items-center py-8">
                <span className="text-sm text-gray-500">กำลังโหลดรายชื่อผู้สอน...</span>
            </div>
        );
    }
    if (!classroom) return null;
    return (
        <div>
            <div className="flex flex-col items-center">
                <h1 className="pb-8 text-3xl font-bold">สอนโดย</h1>
            </div>
            <div className="">
                <div className="flex flex-wrap justify-around gap-6 ">
                    {staffs.length > 0 ? (
                        staffs.map((staff: StaffMember, index: number) => (
                            <div
                                key={index}
                                className="min-w-[20%] rounded-2xl border px-8 py-4 text-center shadow-sm transition-all hover:shadow-md"
                                style={{
                                    backgroundColor: "#FFEECE",
                                    borderColor: "rgba(129, 117, 96, 0.05)",
                                }}
                            >
                                <div className="text-brown-A font-bold">
                                    {staff.name}
                                </div>
                                <div className="mt-1 text-sm ">
                                    {staff.engineerDepartment}
                                </div>
                            </div>
                        ))
                    ) : (
                        <div className="text-sm text-gray-500">
                            ยังไม่มีผู้สอนประจำวิชานี้
                        </div>
                    )}
                </div>
            </div>
        </div>
    )
}