import { auth } from "@/auth";
import { StaffInfo } from "@/components/staffInfoPage/StaffInfo";
import { redirect } from "next/navigation";
import { FC } from "react";

type StaffInfoPageProps = {};

const StaffInfoPage: FC<StaffInfoPageProps> = async ({}) => {
  const session = await auth();
  if (!session || session.user.profileType !== "STAFF") {
    redirect("/");
  }
  return (
    <>
      <StaffInfo/>
    </>
  );
};

export default StaffInfoPage;
