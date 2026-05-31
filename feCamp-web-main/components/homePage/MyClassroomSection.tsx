import { useSession } from "next-auth/react";
import { ClassroomCard } from "./ClassroomCard"
import { TopicBox } from "./TopicBox"
import { useClassroomsByBaanId } from "@/hooks/useApi"
import { Skeleton } from "@/components/ui/skeleton"

interface MyClassroomSectionProps {
  baanId?: number;
}

const ClassroomCardSkeleton = () => (
  <div className="w-50 [@media(min-width:1200px)]:w-60 [@media(max-width:870px)]:w-45 relative">
    <Skeleton className="w-full aspect-200/320 rounded-2xl bg-tan-main" />
    <div className="absolute inset-0 flex pt-7 items-center flex-col justify-between p-5">
      <Skeleton className="w-30 h-30 [@media(min-width:1200px)]:w-40 [@media(min-width:1200px)]:h-40 rounded-full bg-tan-main/60" />
      <div className="flex flex-col items-center gap-2 w-full">
        <Skeleton className="h-6 w-24 bg-tan-main/60" />
        <Skeleton className="h-px w-36 bg-tan-main/40" />
        <Skeleton className="h-3 w-32 bg-tan-main/60" />
        <Skeleton className="h-3 w-28 bg-tan-main/60" />
        <Skeleton className="h-3 w-20 bg-tan-main/60" />
      </div>
    </div>
  </div>
);

export const MyClassroomSection = ({ baanId }: MyClassroomSectionProps = {}) => {
  const { data: currentUser } = useSession();
  const { data: classrooms, isLoading } = useClassroomsByBaanId(baanId ?? currentUser?.user.baanId ?? 1);
  return (
    <div className="w-full mb-7 relative pt-20">
      <TopicBox src="/home/title/classroomTitle.svg"/>
      <div className="grid [@media(min-width:450px)]:grid-cols-2 grid-cols-1 gap-y-4 [@media(min-width:633px)]:grid-cols-3 [@media(min-width:770px)]:grid-cols-4 py-9.25 justify-between [@media(min-width:998px)]:gap-8.5">
        {isLoading
          ? Array.from({ length: 4 }).map((_, i) => <ClassroomCardSkeleton key={i} />)
          : classrooms?.data.map((e) =>
              <ClassroomCard
                key={e.classId}
                classId={e.classId}
                baanId={e.baanId}
                subjectName={e.subject}
                description=""
                location=""
              />
            )
        }
      </div>
    </div>
  )
}