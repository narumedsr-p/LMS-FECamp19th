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
public class AnnouncementEntityTest {

    @Autowired
    TestEntityManager entityManager;

    Baan baan;
    Classroom classroom;

    @BeforeEach
    void setUp(){
        baan = Baan.builder()
                .title("baan title")
                .description("baan description")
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
    void shouldPersistAnnouncement(){
        Announcement announcement = Announcement.builder()
                .classroom(classroom)
                .title("announcement title")
                .description("announcement description")
                .build();
        entityManager.persistAndFlush(announcement);
        entityManager.clear();
        Announcement saved = entityManager.find(Announcement.class, announcement.getId());
        assertThat(saved).isNotNull();
        assertThat(saved.getId()).isEqualTo(announcement.getId());
        assertThat(saved.getCreatedAt()).isNotNull();
        assertThat(saved.getUpdatedAt()).isNotNull();
        assertThat(saved.getClassroom().getId()).isEqualTo(classroom.getId());
        assertThat(saved.getTitle()).isEqualTo(announcement.getTitle());
        assertThat(saved.getDescription()).isEqualTo(announcement.getDescription());

        Announcement announcement2 = Announcement.builder()
                .classroom(classroom)
                .title("announcement2 title")
                .build();
        entityManager.persistAndFlush(announcement2);
        entityManager.clear();
        Announcement saved2 = entityManager.find(Announcement.class, announcement2.getId());
        assertThat(saved2).isNotNull();
        assertThat(saved2.getId()).isEqualTo(announcement2.getId());
        assertThat(saved2.getCreatedAt()).isNotNull();
        assertThat(saved2.getUpdatedAt()).isNotNull();
        assertThat(saved2.getClassroom().getId()).isEqualTo(classroom.getId());
        assertThat(saved2.getTitle()).isEqualTo(announcement2.getTitle());
        assertThat(saved2.getDescription()).isNull();

        Classroom savedClassroom = entityManager.find(Classroom.class, classroom.getId());
        assertThat(savedClassroom).isNotNull();
        assertThat(savedClassroom.getAnnouncements()).hasSize(2);
    }

    @Test
    void shouldFailWhenRequiredIsNull(){
        assertThatThrownBy(() -> entityManager.persistAndFlush(
                Announcement.builder()
                        .title("announcement title")
                        .description("announcement description")
                        .build()
        )).isInstanceOf(PersistenceException.class);
        assertThatThrownBy(() -> entityManager.persistAndFlush(
                Announcement.builder()
                        .classroom(classroom)
                        .description("announcement description")
                        .build()
        )).isInstanceOf(PersistenceException.class);
    }
}