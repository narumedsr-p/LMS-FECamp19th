"use client";
import { useClassroomById } from "@/hooks/useApi";
export default function ClassHeader({ classId }: { classId: string }) {
    const { data: classRes, isLoading } = useClassroomById(classId);
    const classroom = classRes?.data;
    if (isLoading) return <div>กำลังโหลด...</div>;
    if (!classroom) return <div>ไม่พบวิชา</div>;
    return (
        <div className="flex flex-col items-center">
            <h1 className="text-5xl font-bold">
                {classroom ? classroom.subject : "ไม่พบวิชา"}
            </h1>
            <h2 className="text-xl font-bold">
                รหัสวิชา: {classroom ? classroom.classId : "-"}
            </h2>
        </div>
    )
}