package com.fecamp19.backend.repositories.iam;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fecamp19.backend.models.iam.Camper;

@Repository
public interface CamperRepository extends JpaRepository<Camper, Long> {
    boolean existsByIdLine(String idLine);
}
