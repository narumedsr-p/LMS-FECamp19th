package com.fecamp19.backend.repositories.classroom;

import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.models.classroom.Announcement;
import com.fecamp19.backend.repositories.classroom.projections.AnnouncementDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AnnouncementRepository extends JpaRepository<Announcement, Long> {
    @Query("""
        SELECT a AS Announcement, c.subject AS subject, b.title AS baan
        FROM Announcement a
        JOIN a.classroom c
        JOIN c.baan b
        WHERE (:baan IS NULL OR b.title = :baan)
        AND (:subject IS NULL OR c.subject = :subject)
    """)
    Page<AnnouncementDto> findByBaanAndSubject(@Param("baan") String baanTitle, @Param("subject")SUBJECT subject, Pageable pageable);
}
