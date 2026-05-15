package com.fecamp19.backend.repositories.iam;

import java.time.LocalDateTime;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.fecamp19.backend.models.iam.Camper;
import com.fecamp19.backend.models.iam.CamperWithRemarkCount;
import java.util.Optional;

@Repository
public interface CamperRepository extends JpaRepository<Camper, Long> {
    boolean existsByIdLine(String idLine);
    boolean existsByLineUserId(String lineUserId);
    Optional<Camper> findByNameAndSurname(String name, String surname);

    @Query(
            value = """
                    SELECT c AS camper,
                        (SELECT COUNT(r) FROM Remark r WHERE r.camper.id = c.id) AS totalRemarks,
                        (SELECT COUNT(r) FROM Remark r WHERE r.camper.id = c.id AND r.staff.id <> :staffId
                            AND r.createdAt > COALESCE(
                                (SELECT rvt.visitAt FROM RemarkVisitTime rvt
                                 WHERE rvt.id.camperId = c.id AND rvt.id.staffId = :staffId),
                                :neverVisitedAt
                            )
                            AND r.createdAt > :recentThreshold) AS unreadRemarks
                    FROM Camper c
                    WHERE
                      (:searchString IS NULL OR :searchString = '' OR
                        LOWER(CONCAT(CONCAT(COALESCE(c.nickname,''), ' '), CONCAT(CONCAT(COALESCE(c.name,''), ' '), COALESCE(c.surname,''))))
                          LIKE LOWER(CONCAT('%', :searchString, '%'))
                      )
                    """,
            countQuery = """
                    SELECT COUNT(c) FROM Camper c
                    WHERE
                      (:searchString IS NULL OR :searchString = '' OR
                        LOWER(CONCAT(CONCAT(COALESCE(c.nickname,''), ' '), CONCAT(CONCAT(COALESCE(c.name,''), ' '), COALESCE(c.surname,''))))
                          LIKE LOWER(CONCAT('%', :searchString, '%'))
                      )
                    """)
    Page<CamperWithRemarkCount> findCampersBySearchString(
            @Param("searchString") String searchString,
            @Param("staffId") Long staffId,
            @Param("recentThreshold") LocalDateTime recentThreshold,
            @Param("neverVisitedAt") LocalDateTime neverVisitedAt,
            Pageable pageable
    );

    @Query(
            value = """
                    SELECT c AS camper,
                        (SELECT COUNT(r) FROM Remark r WHERE r.camper.id = c.id) AS totalRemarks,
                        (SELECT COUNT(r) FROM Remark r WHERE r.camper.id = c.id AND r.staff.id <> :staffId
                            AND r.createdAt > COALESCE(
                                (SELECT rvt.visitAt FROM RemarkVisitTime rvt
                                 WHERE rvt.id.camperId = c.id AND rvt.id.staffId = :staffId),
                                :neverVisitedAt
                            )
                            AND r.createdAt > :recentThreshold) AS unreadRemarks
                    FROM Camper c
                    WHERE
                      c.baan.id = :baanId
                      AND (
                        :searchString IS NULL OR :searchString = '' OR
                        LOWER(CONCAT(CONCAT(COALESCE(c.nickname,''), ' '), CONCAT(CONCAT(COALESCE(c.name,''), ' '), COALESCE(c.surname,''))))
                          LIKE LOWER(CONCAT('%', :searchString, '%'))
                      )
                    """,
            countQuery = """
                    SELECT COUNT(c) FROM Camper c
                    WHERE
                      c.baan.id = :baanId
                      AND (
                        :searchString IS NULL OR :searchString = '' OR
                        LOWER(CONCAT(CONCAT(COALESCE(c.nickname,''), ' '), CONCAT(CONCAT(COALESCE(c.name,''), ' '), COALESCE(c.surname,''))))
                          LIKE LOWER(CONCAT('%', :searchString, '%'))
                      )
                    """)
    Page<CamperWithRemarkCount> findCampersByBaanIdAndSearchString(
            @Param("baanId") Long baanId,
            @Param("searchString") String searchString,
            @Param("staffId") Long staffId,
            @Param("recentThreshold") LocalDateTime recentThreshold,
            @Param("neverVisitedAt") LocalDateTime neverVisitedAt,
            Pageable pageable
    );
}
