package com.fecamp19.backend.repositories.iam;

import com.fecamp19.backend.models.iam.Staff;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StaffRepository extends JpaRepository<Staff, Long> {
    boolean existsByIdLine(String idLine);
}
