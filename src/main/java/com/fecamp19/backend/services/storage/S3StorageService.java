package com.fecamp19.backend.services.storage;

import io.awspring.cloud.s3.S3Template;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.PutObjectPresignRequest;

import java.io.IOException;
import java.time.Duration;

@Service
public class S3StorageService implements StorageService {
    private final S3Template s3Template;
    private final S3Presigner s3Presigner;

    @Value("${spring.cloud.aws.s3.bucket-name}")
    private String bucketName;

    @Value("${spring.cloud.aws.region.static}")
    private String region;

    public S3StorageService(S3Template s3Template, S3Presigner s3Presigner) {
        this.s3Template = s3Template;
        this.s3Presigner = s3Presigner;
    }

    @Override
    public S3UploadResponse uploadFile(MultipartFile file) {
        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        try {
            var resource = s3Template.upload(bucketName, fileName, file.getInputStream());
            return new S3UploadResponse(fileName, resource.getURL().toString());
        } catch (IOException e) {
            throw new RuntimeException("Can't Upload File : " + e.getMessage());
        }
    }

    @Override
    public void deleteFile(String fileKey) {
        try {
            s3Template.deleteObject(bucketName, fileKey);
        } catch (Exception e) {
            throw new RuntimeException("Can't Delete File : " + e.getMessage());
        }
    }

    @Override
    public S3PresignedUrlResponse generatePresignedUrl(String fileName, String contentType) {
        String fileKey = System.currentTimeMillis() + "_" + fileName;

        PutObjectPresignRequest presignRequest = PutObjectPresignRequest.builder()
                .signatureDuration(Duration.ofMinutes(15))
                .putObjectRequest(PutObjectRequest.builder()
                        .bucket(bucketName)
                        .key(fileKey)
                        .contentType(contentType)
                        .build())
                .build();

        String uploadUrl = s3Presigner.presignPutObject(presignRequest).url().toString();
        String fileUrl = "https://" + bucketName + ".s3." + region + ".amazonaws.com/" + fileKey;

        return new S3PresignedUrlResponse(uploadUrl, fileKey, fileUrl);
    }
}
