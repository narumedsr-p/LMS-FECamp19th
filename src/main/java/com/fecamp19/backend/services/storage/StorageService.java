package com.fecamp19.backend.services.storage;

import org.springframework.web.multipart.MultipartFile;

public interface StorageService {
    S3UploadResponse uploadFile(MultipartFile file);

    void deleteFile(String fileKey);

    S3PresignedUrlResponse generatePresignedUrl(String fileName, String contentType);
}
