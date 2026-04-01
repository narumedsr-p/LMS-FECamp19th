package com.fecamp19.backend.repositories.examination;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.fecamp19.backend.enums.QType;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.TESTTYPE;
import com.fecamp19.backend.models.examination.ExamSolution;

@Repository
public interface ExamSolutionRepository extends JpaRepository<ExamSolution, Long> {
     List<ExamSolution> findByTestTypeAndSubject(TESTTYPE testType, SUBJECT subject);
     List<ExamSolution> findByTestType(TESTTYPE testType);
     List<ExamSolution> findBySubject(SUBJECT subject);

        @Query("SELECT COUNT(e) > 0 FROM ExamSolution e WHERE e.testType = :testType AND e.subject = :subject AND e.qType = :qType AND e.questionNumber = :questionNumber")
    boolean existsByTestTypeAndSubjectAndQTypeAndQuestionNumber(
        @Param("testType") TESTTYPE testType,
        @Param("subject") SUBJECT subject,
        @Param("qType") QType qType,
        @Param("questionNumber") Integer questionNumber
    );
}
