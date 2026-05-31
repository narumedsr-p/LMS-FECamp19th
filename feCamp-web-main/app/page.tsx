import { auth } from "@/auth";
import ArchivePage from "@/components/defaultPage/ArchivePage";
import ComingSoonPage from "@/components/defaultPage/ComingSoonPage";
import PretestPage from "@/components/defaultPage/PretestPage";
import WelcomePage from "@/components/defaultPage/WelcomePage";
import { Navbar } from "@/components/shared/Navbar";
import { phaseApi } from "@/lib/api";
import type { Phase } from "@/types/phaseTypes";
import {
  HydrationBoundary,
  QueryClient,
  dehydrate,
} from "@tanstack/react-query";

function renderPage(phase: Phase) {
  switch (phase) {
    case "Archived":
      return <ArchivePage />;
    case "Closed":
      return <ArchivePage />;
    case "Pretest":
      return <PretestPage />;
    case "Camp":
      return <WelcomePage />;
    case "Posttest":
      return <WelcomePage />;
    case "Certificate":
      return <WelcomePage />;
    default:
      return <ComingSoonPage />;
  }
}

export default async function Home() {
  const session = await auth();
  const queryClient = new QueryClient();

  await queryClient.prefetchQuery({
    queryKey: ["phase"],
    queryFn: () => phaseApi.getPhaseServer(session?.user?.backendCookie),
  });

  const phaseData = queryClient.getQueryData<{
    status: string;
    currentPhase: Phase;
  }>(["phase"]);
  const currentPhase = phaseData?.currentPhase || "ComingSoon";
  return (
    <HydrationBoundary state={dehydrate(queryClient)}>
      <Navbar />
      {renderPage(currentPhase)}
    </HydrationBoundary>
  );
}
