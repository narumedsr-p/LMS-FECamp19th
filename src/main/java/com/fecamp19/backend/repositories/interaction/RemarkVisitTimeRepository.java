package com.fecamp19.backend.repositories.interaction;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.fecamp19.backend.models.interaction.RemarkVisitTime;
import com.fecamp19.backend.models.interaction.RemarkVisitTimePK;

import java.time.LocalDateTime;

@Repository
public interface RemarkVisitTimeRepository extends JpaRepository<RemarkVisitTime, RemarkVisitTimePK> {
    @Query("SELECT r FROM RemarkVisitTime r WHERE r.id.camperId = :camperId AND r.id.staffId = :staffId")
    RemarkVisitTime findByCamperIdAndStaffId(@Param("camperId") Long camperId, @Param("staffId") Long staffId);

    @Modifying
    @Query(
            value = """
            INSERT INTO remark_visit_time (staff_id, camper_id, visit_at, created_at)
            VALUES (:staffId, :camperId, :visitAt, :visitAt)
            ON CONFLICT (camper_id, staff_id)
            DO UPDATE SET visit_at = EXCLUDED.visit_at
            """,
            nativeQuery = true
    )
    void upsertVisitTime(
            @Param("staffId") Long staffId,
            @Param("camperId") Long camperId,
            @Param("visitAt") LocalDateTime visitAt
    );
}
