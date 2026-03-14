package com.fecamp19.backend.repositories.classroom;

import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.models.classroom.Classroom;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClassroomRepository extends JpaRepository<Classroom, Long> {
    Optional<Classroom> findByBaanIdAndSubject(Long baanId, SUBJECT subject);

    List<Classroom> findByBaanId(Long baanId, Sort sort);
}
