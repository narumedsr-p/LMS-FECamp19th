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
public class CamperAnswerEntityTest {
    
    @Autowired
    TestEntityManager entityManager;

    @Test
    void shouldPersistCamperAnswer() {
        CamperAnswer answer = CamperAnswer.builder()
                .answers("H2O")
                .testtype(TESTTYPE.PRETEST)
                .subject(SUBJECT.CHEMISTRY)
                .qtype(QType.SAQ)
                .question_number(1)
                .build();

        entityManager.persistAndFlush(answer);
        entityManager.clear();

        CamperAnswer saved = entityManager.find(CamperAnswer.class, answer.getId());

        assertThat(saved).isNotNull();
        assertThat(saved.getAnswers()).isEqualTo("H2O");
        assertThat(saved.getQuestion_number()).isEqualTo(1);
        assertThat(saved.getTesttype()).isEqualTo(TESTTYPE.PRETEST);
        assertThat(saved.getSubject()).isEqualTo(SUBJECT.CHEMISTRY);
        assertThat(saved.getQtype()).isEqualTo(QType.SAQ);
    }

    @Test
    void shouldAllowNullCamper() {
        CamperAnswer answer = CamperAnswer.builder()
                .answers("H2O")
                .build();

        entityManager.persistAndFlush(answer);
        CamperAnswer saved = entityManager.find(CamperAnswer.class, answer.getId());
        assertThat(saved.getCamper()).isNull();
    }

}
