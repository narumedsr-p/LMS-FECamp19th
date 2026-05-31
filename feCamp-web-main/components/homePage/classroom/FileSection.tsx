"use client";

import FileDownloadCard from "@/components/homePage/classroom/FileDownloadCard";
import { useState } from "react";
import AddFileDialog from "./AddFileDialog2";
import DeleteFileDialog from "./DeleteFileDialog2";
import { api } from "@/lib/axios";
import axios from "axios";
import { useCurrentUser, useClassroomById } from "@/hooks/useApi";
import { useQuery } from "@tanstack/react-query";
import Image from "next/image";
import { toast } from "sonner";

interface MaterialResponse {
  materialId: number;
  classId: number;
  title: string;
  description: string;
  fileName: string;
  fileType: string;
  fileSize: number;
  fileUrl: string;
  createdAt: string;
  updatedAt: string;
}

interface ProfileData {
  roles?: Array<string>;
  data?: {
    roles?: Array<string>;
  };
}
interface ClassFile {
  id: number;
  title: string;
  description: string;
  url: string;
}

interface FileSectionProps {
  classId: string;
}

function useMaterials(classId: string) {
  return useQuery({
    queryKey: ["materials", classId],
    queryFn: async () => {
      const res = await api.get(`v1/classrooms/${classId}/materials`);
      return res.data;
    },
    enabled: !!classId,
  });
}


export default function   FileSection({ classId }: FileSectionProps) {
  const [isAddDialogOpen, setIsAddDialogOpen] = useState(false);
  const [deleteFile, setDeleteFile] = useState<{ id: number; title: string; } | null>(null);
  const [isDeleting, setIsDeleting] = useState(false);

  const { data: meRes } = useCurrentUser();
  const { data: classRes } = useClassroomById(classId);
  const { data: materialsData, refetch } = useMaterials(classId);

  const userRoles: Array<string> = (meRes as ProfileData)?.roles || (meRes as ProfileData)?.data?.roles || [];
  const classroom = classRes?.data;
  const canDeleteFile = userRoles.includes("FULL_ACCESS") || userRoles.includes("DELETE_MATERIAL");
  const canAddFile = userRoles.includes("FULL_ACCESS") || userRoles.includes("CREATE_MATERIAL")

  const files = (materialsData || []).map((item: MaterialResponse) => ({
    id: item.materialId,
    title: item.title,
    description: `${(item.fileSize / 1024 / 1024).toFixed(1)} MB`,
    url: item.fileUrl,
  }));

  const handleAddSubmit = async (data: {
  title: string;
  file: globalThis.File | null;
  baanIds: Array<number>;
}) => {
  if (!data.file || !classroom?.subject) return;

  try {
    const file = data.file;

    const contentType =
      file.type || "application/octet-stream";

    // STEP 1: Get Presigned URL
    const presignedRes = await api.post(
      `/v1/subjects/${classroom.subject}/materials/presigned-url`,
      {
        fileName: file.name,
        contentType,
        fileSize: file.size,
      }
    );

    const {
      uploadUrl,
      fileKey,
      fileUrl,
    } = presignedRes.data;

    // STEP 2: Upload to S3
    const uploadRes = await fetch(uploadUrl, {
      method: "PUT",
      headers: {
        "Content-Type": contentType,
      },
      body: file,
    });

    if (!uploadRes.ok) {
      throw new Error("S3 upload failed");
    }

    // STEP 3: Confirm upload
    await api.post(
      `/v1/subjects/${classroom.subject}/materials/confirm`,
      {
        fileKey,
        fileUrl,
        fileName: file.name,
        fileType: file.name.split(".").pop()?.toLowerCase() || "",
        fileSize: file.size,
        title: data.title,
        description: "",
        baanIds: data.baanIds,
      }
    );

    toast.success("อัปโหลดสำเร็จ");

    setIsAddDialogOpen(false);

    await refetch();

} catch (err: unknown) {
  console.log("WRAPPED ERROR:", err);

  if (axios.isAxiosError(err)) {
    console.log("REAL AXIOS ERROR:", err);

    console.log("REAL RESPONSE:", err.response);

    console.log("REAL SERVER DATA:", err.response?.data);

    console.log(
      "REAL MESSAGE:",
      err.response?.data?.message
    );

    toast.error(
      err.response?.data?.message ??
        "อัปโหลดล้มเหลว"
    );

    return;
  }

  console.error("UNKNOWN ERROR:", err);

  toast.error("อัปโหลดล้มเหลว");
}
};

  const handleDeleteClick = (file: ClassFile) => {
    setDeleteFile(file);
  };

  const handleConfirmDelete = async () => {
    if (!deleteFile) return;

    setIsDeleting(true);

    try {
      await axios.delete(`/api/proxy/v1/materials/${deleteFile.id}`);

      await refetch();
    } catch (err) {
      console.error(err);
    } finally {
      setIsDeleting(false);
      setDeleteFile(null);
    }
  };

  return (
    <div className="my-10 px-8 pb-10">
      <div className="mb-6 flex items-center gap-4 pb-4 ml-10 md:ml-30">
        <div className="relative size-8 flex items-center justify-center mr-3">
          <Image
            src="/classPage/doc.svg"
            alt="เอกสารประกอบการเรียน"
            fill
            className="object-contain"
            priority
          />
        </div>
        <h1 className="text-2xl font-bold">เอกสารประกอบการเรียน</h1>
      </div>

      <div className="mt-5 flex w-full flex-wrap justify-center gap-4 sm:justify-start">
        {files.map((file: ClassFile) => (
          <FileDownloadCard
            key={file.id}
            canManage={canDeleteFile}
            title={file.title}
            description={file.description}
            onDelete={() => handleDeleteClick(file)}
            onDownload={() => {
              if (file.url) {
                window.open(file.url, "_blank");
              }
            }}
          />
        ))}
      </div>

      {canAddFile && (
        <div className="mt-4 flex justify-end gap-3 pt-4 mr-30">
          <button
            onClick={() => setIsAddDialogOpen(true)}
            className="relative shrink-0 transition-all duration-200 hover:scale-105 active:scale-95 drop-shadow-sm hover:drop-shadow-md"
          >
            <Image
              src="/classPage/addFileButton.png" 
              alt="เพิ่มเอกสาร"
              width={132} 
              height={42} 
              className="object-contain"
            />
          </button>
        </div>
      )}

      <AddFileDialog
        isOpen={isAddDialogOpen}
        onClose={() => setIsAddDialogOpen(false)}
        onSubmit={handleAddSubmit}
      />

      <DeleteFileDialog
        isOpen={!!deleteFile}
        onClose={() => setDeleteFile(null)}
        onConfirm={handleConfirmDelete}
        isLoading={isDeleting}
        fileName={deleteFile?.title || ""}
      />
    </div>
  );
}
