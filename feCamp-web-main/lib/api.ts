import { api, rawApi, serverApi } from "@/lib/axios";
import type {
  AnnouncementApiItem,
  AnnouncementQueryParams,
  ApiListResponse,
  MaterialApiItem,
  MaterialQueryParams,
  PhaseApiRawResponse,
} from "@/types/boardOfficeTypes";
import type { ClassroomsBySubjectResponse, Classroom } from "@/types/classTypes";
import type {
  ChangePhasePayload,
  ChangePhaseResponse,
  PhaseResponse,
} from "@/types/phaseTypes";
import {
  BoardRequestBody,
  BoardResponse,
  BoardsResponse,
  InteractRequestBody,
  InteractsResponse,
  UpdateBoardRequestBody,
} from "@/types/messageTypes";
import { Remark, RemarkVisitTime } from "@/types/classTypes";
import { Camper, Meta, Staff } from "@/types/userTypes";
import { ExamVenueResponse } from "@/types/examTypes";

function normalizePhaseResponse(
  payload: PhaseApiRawResponse | { data: PhaseApiRawResponse },
): PhaseResponse {
  const data = "data" in payload ? payload.data : payload;

  return {
    status: data.status,
    current_phase: data.current_phase ?? data.currentPhase ?? "Closed",
    currentPhase: data.currentPhase,
  };
}

export const authApi = {
  getCsrf: async () => {
    return rawApi.get("/csrf", { withCredentials: true });
  },

  login: async (
    credentials: { username: string; password: string },
    csrfToken: string,
    cookieHeader: string,
  ) => {
    return rawApi.post(
      "/login",
      {
        username: credentials.username,
        password: credentials.password,
      },
      {
        withCredentials: true,
        headers: {
          "X-XSRF-TOKEN": csrfToken,
          Cookie: cookieHeader,
        },
      },
    );
  },
  logout: async () => {
    return api.post("/logout", {}, { withCredentials: true });
  },
  //ใช้สำหรับดึง profileType และ userId ตอนที่ login เท่านั้น ถ้าจะดึงข้อมูล มาแสดงในหน้า account ให้ใช้ api.get
  getUserProfile: async (csrfToken: string, cookieHeader: string) => {
    return rawApi.get("/profile/me", {
      headers: {
        Cookie: cookieHeader,
        "X-XSRF-TOKEN": csrfToken,
      },
    });
  },
};

// User API
export const userApi = {
  getCurrentUser: async () => {
    return api.get("/auth/me");
  },
};

// Camper API
export const camperApi = {
  getCampers: async (baanId?: number, searchString?: string, page?: number): Promise<{ data: Camper[]; meta: Meta }> => {
    return api.get("/v1/campers", { params: { baanId, searchString, page, limit: 20 } });
  },

  getCamperById: async (id: number): Promise<{ data: Camper }> => {
    return api.get(`/v1/campers/${id}`);
  },

  createCamper: async (data: any) => {
    return api.post("/campers", data);
  },

  updateCamper: async (id: number, data: any) => {
    return api.put(`/campers/${id}`, data);
  },
};

// Board API
export const boardApi = {
  getBoards: async (params?: {
    page?: number;
    limit?: number;
    onlyMe?: boolean;
    resolved?: boolean | null;
    subject?: string;
  }): Promise<BoardsResponse> => {
    return api.get("/board", { params });
  },

  createBoard: async (data: BoardRequestBody) => {
    return api.post("/board", data);
  },

  getBoard: async (boardId: string): Promise<BoardResponse> => {
    return api.get(`/board/${boardId}`);
  },

  getBoardInteractions: async (
    boardId: string,
    params?: { page?: number; limit?: number; order?: string },
  ): Promise<InteractsResponse> => {
    return api.get(`/board/${boardId}/interact`, { params });
  },

  createInteraction: async (boardId: string, data: InteractRequestBody) => {
    const formData = new FormData();
    const jsonBlob = new Blob([JSON.stringify({ message: data.message })], {
      type: "application/json",
    });
    formData.append("jsonData", jsonBlob);
    data.files?.forEach((file) => formData.append("multipartFiles", file));
    return api.post(`/board/${boardId}/interact`, formData);
  },

  updateInteraction: async (
    conversationId: string,
    data: { message: string },
  ) => {
    return api.put(`/conversations/${conversationId}`, data);
  },

  deleteInteraction: async (conversationId: string) => {
    return api.delete(`/conversations/${conversationId}`);
  },

  updateBoard: async (
    boardId: string,
    data: UpdateBoardRequestBody,
  ): Promise<BoardResponse> => {
    return api.put(`/board/${boardId}`, data);
  },

  deleteBoard: async (boardId: string) => {
    return api.delete(`/board/${boardId}`);
  },
  getAllBoardsUpdatedTime: async () => {
    return api.get(`/board/update-time`);
  },
};

