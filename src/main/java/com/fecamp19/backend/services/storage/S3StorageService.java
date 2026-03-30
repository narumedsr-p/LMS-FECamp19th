package com.fecamp19.backend.services.storage;

import io.awspring.cloud.s3.S3Template;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class S3StorageService implements StorageService {
    private final S3Template s3Template;

    @Value("${spring.cloud.aws.s3.bucket-name}")
    private String bucketName;

    public S3StorageService(S3Template s3Template) {
        this.s3Template = s3Template;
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
}
