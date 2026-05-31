// Example React Query hooks for data fetching

import {
  announcementApi,
  camperApi,
  classroomApi,
  materialApi,
  phaseApi,
  remarkApi,
  staffApi,
  userApi,
  boardApi,
  examApi
} from "@/lib/api";
import type { BoardOfficeMaterialItem } from "@/types/boardOfficeTypes";
import type { ChangePhasePayload } from "@/types/phaseTypes";
import { useMutation, useQuery, useQueryClient, useInfiniteQuery } from "@tanstack/react-query";
import { BoardRequestBody, InteractRequestBody, UpdateBoardRequestBody } from "@/types/messageTypes";
import { useSession } from "next-auth/react";
import { profileApi, baanApi, scoreApi } from "@/lib/api";

export function useCurrentUser() {
  return useQuery({
    queryKey: ["currentUser"],
    queryFn: userApi.getCurrentUser,
  });
}

// Camper hooks
export function useCampers(baanId?: number, searchString?: string) {
  return useInfiniteQuery({
    queryKey: ["campers", baanId, searchString],
    queryFn: ({ pageParam }) => camperApi.getCampers(baanId, searchString, pageParam as number),
    initialPageParam: 1,
    getNextPageParam: (lastPage) => {
      const current = lastPage.meta.currentPage;
      const total = lastPage.meta.totalPages;
      return current < total ? current + 1 : undefined;
    },
  });
}

export function useCamper(id: number) {
  return useQuery({
    queryKey: ["campers", id],
    queryFn: () => camperApi.getCamperById(id),
    enabled: !!id,
  });
}

export function useCreateCamper() {
  const queryClient = useQueryClient();

  return useMutation({
    mutationFn: camperApi.createCamper,
    onSuccess: () => {
      // Invalidate and refetch campers list
      queryClient.invalidateQueries({ queryKey: ["campers"] });
    },
  });
}

// Board hooks
export function useBoards(params?: {
  page?: number;
  limit?: number;
  onlyMe?: boolean;
  resolved?: boolean | null;
  subject?: string;
}) {
  return useQuery({
    queryKey: ["boards", params],
    queryFn: () => boardApi.getBoards(params),
    refetchInterval: 5000,
  });
}

export function useBoard(boardId: string) {
  return useQuery({
    queryKey: ["board", boardId],
    queryFn: () => boardApi.getBoard(boardId),
    enabled: !!boardId,
  });
}

export function useCreateBoard() {
  const queryClient = useQueryClient();

  return useMutation({
    mutationFn: (data: BoardRequestBody) => boardApi.createBoard(data),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ["boards"] });
    },
  });
}

export function useBoardInteractions(
  boardId: string,
  params?: { page?: number; limit?: number },
) {
  return useQuery({
    queryKey: ["boardInteractions", boardId, params],
    queryFn: () => boardApi.getBoardInteractions(boardId, params),
    enabled: !!boardId,
    refetchInterval: 5000,
  });
}

export function useBoardInteractionsInfinite(boardId: string, limit = 10) {
  return useInfiniteQuery({
    queryKey: ["boardInteractionsInfinite", boardId],
    queryFn: ({ pageParam }) =>
      boardApi.getBoardInteractions(boardId, { page: pageParam, limit, order: "desc" }),
    initialPageParam: 1,
    getNextPageParam: (lastPage, _, lastPageParam) => {
      if (lastPageParam < lastPage.meta.totalPages) return lastPageParam + 1;
      return undefined;
    },
    enabled: !!boardId,
    refetchInterval: 5000,
  });
}

export function useGetAllBoardsUpdatedTime() {
  return useQuery({
    queryKey: ["getAllBoardsUpdatedTime"],
    queryFn: () => boardApi.getAllBoardsUpdatedTime(),
    refetchInterval: 5000,
  });
}

export function useCreateInteraction(boardId: string) {
  const queryClient = useQueryClient();

  return useMutation({
    mutationFn: (data: InteractRequestBody) =>
      boardApi.createInteraction(boardId, data),
    onSuccess: () => {
      queryClient.invalidateQueries({
        queryKey: ["boardInteractionsInfinite", boardId],
      });
      queryClient.invalidateQueries({
        queryKey: ["getAllBoardsUpdatedTime"],
      });
    },
  });
}

