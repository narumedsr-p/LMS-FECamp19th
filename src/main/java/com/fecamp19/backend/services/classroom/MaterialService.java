package com.fecamp19.backend.services.classroom;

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

    public Page<Material> findMaterialByClassId(Long classId, int page, int limit, String sortBy, String sortDirection){
        Sort sort = sortDirection.equalsIgnoreCase(Sort.Direction.ASC.name()) ?
                Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, limit, sort);
        return materialRepository.findByClassroomId(classId, pageable);
    }

    public List<Material> createMaterial(SUBJECT subject, MultipartFile file, List<Long> baanIds){
        // 1 file, multiple materials
        return new ArrayList<>();
    }

    public void deleteMaterial(Long id){
        return;
    }
}
