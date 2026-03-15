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
                .testType(TESTTYPE.PRETEST)
                .subject(SUBJECT.CHEMISTRY)
                .qType(QType.SAQ)
                .questionNumber(1)
                .build();

        entityManager.persistAndFlush(answer);
        entityManager.clear();

        CamperAnswer saved = entityManager.find(CamperAnswer.class, answer.getId());

        assertThat(saved).isNotNull();
        assertThat(saved.getAnswers()).isEqualTo("H2O");
        assertThat(saved.getQuestionNumber()).isEqualTo(1);
        assertThat(saved.getTestType()).isEqualTo(TESTTYPE.PRETEST);
        assertThat(saved.getSubject()).isEqualTo(SUBJECT.CHEMISTRY);
        assertThat(saved.getQType()).isEqualTo(QType.SAQ);
    }

    // @Test
    // void shouldAllowNullCamper() {
    //     CamperAnswer answer = CamperAnswer.builder()
    //             .answers("H2O")
    //             .build();

    //     entityManager.persistAndFlush(answer);
    //     CamperAnswer saved = entityManager.find(CamperAnswer.class, answer.getId());
    //     // assertThat(saved.getCamper()).isNull();
    // }

}
