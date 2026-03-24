package com.fecamp19.backend.repositories.iam;

import com.fecamp19.backend.models.iam.Staff;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface StaffRepository extends JpaRepository<Staff, Long> {
    boolean existsByIdLine(String idLine);

    @Query("""
            SELECT s
            FROM Staff s
            WHERE
              (:searchString IS NULL OR :searchString = '' OR
                LOWER(CONCAT(CONCAT(COALESCE(s.nickname,''), ' '), CONCAT(CONCAT(COALESCE(s.name,''), ' '), COALESCE(s.surname,''))))
                  LIKE LOWER(CONCAT('%', :searchString, '%'))
              )
            """)
    Page<Staff> findStaffsBySearchString(
            @Param("searchString") String searchString,
            Pageable pageable
    );

    @Query("""
            SELECT s
            FROM Staff s
            WHERE
              s.baan.id = :baanId
              AND (
                :searchString IS NULL OR :searchString = '' OR
                LOWER(CONCAT(CONCAT(COALESCE(s.nickname,''), ' '), CONCAT(CONCAT(COALESCE(s.name,''), ' '), COALESCE(s.surname,''))))
                  LIKE LOWER(CONCAT('%', :searchString, '%'))
              )
            """)
    Page<Staff> findStaffsByBaanIdAndSearchString(
            @Param("baanId") Long baanId,
            @Param("searchString") String searchString,
            Pageable pageable
    );
}
