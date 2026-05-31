import { auth } from "@/auth";
import { canAccessPath, isAuthOnlyPath, isProtectedPath } from "@/lib/rbac";
import { canAccessPathInPhase, getBackendWebPhase } from "@/lib/web-phase";
import { NextResponse } from "next/server";

export const proxy = auth(async (req) => {
  const { nextUrl } = req;
  const pathname = nextUrl.pathname;
  const isAuthenticated = Boolean(req.auth?.user);
  const isVCK = isAuthenticated && (req.auth?.user.roles.some((e) => e === "ROLE_VCK") ?? false);
  const webPhase = await getBackendWebPhase();

  if (!canAccessPathInPhase(pathname, webPhase, isVCK)) {
    return NextResponse.redirect(new URL("/", nextUrl));
  }

  if (!isProtectedPath(pathname) && !isAuthOnlyPath(pathname)) {
    return NextResponse.next();
  }

  if (!isAuthenticated) {
    const loginUrl = new URL("/login", nextUrl);
    loginUrl.searchParams.set("callbackUrl", pathname);
    return NextResponse.redirect(loginUrl);
  }

  if (isAuthOnlyPath(pathname)) {
    return NextResponse.next();
  }

  const roles = req.auth?.user?.roles;
  if (!canAccessPath(pathname, roles)) {
    return NextResponse.redirect(new URL("/", nextUrl));
  }

  return NextResponse.next();
});

export const config = {
  matcher: [
    "/((?!api|_next/static|_next/image|favicon.ico|robots.txt|sitemap.xml|.*\\..*).*)",
  ],
};
