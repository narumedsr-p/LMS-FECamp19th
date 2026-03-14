package com.fecamp19.backend.repositories.iam;

import com.fecamp19.backend.models.examination.CamperAnswer;
import com.fecamp19.backend.models.iam.Camper;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CamperRepository extends JpaRepository<Camper, Long> {
    boolean existsByIdLine(String idLine);
}
