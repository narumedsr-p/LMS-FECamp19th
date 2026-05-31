import axios, { AxiosError } from "axios";
import https from "https";
import http from "http";
import { formatApiError, logApiError } from "./error-handler";
import qs from "qs";

const keepAliveAgent = {
  httpAgent: new http.Agent({ keepAlive: true }),
  httpsAgent: new https.Agent({ keepAlive: true }),
};

export const api = axios.create({
  baseURL: "/api/proxy",
  timeout: 10000,
  paramsSerializer: (params) =>
    qs.stringify(params, { arrayFormat: "comma" }),
});

api.interceptors.response.use(
  (response) => response.data,
  (error: AxiosError) => {
    logApiError(error, "PROXY_API");
    const formatted = formatApiError(error); // แปลงเป็นไทย + สรุป Object
    return Promise.reject(formatted);
  },
);
//for authentication
export const rawApi = axios.create({
  baseURL: process.env.NEXT_PUBLIC_API_URL || "http://localhost:8000/api",
  withCredentials: true,
  timeout: 10000,
  ...keepAliveAgent,
});

rawApi.interceptors.response.use(
  (response) => response,
  (error: AxiosError) => {
    logApiError(error, "RAW_API");
    return Promise.reject(error);
  },
);

//for server-side API calls
export const serverApi = axios.create({
  baseURL: process.env.NEXT_PUBLIC_API_URL || "http://localhost:8000/api",
  withCredentials: true,
  timeout: 10000,
  ...keepAliveAgent,
});

serverApi.interceptors.response.use(
  (response) => response.data,
  (error: AxiosError) => {
    logApiError(error, "SERVER_API");
    return Promise.reject(error);
  },
);