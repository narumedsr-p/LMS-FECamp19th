package com.fecamp19.backend.repositories.examination;

import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.TESTTYPE;
import com.fecamp19.backend.models.examination.ExamStatistics;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ExamStatisticsRepository extends JpaRepository<ExamStatistics, Long> {
    Optional<ExamStatistics> findByTestTypeAndSubject(TESTTYPE testType, SUBJECT subject);
}
