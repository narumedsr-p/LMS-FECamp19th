package com.fecamp19.backend.models.examination;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import com.fecamp19.backend.enums.QType;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.TESTTYPE;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class ExamSolutionTest {
    
    @Autowired
    TestEntityManager entityManager;

    @Test
    void shouldPersistExamSolution() {
        ExamSolution solution = ExamSolution.builder()
                .testtype(TESTTYPE.PRETEST)
                .subject(SUBJECT.CHEMISTRY)
                .qtype(QType.SAQ)
                .question_number(1)
                .exams("What is the chemical formula of water?")
                .solutions("H2O")
                .build();
        
        entityManager.persistAndFlush(solution);
        entityManager.clear();

        ExamSolution saved = entityManager.find(ExamSolution.class, solution.getId());

        assertThat(saved).isNotNull();
        assertThat(saved.getTesttype()).isEqualTo(TESTTYPE.PRETEST);
        assertThat(saved.getSubject()).isEqualTo(SUBJECT.CHEMISTRY);
        assertThat(saved.getQtype()).isEqualTo(QType.SAQ);
        assertThat(saved.getQuestion_number()).isEqualTo(1);
        assertThat(saved.getSolutions()).isEqualTo("H2O");
    }

}
