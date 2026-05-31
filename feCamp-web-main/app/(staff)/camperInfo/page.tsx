import { auth } from "@/auth";
import { CamperInfo } from "@/components/camperInfoPage/CamperInfo";
import { redirect } from "next/navigation";
import { FC } from "react";

const CamperInfoPage: FC = async () => {
  const session = await auth();
  if (!session || session.user.profileType !== "STAFF") {
    redirect("/");
  }
  return (
    <>
      <CamperInfo />
    </>
  )
}

export default CamperInfoPage;