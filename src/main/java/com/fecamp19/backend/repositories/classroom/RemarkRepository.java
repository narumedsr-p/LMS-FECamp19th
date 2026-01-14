package com.fecamp19.backend.repositories.classroom;

import com.fecamp19.backend.models.classroom.Remark;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RemarkRepository extends JpaRepository<Remark, Long> {
}
