package com.fecamp19.backend.repositories.iam;

import com.fecamp19.backend.enums.ROLE;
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
    boolean existsByLineUserId(String lineUserId);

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
              s.baan IS NOT NULL AND s.baan.id IN :baanIds
              AND (
                :searchString IS NULL OR :searchString = '' OR
                  LOWER(CONCAT(CONCAT(COALESCE(s.nickname,''), ' '), CONCAT(CONCAT(COALESCE(s.name,''), ' '), COALESCE(s.surname,''))))
                    LIKE LOWER(CONCAT('%', :searchString, '%'))
              )
            """)
    Page<Staff> findStaffsByBaanIdsAndSearchString(
            @Param("baanIds") java.util.List<Long> baanIds,
            @Param("searchString") String searchString,
            Pageable pageable
    );

    @Query("""
            SELECT s
            FROM Staff s
            WHERE
              EXISTS (
                SELECT 1
                FROM UserRole ur
                WHERE ur.user = s.user
                  AND ur.role.roleName IN :roleNames
              )
              AND (
                :searchString IS NULL OR :searchString = '' OR
                  LOWER(CONCAT(CONCAT(COALESCE(s.nickname,''), ' '), CONCAT(CONCAT(COALESCE(s.name,''), ' '), COALESCE(s.surname,''))))
                    LIKE LOWER(CONCAT('%', :searchString, '%'))
              )
            """)
    Page<Staff> findStaffsByRoleNamesAndSearchString(
            @Param("roleNames") java.util.List<ROLE> roleNames,
            @Param("searchString") String searchString,
            Pageable pageable
    );

    @Query("""
            SELECT s
            FROM Staff s
            WHERE
              s.baan IS NOT NULL AND s.baan.id IN :baanIds
              AND EXISTS (
                SELECT 1
                FROM UserRole ur
                WHERE ur.user = s.user
                  AND ur.role.roleName IN :roleNames
              )
              AND (
                :searchString IS NULL OR :searchString = '' OR
                  LOWER(CONCAT(CONCAT(COALESCE(s.nickname,''), ' '), CONCAT(CONCAT(COALESCE(s.name,''), ' '), COALESCE(s.surname,''))))
                    LIKE LOWER(CONCAT('%', :searchString, '%'))
              )
            """)
    Page<Staff> findStaffsByBaanIdsAndRoleNamesAndSearchString(
            @Param("baanIds") java.util.List<Long> baanIds,
            @Param("roleNames") java.util.List<ROLE> roleNames,
            @Param("searchString") String searchString,
            Pageable pageable
    );
}
