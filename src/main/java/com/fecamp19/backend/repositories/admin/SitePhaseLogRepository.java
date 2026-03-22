package com.fecamp19.backend.repositories.admin;

import com.fecamp19.backend.models.admin.SitePhaseLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SitePhaseLogRepository extends JpaRepository<SitePhaseLog, Long> {
}
