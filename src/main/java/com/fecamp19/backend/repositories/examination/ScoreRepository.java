package com.fecamp19.backend.repositories.examination;

import com.fecamp19.backend.models.examination.Score;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ScoreRepository extends JpaRepository<Score, Long> {
}