// Staff API
export const staffApi = {
  getStaffs: async (baanIds?: number[], roles?: string[], searchString?: string, page?: number): Promise<{ data: Staff[]; meta: Meta }> => {
    return api.get("/v1/staffs", { params: { baanIds, roles, searchString, page, limit: 20 } });
  },

  getStaffById: async (id: number) => {
    return api.get(`/v1/staffs/${id}`);
  },
};

export const classroomApi = {
  getClassroomsByBaanId: async (
    baanId: number,
  ): Promise<{ data: Classroom[] }> => {
    return api.get(`/v1/baans/${baanId}/classrooms`);
  },
  getClassroomsBySubject: async (
    subjects?: string[],
  ): Promise<ClassroomsBySubjectResponse> => {
    const params =
      subjects && subjects.length > 0 ? { subjects: subjects.join(",") } : {};
    return api.get("/v1/classrooms/subject", { params });
  },
  getClassroomById: async (classId: string | number) => {
    return api.get(`/v1/classrooms/${classId}`);
  },
};

export const phaseApi = {
  getPhase: async (): Promise<PhaseResponse> => {
    const data = await api.get("/admin/phase");
    return normalizePhaseResponse(data);
  },

  getPhaseServer: async (cookie?: string): Promise<PhaseResponse> => {
    const headers: Record<string, string> = {};
    if (cookie) {
      headers["Cookie"] = cookie;
    }
    const data = await serverApi.get("/admin/phase", { headers });
    return normalizePhaseResponse(data);
  },

  updatePhase: async (payload: ChangePhasePayload): Promise<ChangePhaseResponse> => {
    return api.put("/admin/phase", payload);
  },
};

export const announcementApi = {
  getAnnouncements: async (
    params?: AnnouncementQueryParams,
  ): Promise<ApiListResponse<AnnouncementApiItem>> => {
    return api.get("/v1/announcements", {
      params: {
        sortByOrder: params?.sortByOrder ?? "desc",
        page: params?.page ?? 1,
        limit: params?.limit ?? 100,
        ...(params?.baan ? { baan: params.baan } : {}),
        ...(params?.subject ? { subject: params.subject } : {}),
      },
    });
  },
};

export const materialApi = {
  getMaterialsByClassroomId: async (
    classId: number,
    params?: MaterialQueryParams,
  ): Promise<ApiListResponse<MaterialApiItem>> => {
    return api.get(`/v1/classrooms/${classId}/materials`, {
      params: {
        page: params?.page ?? 1,
        limit: params?.limit ?? 100,
        sortBy: params?.sortBy ?? "createdAt",
        sortByOrder: params?.sortByOrder ?? "desc",
      },
    });
  },
};


export const baanApi = {
  getBaans: async (sortByOrder?: "asc" | "desc") => {
    return api.get("/v1/baans", { params: { sortByOrder } });
  },
};



// Remark API
export const remarkApi = {
  getRemarksByCamperId: async (camperId: number, sortByOrder?: string): Promise<{ data: Remark[] }> => {
    return api.get(`/v1/campers/${camperId}/remarks`, { params: { sortByOrder } });
  },

  createRemark: async (camperId: number, data: { note: string }) => {
    return api.post(`/v1/campers/${camperId}/remarks`, data);
  },

  deleteRemark: async (remarkId: number): Promise<void> => {
    return api.delete(`/v1/remarks/${remarkId}`);
  },

  upsertRemarkVisitTime: async (camperId: number): Promise<{ data: RemarkVisitTime }> => {
    return api.put(`/v1/campers/${camperId}/remark-visit-time`);
  },

  countRemark: async (camperId: number): Promise<{ data: { count: number } }> => {
    return api.get(`/v1/campers/${camperId}/count-remarks`);
  }
};

// Profile API
export const profileApi = {
  getMyProfile: async () => {
    return api.get("/profile/me");
  },
  getMe: async () => {
    return api.get("/profile/me");
  },

  createRemark: async (camperId: number, data: { note: string }) => {
    return api.post(`/v1/campers/${camperId}/remarks`, data);
  }
};

// Score API
export const scoreApi = {
  getMyScores: async () => {
    return api.get("/v1/exams/me/scores");
  },

  getMyStatistics: async (
    testType: "PRETEST" | "POSTTEST",
    subject: "TPAT3" | "MATHS" | "PHYSICS" | "CHEMISTRY" | "TOTAL"
  ) => {
    return api.get("/v1/exams/me/statistics", { params: { testType, subject } });
  },
};

export const examApi = {
  getMyVenues: async (): Promise<ExamVenueResponse> => {
    return api.get("/v1/exams/me/venue");
  },
};
