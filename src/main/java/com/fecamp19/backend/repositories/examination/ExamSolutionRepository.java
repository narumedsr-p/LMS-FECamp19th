package com.fecamp19.backend.repositories.examination;

import com.fecamp19.backend.models.examination.ExamSolution;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExamSolutionRepository extends JpaRepository<ExamSolution, Long> {
}
