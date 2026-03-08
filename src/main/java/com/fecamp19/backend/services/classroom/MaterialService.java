package com.fecamp19.backend.services.classroom;

import com.fecamp19.backend.dtos.response.classroom.MaterialResponse;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.models.classroom.Material;
import com.fecamp19.backend.repositories.classroom.MaterialRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

@Service
public class MaterialService {
    @Autowired
    private MaterialRepository materialRepository;

    public Page<MaterialResponse> findMaterialByClassId(Long classId, int page, int limit, String sortBy, String sortDirection){
        Sort sort = sortDirection.equalsIgnoreCase(Sort.Direction.ASC.name()) ?
                Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, limit, sort);
        return materialRepository.findByClassroomId(classId, pageable).map(this::mapToResponse);
    }

    public List<MaterialResponse> createMaterial(SUBJECT subject, MultipartFile file, List<Long> baanIds){
        // 1 file, multiple materials
        return new ArrayList<>();
    }

    public void deleteMaterial(Long id){
        return;
    }

    private MaterialResponse mapToResponse(Material m) {
        return MaterialResponse.builder()
                .materialId(m.getId())
                .classId(m.getClassroom().getId())
                .title(m.getTitle())
                .description(m.getDescription())
                .fileName(m.getFileName())
                .fileType(m.getFileType())
                .fileSize(m.getFileSize())
                .fileUrl(m.getFileUrl())
                .createdAt(m.getCreatedAt())
                .updatedAt(m.getUpdatedAt())
                .build();
    }
}
