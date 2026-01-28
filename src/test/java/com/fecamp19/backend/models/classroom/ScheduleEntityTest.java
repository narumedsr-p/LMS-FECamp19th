package com.fecamp19.backend.models.classroom;

import com.fecamp19.backend.enums.SUBJECT;
import jakarta.persistence.PersistenceException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class ScheduleEntityTest {

    @Autowired
    TestEntityManager entityManager;

    Baan baan;
    Classroom classroom;

    final LocalDateTime startTime = LocalDateTime.of(1234,5,6,7,8,9);
    final LocalDateTime endTime = LocalDateTime.of(1234,9,8,7,6,5);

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
    void shouldPersistMaterial(){
        Schedule schedule = Schedule.builder()
                .classroom(classroom)
                .startTime(startTime)
                .endTime(endTime)
                .build();
        entityManager.persistAndFlush(schedule);
        entityManager.clear();
        Schedule saved = entityManager.find(Schedule.class, schedule.getId());
        assertThat(saved).isNotNull();
        assertThat(saved.getCreatedAt()).isNotNull();
        assertThat(saved.getUpdatedAt()).isNotNull();
        assertThat(saved.getClassroom().getId()).isEqualTo(classroom.getId());
        assertThat(saved.getStartTime()).isEqualTo(startTime);
        assertThat(saved.getEndTime()).isEqualTo(endTime);

        Classroom savedClassroom = entityManager.find(Classroom.class, classroom.getId());
        assertThat(savedClassroom).isNotNull();
        assertThat(savedClassroom.getSchedules()).hasSize(1);
        assertThat(savedClassroom.getSchedules().getFirst().getStartTime()).isEqualTo(startTime);
        assertThat(savedClassroom.getSchedules().getFirst().getEndTime()).isEqualTo(endTime);
    }

    @Test
    void shouldFailWhenRequiredIsNull(){
        assertThatThrownBy(() -> entityManager.persistAndFlush(
                Schedule.builder()
                        .startTime(startTime)
                        .endTime(endTime)
                        .build()
        )).isInstanceOf(PersistenceException.class);
        assertThatThrownBy(() -> entityManager.persistAndFlush(
                Schedule.builder()
                        .classroom(classroom)
                        .endTime(endTime)
                        .build()
        )).isInstanceOf(PersistenceException.class);
        assertThatThrownBy(() -> entityManager.persistAndFlush(
                Schedule.builder()
                        .classroom(classroom)
                        .startTime(startTime)
                        .build()
        )).isInstanceOf(PersistenceException.class);
    }
}