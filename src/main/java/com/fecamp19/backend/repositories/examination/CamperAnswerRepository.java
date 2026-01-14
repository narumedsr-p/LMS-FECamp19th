package com.fecamp19.backend.repositories.examination;

import com.fecamp19.backend.models.examination.CamperAnswer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CamperAnswerRepository extends JpaRepository<CamperAnswer, Long> {
}
