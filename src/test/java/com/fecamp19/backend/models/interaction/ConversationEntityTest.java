package com.fecamp19.backend.models.interaction;

import com.fecamp19.backend.enums.PROFILETYPE;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.models.classroom.Baan;
import com.fecamp19.backend.models.classroom.Classroom;
import com.fecamp19.backend.models.iam.User;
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
public class ConversationEntityTest {

    @Autowired
    TestEntityManager entityManager;

    Baan baan;
    Classroom classroom;
    User user;
    Board board;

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

        board = Board.builder()
                .subject(SUBJECT.CHEMISTRY)
                .topic("topic 123")
                .classroom(classroom)
                .resolved(false)
                .build();
        entityManager.persist(board);
        entityManager.flush();
    }

    @Test
    void shouldPersistConversation(){
        Conversation conversation = Conversation.builder()
                .board(board)
                .user(user)
                .message("message")
                .build();
        entityManager.persistAndFlush(conversation);
        entityManager.clear();
        Conversation saved = entityManager.find(Conversation.class, conversation.getId());
        assertThat(saved).isNotNull();
        assertThat(saved.getId()).isEqualTo(conversation.getId());
        assertThat(saved.getCreatedAt()).isNotNull();
        assertThat(saved.getUpdatedAt()).isNotNull();
        assertThat(saved.getBoard().getId()).isEqualTo(board.getId());
        assertThat(saved.getUser().getId()).isEqualTo(user.getId());
        assertThat(saved.getMessage()).isEqualTo("message");

        Conversation conversation2 = Conversation.builder()
                .board(board)
                .message("message")
                .build();
        entityManager.persistAndFlush(conversation2);
        entityManager.clear();
        Conversation saved2 = entityManager.find(Conversation.class, conversation2.getId());
        assertThat(saved2).isNotNull();
        assertThat(saved2.getId()).isEqualTo(conversation2.getId());
        assertThat(saved2.getCreatedAt()).isNotNull();
        assertThat(saved2.getUpdatedAt()).isNotNull();
        assertThat(saved2.getBoard().getId()).isEqualTo(board.getId());
        assertThat(saved2.getUser()).isNull();
        assertThat(saved2.getMessage()).isEqualTo("message");

        entityManager.clear();
        Board savedBoard = entityManager.find(Board.class, board.getId());
        assertThat(savedBoard).isNotNull();
        assertThat(savedBoard.getConversations()).hasSize(2);
    }

    @Test
    void shouldFailWhenRequiredIsNull(){
        assertThatThrownBy(() -> {
            entityManager.persistAndFlush(
                    Conversation.builder()
                            .user(user)
                            .message("message")
                            .build()
            );
        }).isInstanceOf(PersistenceException.class);
        assertThatThrownBy(() -> {
            entityManager.persistAndFlush(
                    Conversation.builder()
                            .board(board)
                            .user(user)
                            .build()
            );
        }).isInstanceOf(PersistenceException.class);
    }
}