export function useUpdateInteraction(boardId: string) {
  const queryClient = useQueryClient();

  return useMutation({
    mutationFn: ({
      conversationId,
      message,
    }: {
      conversationId: string;
      message: string;
    }) => boardApi.updateInteraction(conversationId, { message }),
    onSuccess: () => {
      queryClient.invalidateQueries({
        queryKey: ["boardInteractionsInfinite", boardId],
      });
    },
  });
}

export function useDeleteInteraction(boardId: string) {
  const queryClient = useQueryClient();

  return useMutation({
    mutationFn: (conversationId: string) =>
      boardApi.deleteInteraction(conversationId),
    onSuccess: () => {
      queryClient.invalidateQueries({
        queryKey: ["boardInteractionsInfinite", boardId],
      });
    },
  });
}

export function useUpdateBoard(boardId: string) {
  const queryClient = useQueryClient();

  return useMutation({
    mutationFn: (data: UpdateBoardRequestBody) =>
      boardApi.updateBoard(boardId, data),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ["boards"] });
      queryClient.invalidateQueries({ queryKey: ["board", boardId] });
    },
  });
}

export function useDeleteBoard() {
  const queryClient = useQueryClient();

  return useMutation({
    mutationFn: (boardId: string) => boardApi.deleteBoard(boardId),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ["boards"] });
    },
  });
}

// Staff hooks
export function useStaffs(
  baanIds?: number[],
  departments?: string[],
  searchString?: string) {
  return useInfiniteQuery({
    queryKey: ["staffs", baanIds, departments, searchString],
    queryFn: ({ pageParam }) => staffApi.getStaffs(baanIds, departments, searchString, pageParam as number),
    initialPageParam: 1,
    getNextPageParam: (lastPage) => {
      const current = lastPage.meta.currentPage;
      const total = lastPage.meta.totalPages;
      return current < total ? current + 1 : undefined;
    },
  });
}

export function useStaff(id: number) {
  return useQuery({
    queryKey: ["staffs", id],
    queryFn: () => staffApi.getStaffById(id),
    enabled: !!id,
  });
}

// Classroom hooks
export function useClassroomsBySubject(subjects?: string[]) {
  const { data: session, status } = useSession();
  return useQuery({
    queryKey: ["classrooms", "subject", subjects],
    queryFn: () => classroomApi.getClassroomsBySubject(subjects),
    enabled: !!session && status === "authenticated",
    staleTime: 1000 * 60 * 60 * 2, // 2 hour
  });
}

export function useBaans() {
  return useQuery({
    queryKey: ["baans"],
    queryFn: () => baanApi.getBaans("asc"),
  });
}

export function useClassroomsByBaanId(baanId: number) {
  return useQuery({
    queryKey: ["classrooms", baanId],
    queryFn: () => classroomApi.getClassroomsByBaanId(baanId),
    enabled: !!baanId,
  });
}

// Admin hooks
export function usePhase() {
  return useQuery({
    queryKey: ["phase"],
    queryFn: phaseApi.getPhase,
    staleTime: 1000 * 60 * 60 * 3,
  });
}

export function useUpdatePhase() {
  const queryClient = useQueryClient();

  return useMutation({
    mutationFn: (payload: ChangePhasePayload) => phaseApi.updatePhase(payload),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ["phase"] });
    },
  });
}

export function useMyBaan() {
  return useQuery({
    queryKey: ["baan"],
    queryFn: async () => {
      const res = await baanApi.getBaans();
      return res.data?.[0] || null;
    },
  });
}

export function useClassroomById(classId: string) {
  return useQuery({
    queryKey: ["classroom", classId],
    // เรียกใช้จากไฟล์ API ที่เราเพิ่งเพิ่มเข้าไป
    queryFn: () => classroomApi.getClassroomById(classId), 
    enabled: !!classId,
  });
}

export function useAnnouncements() {
  return useQuery({
    queryKey: ["announcements"],
    queryFn: () => announcementApi.getAnnouncements(),
  });
}

export function useBoardOfficeAnnouncements() {
  return useQuery({
    queryKey: ["board-office", "announcements"],
    queryFn: () =>
      announcementApi.getAnnouncements({
        page: 1,
        limit: 100,
        sortByOrder: "desc",
      }),
    staleTime: 1000 * 60 * 3,
  });
}

