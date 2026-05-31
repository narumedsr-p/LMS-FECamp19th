import { authApi } from "@/lib/api";
import type { roleName } from "@/types/userTypes";
import NextAuth from "next-auth";
import Credentials from "next-auth/providers/credentials";

export const { handlers, signIn, signOut, auth } = NextAuth({
  pages: {
    signIn: "/login",
  },
  session: {
    strategy: "jwt",
    maxAge: 23 * 60 * 60,
  },
  providers: [
    Credentials({
      credentials: {
        username: { label: "Username", type: "text" },
        password: { label: "Password", type: "password" },
      },
      authorize: async (credentials) => {
        try {
          const csrfRes = await authApi.getCsrf();
          const initialCookies: string[] = csrfRes.headers["set-cookie"] ?? [];
          const csrfToken = extractCsrfToken(initialCookies);
          const initialCookieHeader = initialCookies
            .map((c) => c.split(";")[0])
            .join("; ");

          const loginRes = await authApi.login(
            {
              username: credentials.username as string,
              password: credentials.password as string,
            },
            csrfToken,
            initialCookieHeader,
          );
          console.log(
            `[Auth_Server] Backend Response Status: ${loginRes.status}`,
          );
          const loginCookies = loginRes.headers["set-cookie"] ?? [];
          const loginCookieHeader = loginCookies
            .map((c) => c.split(";")[0])
            .join("; ");
          const finalCookie = [initialCookieHeader, loginCookieHeader]
            .filter(Boolean)
            .join("; ");

          // Spring may rotate XSRF-TOKEN when the session is saved at login; JWT must match the cookie we send.
          const csrfAfterLogin =
            extractCsrfToken(loginCookies) || csrfToken;

          const loginData = loginRes.data.data as {
            userId: number;
            profileType: string;
            baanId: number;
            roles: roleName[];
          };

          if (loginData.profileType !== "STAFF" && !loginData.baanId) {
            console.error("[Auth_Server] Login blocked: camper has no baan assigned", { userId: loginData.userId });
            return null;
          }

          const profileRes = await authApi.getUserProfile(csrfAfterLogin, finalCookie);
          const profileData = profileRes.data;

          return {
            id: loginData.userId.toString(),
            name: profileData.name,
            surname: profileData.surname,
            backendCookie: finalCookie,
            baanId: loginData.baanId,
            csrfToken: csrfAfterLogin,
            userId: loginData.userId,
            profileType: loginData.profileType,
            roles: loginData.roles,
          };
        } catch (error: any) {
          console.error("[Auth_Server] Login failed - Full error:", error);
          console.error("[Auth_Server] Error details:", {
            message: error.message,
            status: error.response?.status,
            statusText: error.response?.statusText,
            data: error.response?.data,
            code: error.code,
          });

          if (error.response) {
            const status = error.response.status;
            if (status === 401 || status === 400) {
              return null; 
            } else if (status === 403) {
              return null; 
            } else if (status === 500) {
              return null;
            }
          }

          if (error.code === "ECONNREFUSED" || error.code === "ETIMEDOUT" || !error.response) {
            console.error("[Auth_Server] Network error detected");
            return null;
          }

          return null; 

          //ที่ต้อง return เป็น null เพราะเป็น practise ของ nextauth เพื่อไม่ให้ข้อมูล error รั่วออกไป
          //ถ้าอยาก debug ต้องไปดูใน terminal 
        }
      },
    }),
  ],
  callbacks: {
    async jwt({ token, user }) {
      if (user) {
        token.id = user.id;
        token.roles = user.roles;
        token.backendCookie = user.backendCookie;
        token.csrfToken = user.csrfToken;
        token.userId = user.userId;
        token.profileType = user.profileType;
        token.baanId = user.baanId;
        token.name = user.name;
        token.surname = user.surname;
        token.roles = user.roles as roleName[];
      }
      return token;
    },
    async session({ session, token }) {
      session.user.id = token.id as string;
      session.user.backendCookie = token.backendCookie as string;
      session.user.csrfToken = token.csrfToken as string;
      session.user.userId = token.userId as number;
      session.user.profileType = token.profileType as string;
      session.user.baanId = token.baanId as number;
      session.user.name = token.name as string;
      session.user.surname = token.surname as string;
      session.user.roles = token.roles as roleName[];
      return session;
    },
  },
});

function extractCsrfToken(cookies: string[] | undefined): string {
  if (!cookies) return "";
  const xsrfCookie = cookies.find((c) => c.includes("XSRF-TOKEN"));
  return xsrfCookie?.split(";")?.[0]?.split("=")?.[1] ?? "";
}
