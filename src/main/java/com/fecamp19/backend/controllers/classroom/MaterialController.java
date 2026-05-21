package com.fecamp19.backend.controllers.classroom;

import com.fecamp19.backend.dtos.classroom.ClassroomDTOMapper;
import com.fecamp19.backend.dtos.classroom.request.ConfirmMaterialUploadRequestDTO;
import com.fecamp19.backend.dtos.classroom.request.CreateMaterialRequestDTO;
import com.fecamp19.backend.dtos.classroom.request.PresignedUrlRequestDTO;
import com.fecamp19.backend.dtos.ApiResponse;
import com.fecamp19.backend.dtos.classroom.response.MaterialResponseDTO;
import com.fecamp19.backend.dtos.classroom.response.PresignedUrlResponseDTO;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.models.classroom.Material;
import com.fecamp19.backend.services.classroom.MaterialService;
import com.fecamp19.backend.services.storage.S3PresignedUrlResponse;

import java.util.List;
import java.util.Map;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("api/v1")
public class MaterialController {
    @Autowired
    private MaterialService materialService;

    // 2.8. Get all Material in specific Classroom
    // GET /api/v1/classrooms/:classId/materials
    @GetMapping("classrooms/{classId}/materials")
    public ResponseEntity<ApiResponse<List<MaterialResponseDTO>>> getMaterials(
        @PathVariable Long classId,
        @RequestParam(defaultValue = "1") int page,
        @RequestParam(defaultValue = "10") int limit,
        @RequestParam(defaultValue = "createdAt") String sortBy,
        @RequestParam(defaultValue = "desc") String sortByOrder
    ) {
        Page<Material> materialPage = materialService.findMaterialByClassroomId(classId, page - 1, limit, sortBy, sortByOrder);
        return ResponseEntity.ok(ApiResponse.<List<MaterialResponseDTO>>builder()
            .status("success")
            .data(ClassroomDTOMapper.toMaterialResponseList(materialPage.getContent()))
            .meta(Map.of(
                "totalItems", materialPage.getTotalElements(),
                "currentPage", materialPage.getNumber() + 1
            ))
            .build()
        );
    }

    // 2.9. Create material for specific subject
    // POST /api/v1/subjects/:SUBJECT/materials
    // @PreAuthorize("hasAnyAuthority('CREATE_MATERIAL', 'FULL_ACCESS')")
    @PostMapping(value = "/subjects/{subject}/materials", consumes = {"multipart/form-data"})
    public ResponseEntity<ApiResponse<List<MaterialResponseDTO>>> createMaterial(
        @PathVariable SUBJECT subject,
        @RequestPart("file") MultipartFile file,
        @RequestPart("data") CreateMaterialRequestDTO request
    ) {
        List<Material> data = materialService.createClassroomMaterial(subject, file, request.baanIds(), request.title(), request.description(), request.fileName());
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>("success", ClassroomDTOMapper.toMaterialResponseList(data)));
    }
    
    // 2.9a. Get presigned S3 URL for direct browser upload
    // POST /api/v1/subjects/:SUBJECT/materials/presigned-url
    @PostMapping("/subjects/{subject}/materials/presigned-url")
    public ResponseEntity<ApiResponse<PresignedUrlResponseDTO>> getPresignedUrl(
            @PathVariable SUBJECT subject,
            @RequestBody @Valid PresignedUrlRequestDTO request
    ) {
        S3PresignedUrlResponse response = materialService.generatePresignedUrl(request.fileName(), request.contentType());
        return ResponseEntity.ok(new ApiResponse<>("success", new PresignedUrlResponseDTO(
                response.uploadUrl(), response.fileKey(), response.fileUrl()
        )));
    }

    // 2.9b. Confirm upload and save material record after direct S3 upload
    // POST /api/v1/subjects/:SUBJECT/materials/confirm
    @PostMapping("/subjects/{subject}/materials/confirm")
    public ResponseEntity<ApiResponse<List<MaterialResponseDTO>>> confirmMaterialUpload(
            @PathVariable SUBJECT subject,
            @RequestBody @Valid ConfirmMaterialUploadRequestDTO request
    ) {
        List<Material> data = materialService.confirmClassroomMaterialUpload(
                subject,
                request.fileKey(),
                request.fileUrl(),
                request.fileName(),
                request.fileType(),
                request.fileSize(),
                request.title(),
                request.description(),
                request.baanIds()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(
                new ApiResponse<>("success", ClassroomDTOMapper.toMaterialResponseList(data))
        );
    }

    // 2.10. Delete material
    // DELETE /api/v1/materials/:materialId
    @PreAuthorize("hasAnyAuthority('DELETE_MATERIAL', 'FULL_ACCESS')")
    @DeleteMapping("materials/{materialId}")
    public ResponseEntity<Void> deleteMaterial(
        @PathVariable Long materialId
    ) {
        materialService.deleteMaterial(materialId);
        return ResponseEntity.noContent().build(); // 204 Content
    }
}