export function useBoardOfficeMaterials() {
  return useQuery({
    queryKey: ["board-office", "materials"],
    queryFn: async () => {
      const classroomsBySubject = await classroomApi.getClassroomsBySubject();
      const classInfos = classroomsBySubject.data.flatMap((group) =>
        group.classrooms.map((classroom) => ({
          classId: classroom.classId,
          baanTitle: classroom.baanTitle,
        })),
      );

      const materialRequests = await Promise.allSettled(
        classInfos.map(async (classInfo) => {
          const response = await materialApi.getMaterialsByClassroomId(
            classInfo.classId,
            {
              page: 1,
              limit: 100,
              sortBy: "createdAt",
              sortByOrder: "desc",
            },
          );

          return response.data.map((material) => ({
            ...material,
            baanTitle: classInfo.baanTitle,
          }));
        }),
      );

      return materialRequests
        .filter(
          (
            result,
          ): result is PromiseFulfilledResult<BoardOfficeMaterialItem[]> =>
            result.status === "fulfilled",
        )
        .flatMap((result) => result.value)
        .sort(
          (a, b) =>
            new Date(b.createdAt).getTime() - new Date(a.createdAt).getTime(),
        );
    },
    staleTime: 1000 * 60 * 3,
  });
}

export function useProfileMe() {
  return useQuery({
    queryKey: ["profile", "me"],
    queryFn: () => profileApi.getMe(),
  });
}


// Remark hooks
export function useRemarks(camperId: number, sortByOrder?: string) {
  return useQuery({
    queryKey: ["remarks", camperId, sortByOrder],
    queryFn: () => remarkApi.getRemarksByCamperId(camperId, sortByOrder),
    enabled: !!camperId,
  });
}

export function useCreateRemark(camperId: number) {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: (data: { note: string }) => remarkApi.createRemark(camperId, data),
    onSuccess: () => {
      queryClient.invalidateQueries({
        queryKey: ["remarks", camperId],
      });
      queryClient.invalidateQueries({
        queryKey: ["remarkCount", camperId],
      });
    },
  });
}
// Profile hook
export function useMyProfile() {
  return useQuery({
    queryKey: ["profile", "me"],
    queryFn: profileApi.getMyProfile,
  });
}


// Scores hook
export function useMyScores(enabled = true) {
  return useQuery({
    queryKey: ["scores"],
    queryFn: () => scoreApi.getMyScores(),
    enabled,
  });
}

export function useMyStatistics(
  testType: "PRETEST" | "POSTTEST",
  subject: "TPAT3" | "MATHS" | "PHYSICS" | "CHEMISTRY" | "TOTAL",
  enabled = true
) {
  return useQuery({
    queryKey: ["statistics", testType, subject],
    queryFn: () => scoreApi.getMyStatistics(testType, subject),
    enabled,
  });
}


export function useDeleteRemark() {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: (remarkId: number) => remarkApi.deleteRemark(remarkId),
    onSuccess: () => {
      queryClient.invalidateQueries({
        queryKey: ["remarks"],
      });
      queryClient.invalidateQueries({
        queryKey: ["remarkCount"],
      });
    },
  });
}

export function useUpsertRemarkVisitTime(camperId: number) {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: () => remarkApi.upsertRemarkVisitTime(camperId),
    onSuccess: () => {
      queryClient.setQueryData(["campers"], (oldData: any) => {
        if(!oldData) return oldData;
        return {
          ...oldData,
          pages: oldData.pages.map((page: any) => ({
            ...page,
            data: page.data.map((camper: any) =>
              camper.userId === camperId
                ? { ...camper, unreadRemarks: 0 }
                : camper
            ),
          })),
        };
      });
    },
  });
}

export function useCountRemark(camperId: number) {
  return useQuery({
    queryKey: ["remarkCount", camperId],
    queryFn: () => remarkApi.countRemark(camperId),
    enabled: !!camperId,
  });
}

export function useMyExamVenue() {
  return useQuery({
    queryKey: ["examVenue", "me"],
    queryFn: examApi.getMyVenues,
  });
}
