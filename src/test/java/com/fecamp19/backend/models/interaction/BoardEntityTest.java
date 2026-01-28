package com.fecamp19.backend.models.interaction;

import com.fecamp19.backend.enums.PROFILETYPE;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.models.classroom.Baan;
import com.fecamp19.backend.models.classroom.Classroom;
import com.fecamp19.backend.models.iam.Camper;
import com.fecamp19.backend.models.iam.User;
import jakarta.persistence.PersistenceException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import static org.assertj.core.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class BoardEntityTest {

    @Autowired
    TestEntityManager entityManager;

    Baan baan;
    Classroom classroom;
    User user;
    Camper camper;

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

        user = User.builder()
                .username("username")
                .password("password")
                .profileType(PROFILETYPE.CAMPER)
                .build();
        entityManager.persist(user);

        camper = Camper.builder()
                .user(user)
                .baan(baan)
                .name("camper name")
                .surname("camper surname")
                .nickname("camper nickname")
                .build();
        entityManager.persist(camper);
        entityManager.flush();
    }

    @Test
    void shouldPersistBoard(){
        Board board = Board.builder()
                .subject(SUBJECT.CHEMISTRY)
                .topic("topic 123")
                .description("description 123")
                .classroom(classroom)
                .resolved(false)
                .camper(camper)
                .build();
        entityManager.persistAndFlush(board);
        entityManager.clear();
        Board saved = entityManager.find(Board.class, board.getId());
        assertThat(saved).isNotNull();
        assertThat(saved.getId()).isEqualTo(board.getId());
        assertThat(saved.getCreatedAt()).isNotNull();
        assertThat(saved.getUpdatedAt()).isNotNull();
        assertThat(saved.getSubject()).isEqualByComparingTo(SUBJECT.CHEMISTRY);
        assertThat(saved.getTopic()).isEqualTo("topic 123");
        assertThat(saved.getDescription()).isEqualTo("description 123");
        assertThat(saved.getClassroom().getId()).isEqualTo(classroom.getId());
        assertThat(saved.isResolved()).isEqualTo(false);
        assertThat(saved.getCamper().getId()).isEqualTo(camper.getId());

        Board board2 = Board.builder()
                .subject(SUBJECT.TPAT3)
                .topic("topic 456")
                .classroom(classroom)
                .resolved(false)
                .build();
        entityManager.persistAndFlush(board2);
        entityManager.clear();
        Board saved2 = entityManager.find(Board.class, board2.getId());
        assertThat(saved2).isNotNull();
        assertThat(saved2.getId()).isEqualTo(board2.getId());
        assertThat(saved2.getCreatedAt()).isNotNull();
        assertThat(saved2.getUpdatedAt()).isNotNull();
        assertThat(saved2.getSubject()).isEqualByComparingTo(SUBJECT.TPAT3);
        assertThat(saved2.getTopic()).isEqualTo("topic 456");
        assertThat(saved2.getDescription()).isNull();
        assertThat(saved2.getClassroom().getId()).isEqualTo(classroom.getId());
        assertThat(saved2.isResolved()).isEqualTo(false);
        assertThat(saved2.getCamper()).isNull();

        entityManager.clear();
        Classroom savedClassroom = entityManager.find(Classroom.class, classroom.getId());
        assertThat(savedClassroom).isNotNull();
        assertThat(savedClassroom.getBoards()).hasSize(2);
    }

    @Test
    void shouldFailWhenRequiredIsNull(){
        assertThatThrownBy(() -> {
            entityManager.persistAndFlush(
                    Board.builder()
                            .topic("topic 456")
                            .description("description 456")
                            .classroom(classroom)
                            .resolved(false)
                            .camper(camper)
                            .build()
            );
        }).isInstanceOf(PersistenceException.class);
        assertThatThrownBy(() -> {
            entityManager.persistAndFlush(
                    Board.builder()
                            .subject(SUBJECT.CHEMISTRY)
                            .description("description 456")
                            .classroom(classroom)
                            .resolved(false)
                            .camper(camper)
                            .build()
            );
        }).isInstanceOf(PersistenceException.class);
        assertThatThrownBy(() -> {
            entityManager.persistAndFlush(
                    Board.builder()
                            .subject(SUBJECT.CHEMISTRY)
                            .topic("topic 456")
                            .description("description 456")
                            .resolved(false)
                            .camper(camper)
                            .build()
            );
        }).isInstanceOf(PersistenceException.class);
    }
}
