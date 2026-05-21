package com.fecamp19.backend.services.storage;

public record S3PresignedUrlResponse(
        String uploadUrl,
        String fileKey,
        String fileUrl
) {}
