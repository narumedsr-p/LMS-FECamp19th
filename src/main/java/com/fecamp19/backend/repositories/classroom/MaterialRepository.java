package com.fecamp19.backend.repositories.classroom;

import com.fecamp19.backend.models.classroom.Material;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MaterialRepository extends JpaRepository<Material, Long> {
    Page<Material> findByClassroomId(Long classId, Pageable pageable);
}
