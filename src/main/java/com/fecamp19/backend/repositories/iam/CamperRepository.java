package com.fecamp19.backend.repositories.iam;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.fecamp19.backend.models.iam.Camper;

@Repository
public interface CamperRepository extends JpaRepository<Camper, Long> {
    boolean existsByIdLine(String idLine);

    @Query("""
            SELECT c
            FROM Camper c
            WHERE
              (:searchString IS NULL OR :searchString = '' OR
                LOWER(CONCAT(CONCAT(COALESCE(c.nickname,''), ' '), CONCAT(CONCAT(COALESCE(c.name,''), ' '), COALESCE(c.surname,''))))
                  LIKE LOWER(CONCAT('%', :searchString, '%'))
              )
            """)
    Page<Camper> findCampersBySearchString(
            @Param("searchString") String searchString,
            Pageable pageable
    );

    @Query("""
            SELECT c
            FROM Camper c
            WHERE
              c.baan.id = :baanId
              AND (
                :searchString IS NULL OR :searchString = '' OR
                LOWER(CONCAT(CONCAT(COALESCE(c.nickname,''), ' '), CONCAT(CONCAT(COALESCE(c.name,''), ' '), COALESCE(c.surname,''))))
                  LIKE LOWER(CONCAT('%', :searchString, '%'))
              )
            """)
    Page<Camper> findCampersByBaanIdAndSearchString(
            @Param("baanId") Long baanId,
            @Param("searchString") String searchString,
            Pageable pageable
    );
}
