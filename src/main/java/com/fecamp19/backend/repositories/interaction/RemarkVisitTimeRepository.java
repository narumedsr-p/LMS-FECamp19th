package com.fecamp19.backend.repositories.interaction;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.fecamp19.backend.models.interaction.RemarkVisitTime;
import com.fecamp19.backend.models.interaction.RemarkVisitTimePK;

@Repository
public interface RemarkVisitTimeRepository extends JpaRepository<RemarkVisitTime, RemarkVisitTimePK> {
    @Query("SELECT r FROM RemarkVisitTime r WHERE r.id.camperId = :camperId AND r.id.staffId = :staffId")
    RemarkVisitTime findByCamperIdAndStaffId(@Param("camperId") Long camperId, @Param("staffId") Long staffId);
}
