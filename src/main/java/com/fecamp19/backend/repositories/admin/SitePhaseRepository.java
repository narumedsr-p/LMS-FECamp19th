package com.fecamp19.backend.repositories.admin;

import com.fecamp19.backend.models.admin.SitePhase;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SitePhaseRepository extends JpaRepository<SitePhase, Long> {
    Optional<SitePhase> findByIsActiveTrue();
    Optional<SitePhase> findByPhaseName(String phase_name);
}
