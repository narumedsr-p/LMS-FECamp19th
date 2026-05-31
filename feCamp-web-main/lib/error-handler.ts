import { AxiosError } from "axios";

// ฟังก์ชันสำหรับพ่น Log แบบ Technical โดยเฉพาะ
export const logApiError = (error: AxiosError, prefix = "API_ERROR") => {
  const { config, response, code } = error;
  const status = response?.status;
  const method = config?.method?.toUpperCase();
  const url = config?.url;
  const serverData = response?.data;

  console.error(
    `[${prefix}] ${method} ${url} | Status: ${status || "Network/Timeout"} | Code: ${code}`,
    {
      message: error.message,
      serverData,
    }
  );
};

export const formatApiError = (error: AxiosError) => {
  const status = error.response?.status;
  const code = error.code;

  let message = "เกิดข้อผิดพลาดกรุณาลองใหม่อีกครั้ง";

  if (status === 401) message = "กรุณาเข้าสู่ระบบ";
  else if (status === 403) message = "คุณไม่มีสิทธิ์เข้าถึงส่วนนี้";
  else if (status === 404) message = "ไม่พบข้อมูลที่ต้องการ";
  else if (status && status >= 500) message = "เซิร์ฟเวอร์ขัดข้อง กรุณาลองใหม่ภายหลัง";
  else if (code === "ECONNABORTED") message = "การเชื่อมต่อใช้เวลานานเกินไป (Timeout)";
  else if (!status) message = "ไม่สามารถเชื่อมต่อกับเซิร์ฟเวอร์ได้";

  return {
    message,
    status,
    code,
    originalError: error,
  };
};