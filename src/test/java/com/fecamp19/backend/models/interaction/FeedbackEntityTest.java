package com.fecamp19.backend.models.interaction;

import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.models.classroom.Baan;
import com.fecamp19.backend.models.classroom.Classroom;
import jakarta.persistence.PersistenceException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class FeedbackEntityTest {

    @Autowired
    TestEntityManager entityManager;

    Baan baan;
    Classroom classroom;

    @BeforeEach
    void setUp(){
        baan = Baan.builder()
                .title("baan's title")
                .description("baan's description")
                .build();
        entityManager.persist(baan);

        classroom = Classroom.builder()
                .subject(SUBJECT.CHEMISTRY)
                .baan(baan)
                .build();
        entityManager.persist(classroom);
        entityManager.flush();
    }

    @Test
    void shouldPersistFeedback(){
        Feedback feedback = Feedback.builder()
                .classroom(classroom)
                .title("title 1")
                .description("description 1")
                .build();
        entityManager.persistAndFlush(feedback);
        entityManager.clear();
        Feedback saved = entityManager.find(Feedback.class, feedback.getId());
        assertThat(saved).isNotNull();
        assertThat(saved.getId()).isEqualTo(feedback.getId());
        assertThat(saved.getCreatedAt()).isNotNull();
        assertThat(saved.getUpdatedAt()).isNotNull();
        assertThat(saved.getClassroom().getId()).isEqualTo(classroom.getId());
        assertThat(saved.getTitle()).isEqualTo("title 1");
        assertThat(saved.getDescription()).isEqualTo("description 1");

        Feedback feedback2 = Feedback.builder()
                .title("title 2")
                .build();
        entityManager.persistAndFlush(feedback2);
        entityManager.clear();
        Feedback saved2 = entityManager.find(Feedback.class, feedback2.getId());
        assertThat(saved2).isNotNull();
        assertThat(saved2.getId()).isEqualTo(feedback2.getId());
        assertThat(saved2.getCreatedAt()).isNotNull();
        assertThat(saved2.getUpdatedAt()).isNotNull();
        assertThat(saved2.getClassroom()).isNull();
        assertThat(saved2.getTitle()).isEqualTo("title 2");
        assertThat(saved2.getDescription()).isNull();

        entityManager.clear();
        Classroom savedClassroom = entityManager.find(Classroom.class, classroom.getId());
        assertThat(savedClassroom).isNotNull();
        assertThat(savedClassroom.getFeedbacks()).hasSize(1);
    }

    @Test
    void shouldFailWhenRequiredIsNull(){
        assertThatThrownBy(() -> {
            entityManager.persistAndFlush(
                    Feedback.builder()
                            .classroom(classroom)
                            .description("description")
                            .build()
            );
        }).isInstanceOf(PersistenceException.class);
    }
}
