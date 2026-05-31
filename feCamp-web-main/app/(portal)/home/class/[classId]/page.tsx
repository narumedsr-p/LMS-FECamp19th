
import AnnouncementSection from "@/components/homePage/classroom/AnnouncementSection";
import FileSection from "@/components/homePage/classroom/FileSection";
import BackButton from "@/components/homePage/classroom/BackButton";
import ClassHeader from "@/components/homePage/classroom/ClassHeader";

export default async function ClassPage({ params }: {
  params: Promise<{ classId: string }>;
}) {
  const { classId } = await params;

  return (

    <div className="flex min-h-screen flex-col font-text isolate bg-[url('/classPage/classBackground.png')]">
      <main className="mx-auto w-full flex-1 mt-6  ">
        {/* Container หลัก */}
        <div className="relative flex w-full items-center justify-between px-8 pt-8 pb-10 isolate">

          <div className="relative z-10 w-40 flex justify-start pl-10">
            <BackButton />
          </div>

          <div className="relative z-10 flex-1 flex justify-center">
            <ClassHeader classId={classId} />
          </div>

          <div className="relative z-10 w-40 flex justify-end">
          </div>

          {/* รูปม้วนกระดาษ (Background) */}
          <div className="absolute inset-0 -z-10 flex justify-center">
            <img
              src="/classPage/classTitleDesktop.png"
              alt="background"
              className="absolute left-0 w-full h-[140%] top-1/2 -translate-y-1/2 object-cover md:object-fill"
              style={{ filter: "drop-shadow(0px 4px 10px rgba(0,0,0,0.1))" }}
            />
          </div>
        </div>

        <AnnouncementSection classId={classId} />

        <FileSection classId={classId} />
        
        <div className="w-full -mt-4 md:-mt-8">
          <img 
            src="/classPage/Instructor.png" 
            alt="Instructor Decoration" 
            className="w-full h-auto object-contain opacity-90"
          />
        </div>

      </main>

    </div>
  );
}

//initial