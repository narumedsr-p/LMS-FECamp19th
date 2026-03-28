package com.fecamp19.backend.repositories.classroom;

import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.models.classroom.Classroom;
import java.util.List;
import java.util.Optional;

import com.fecamp19.backend.models.classroom.SubjectClassroomDetail;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ClassroomRepository extends JpaRepository<Classroom, Long> {
    Optional<Classroom> findByBaanIdAndSubject(Long baanId, SUBJECT subject);

    List<Classroom> findByBaanId(Long baanId, Sort sort);

    @Query("""
        SELECT c.id AS classId, b.id AS baanId, b.title AS baanTitle
        FROM Classroom c
        JOIN c.baan b
        WHERE (c.subject = :subject)
    """)
    List<SubjectClassroomDetail> findBySubject(@Param("subject") SUBJECT subject);
}
