package com.fecamp19.backend.repositories.interaction;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fecamp19.backend.models.interaction.RemarkVisitTime;
import com.fecamp19.backend.models.interaction.RemarkVisitTimePK;

@Repository
public interface RemarkVisitTimeRepository extends JpaRepository<RemarkVisitTime, RemarkVisitTimePK> {
    
}
