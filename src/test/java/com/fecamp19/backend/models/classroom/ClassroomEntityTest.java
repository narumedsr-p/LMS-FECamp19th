package com.fecamp19.backend.models.classroom;

import com.fecamp19.backend.enums.SUBJECT;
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
public class ClassroomEntityTest {

    @Autowired
    TestEntityManager entityManager;

    Baan baan;

    @BeforeEach
    void setUp(){
        baan = Baan.builder()
                .title("baan title")
                .description("baan description")
                .build();
        entityManager.persist(baan);
        entityManager.flush();
    }

    @Test
    void shouldPersistClassroom(){
        Classroom classroom = Classroom.builder()
                .subject(SUBJECT.CHEMISTRY)
                .baan(baan)
                .build();
        entityManager.persistAndFlush(classroom);
        entityManager.clear();
        Classroom saved = entityManager.find(Classroom.class, classroom.getId());
        assertThat(saved).isNotNull();
        assertThat(saved.getId()).isEqualTo(classroom.getId());
        assertThat(saved.getCreatedAt()).isNotNull();
        assertThat(saved.getUpdatedAt()).isNotNull();
        assertThat(saved.getSubject()).isEqualTo(classroom.getSubject());
        assertThat(saved.getBaan().getId()).isEqualTo(baan.getId());

        Baan savedBaan = entityManager.find(Baan.class, baan.getId());
        assertThat(savedBaan).isNotNull();
        assertThat(savedBaan.getClassrooms()).hasSize(1);
    }

    @Test
    void shouldFailWhenRequiredIsNull(){
        assertThatThrownBy(() -> entityManager.persistAndFlush(
                Classroom.builder()
                        .baan(baan)
                        .build()
        )).isInstanceOf(PersistenceException.class);
        assertThatThrownBy(() -> entityManager.persistAndFlush(
                Classroom.builder()
                        .subject(SUBJECT.CHEMISTRY)
                        .build()
        )).isInstanceOf(PersistenceException.class);
    }
}