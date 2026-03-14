package com.fecamp19.backend.services.classroom;

import com.fecamp19.backend.enums.SUBJECT;

import com.fecamp19.backend.exceptions.FileUploadException;
import com.fecamp19.backend.models.classroom.Material;
import com.fecamp19.backend.repositories.classroom.MaterialRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class MaterialService {
    @Autowired
    private MaterialRepository materialRepository;
    @Autowired
    private S3Client s3Client;

    private final String materialsBucketName = "materials";

    public Material findMaterialById(Long id){
        return materialRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Material not found"));
    }

    public Page<Material> findMaterialByClassId(Long classId, int page, int limit, String sortBy, String sortDirection){
        Sort sort = "desc".equalsIgnoreCase(sortDirection)
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, limit, sort);
        return materialRepository.findByClassroomId(classId, pageable);
    }

    public List<Material> createMaterial(SUBJECT subject, MultipartFile file, List<Long> baanIds){
        // 1 file, multiple materials
        String key = System.currentTimeMillis() + "-" + file.getOriginalFilename();

        PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                .bucket(materialsBucketName)
                .key(key)
                .contentType(file.getContentType())
                .build();

        try {
            PutObjectResponse response = s3Client.putObject(
                    putObjectRequest,
                    RequestBody.fromBytes(file.getBytes())
            );
        } catch (IOException e) {
            throw new FileUploadException("asd");
        }

        String url = "https://" + materialsBucketName + ".s3.amazonaws.com/" + key;

        // save material to db...

        return new ArrayList<>();
    }

    public void deleteMaterial(Long id){
        Material material = findMaterialById(id);

        materialRepository.deleteById(id);
    }
}
