import type { NextConfig } from "next";

const nextConfig: NextConfig = {
  turbopack: {
    root: __dirname,
  },
  images: {
    unoptimized: true,
    remotePatterns: [
      {
        protocol: "https",
        hostname: "fecamp-backend-s3.s3.ap-southeast-1.amazonaws.com",
      },
      {
        protocol: "http",
        hostname: "localhost",
        port: "4566",
      },
      {
        protocol: "http",
        hostname: "s3-local",
        port: "4566",
      },
    ],
  },
};

export default nextConfig;
