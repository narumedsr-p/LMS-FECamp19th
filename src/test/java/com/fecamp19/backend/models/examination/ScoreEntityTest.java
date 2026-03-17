package com.fecamp19.backend.models.examination;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.TESTTYPE;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class ScoreEntityTest {
    
    @Autowired
    TestEntityManager entityManager;

    @Test
    void shouldPersistScoreWithCamper() {
        Score score = Score.builder()
                .testType(TESTTYPE.PRETEST)
                .subject(SUBJECT.CHEMISTRY)
                .gradedAt(LocalDateTime.now())
                .score(85.5f)
                .build();

        entityManager.persistAndFlush(score);
        entityManager.clear();

        Score saved = entityManager.find(Score.class, score.getId());

        assertThat(saved).isNotNull();
        assertThat(saved.getId()).isEqualTo(score.getId());
        assertThat(saved.getTestType()).isEqualTo(TESTTYPE.PRETEST);
        assertThat(saved.getSubject()).isEqualTo(SUBJECT.CHEMISTRY);
        assertThat(saved.getScore()).isEqualTo(85.5f);
        assertThat(saved.getGradedAt()).isNotNull();
        assertThat(saved.getCreatedAt()).isNotNull();
        assertThat(saved.getUpdatedAt()).isNotNull();
    }

    @Test
    void shouldAllowNullCamper() {
        Score score = Score.builder()
                .score(50f)
                .build();
        
        entityManager.persistAndFlush(score);
        Score saved = entityManager.find(Score.class, score.getId());
        assertThat(saved.getCamper()).isNull();
    }

}
