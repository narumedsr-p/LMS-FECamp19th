package com.fecamp19.backend.services.classroom;

import com.fecamp19.backend.enums.SUBJECT;

import com.fecamp19.backend.exceptions.FileUploadException;
import com.fecamp19.backend.models.classroom.Classroom;
import com.fecamp19.backend.models.classroom.Material;
import com.fecamp19.backend.models.interaction.Board;
import com.fecamp19.backend.models.interaction.Conversation;
import com.fecamp19.backend.repositories.classroom.ClassroomRepository;
import com.fecamp19.backend.repositories.classroom.MaterialRepository;
import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.IOException;
import java.util.List;

@Service
public class MaterialService {
    @Autowired
    private MaterialRepository materialRepository;
    @Autowired
    private ClassroomRepository classroomRepository;
    @Autowired
    private S3Client s3Client;

    public static final String BUCKET_NAME = "fecamp19-bucket-materials";

    public String uploadFile(MultipartFile file){
        String key = System.currentTimeMillis() + "-" + file.getOriginalFilename();

        PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                .bucket(BUCKET_NAME)
                .key(key)
                .contentType(file.getContentType())
                .build();

        try {
            s3Client.putObject(
                    putObjectRequest,
                    RequestBody.fromBytes(file.getBytes())
            );
        } catch (IOException e) {
            throw new FileUploadException("Invalid file");
        }

        return key;
    }

    public void deleteFile(String key){
        DeleteObjectRequest deleteObjectRequest = DeleteObjectRequest.builder()
                        .bucket(BUCKET_NAME)
                        .key(key)
                        .build();
        s3Client.deleteObject(deleteObjectRequest);
    }

    public String keyToUrl(String key){
        return "https://" + BUCKET_NAME + ".s3.ap-southeast-2.amazonaws.com/" + key;
    }

    public List<Material> createClassroomMaterial(SUBJECT subject, MultipartFile file, List<Long> baanIds, String title, String description, String fileName){
        String fileKey = uploadFile(file);

        List<Material> materials = baanIds.stream().map(
                (baanId) -> {
                    Classroom classroom = classroomRepository.findByBaanIdAndSubject(baanId, subject)
                            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Classroom not found in BaanId: " + baanId.toString()));
                    return Material.builder()
                            .classroom(classroom)
                            .title(title)
                            .description(description)
                            .fileName(fileName)
                            .fileType(FilenameUtils.getExtension(file.getOriginalFilename()))
                            .fileSize((int)file.getSize())
                            .fileUrl(keyToUrl(fileKey))
                            .fileKey(fileKey)
                            .build();
                }).toList();

        return materialRepository.saveAll(materials);
    }

    public Material createBoardMaterial(Board board, MultipartFile file, String title, String description, String fileName){
        String fileKey = uploadFile(file);

        return materialRepository.save(
                Material.builder()
                        .board(board)
                        .title(title)
                        .description(description)
                        .fileName(fileName)
                        .fileType(FilenameUtils.getExtension(file.getOriginalFilename()))
                        .fileSize((int)file.getSize())
                        .fileUrl(keyToUrl(fileKey))
                        .fileKey(fileKey)
                        .build()
        );
    }

    public Material createConversationMaterial(Conversation conversation, MultipartFile file, String title, String description, String fileName){
        String fileKey = uploadFile(file);

        return materialRepository.save(
                Material.builder()
                        .conversation(conversation)
                        .title(title)
                        .description(description)
                        .fileName(fileName)
                        .fileType(FilenameUtils.getExtension(file.getOriginalFilename()))
                        .fileSize((int)file.getSize())
                        .fileUrl(keyToUrl(fileKey))
                        .fileKey(fileKey)
                        .build()
        );
    }

    public void deleteMaterial(Long id){
        Material material = findMaterialById(id);
        deleteFile(material.getFileKey());
        materialRepository.deleteById(id);
    }


    public Material findMaterialById(Long id){
        return materialRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Material not found"));
    }

    public Page<Material> findMaterialByClassroomId(Long classId, int page, int limit, String sortBy, String sortByOrder){
        if(!(
                sortBy.equals("title") ||
                sortBy.equals("modifiedAt") ||
                sortBy.equals("createdAt")
        )) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid sortBy. Allowed values: title, modifiedAt, createdAt"
            );
        }
        Sort sort = "asc".equalsIgnoreCase(sortByOrder)
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        page = Math.max(page, 0);
        limit = Math.max(limit, 1);

        Pageable pageable = PageRequest.of(page, limit, sort);
        return materialRepository.findByClassroomId(classId, pageable);
    }
}
