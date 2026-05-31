import type { DefaultSession } from "next-auth";
import type { roleName } from "./userTypes";

declare module "next-auth" {
  interface Session {
    user: {
      userId: number;
      profileType: string;
      roles: Array<roleName>;
      backendCookie: string;
      csrfToken: string;
      baanId: number;
      name: string;
      surname: string;
    } & DefaultSession["user"];
  }

  interface User {
    userId: number;
    profileType: string;
    roles: Array<roleName>;
    backendCookie: string;
    csrfToken: string;
    baanId: number;
    name: string;
    surname: string;
  }
}

declare module "next-auth/jwt" {
  interface JWT {
    userId: number;
    profileType: string;
    roles: Array<roleName>;
    backendCookie: string;
    csrfToken: string;
    baanId: number;
    name: string;
    surname: string;
  }
}
