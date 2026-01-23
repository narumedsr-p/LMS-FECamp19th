package com.fecamp19.backend.repositories.interaction;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fecamp19.backend.models.interaction.RemarkHistory;

@Repository
public interface RemarkHistoryRepository extends JpaRepository<RemarkHistory, Long> {
    
}
