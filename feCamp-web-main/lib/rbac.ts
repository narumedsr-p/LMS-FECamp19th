import type { roleName } from "@/types/userTypes";

const authOnlyPaths = [
  "/account",
  "/landingPage",
  "/home",
  "/room-announcement",
  "/pretest",
  "/posttest",
  "/qAndA",
  "/feedback",
];

export const routeRoleMap: Array<{
  pathPrefix: string;
  allowedRoles: Array<roleName>;
}> = [
  {
    pathPrefix: "/staffInfo",
    allowedRoles: ["ROLE_NORMAL_STAFF", "ROLE_INFO_STAFF", "ROLE_VCK", "ROLE_ADMIN", "ROLE_BAAN_STAFF"],
  },
  {
    pathPrefix: "/camperInfo",
    allowedRoles: ["ROLE_BAAN_STAFF", "ROLE_Register", "ROLE_NURSE", "ROLE_Supply", "ROLE_ADMIN", "ROLE_NORMAL_STAFF", "ROLE_INFO_STAFF"],
  },
  {
    pathPrefix: "/boardOffice",
    allowedRoles: ["ROLE_ADMIN"],
  },
];

export function canAccessPath(pathname: string, roles: Array<string> | undefined): boolean {
  if (!roles) return false;

  if (roles.includes("ROLE_ADMIN")) {
    return true;
  }

  const matchingRule = routeRoleMap.find((rule) =>
    pathname === rule.pathPrefix || pathname.startsWith(`${rule.pathPrefix}/`),
  );

  if (!matchingRule) {
    return true;
  }

  return roles.some((role) => matchingRule.allowedRoles.includes(role as roleName));
}

export function isProtectedPath(pathname: string): boolean {
  return routeRoleMap.some(
    (rule) => pathname === rule.pathPrefix || pathname.startsWith(`${rule.pathPrefix}/`),
  );
}

export function isAuthOnlyPath(pathname: string): boolean {
  return authOnlyPaths.some(
    (prefix) => pathname === prefix || pathname.startsWith(`${prefix}/`),
  );
}
