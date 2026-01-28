package com.fecamp19.backend.models.classroom;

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
public class BaanEntityTest {

    @Autowired
    TestEntityManager entityManager;

    @Test
    void shouldPersistBaan(){
        Baan baan = Baan.builder()
                .title("baan title")
                .description("baan description")
                .build();
        entityManager.persistAndFlush(baan);
        entityManager.clear();
        Baan saved = entityManager.find(Baan.class, baan.getId());
        assertThat(saved).isNotNull();
        assertThat(saved.getId()).isEqualTo(baan.getId());
        assertThat(saved.getCreatedAt()).isNotNull();
        assertThat(saved.getUpdatedAt()).isNotNull();
        assertThat(saved.getTitle()).isEqualTo(baan.getTitle());
        assertThat(saved.getDescription()).isEqualTo(baan.getDescription());

        Baan baan2 = Baan.builder()
                .title("baan title")
                .build();
        entityManager.persistAndFlush(baan2);
        entityManager.clear();
        Baan saved2 = entityManager.find(Baan.class, baan2.getId());
        assertThat(saved2).isNotNull();
        assertThat(saved2.getId()).isEqualTo(baan2.getId());
        assertThat(saved2.getCreatedAt()).isNotNull();
        assertThat(saved2.getUpdatedAt()).isNotNull();
        assertThat(saved2.getTitle()).isEqualTo(baan2.getTitle());
        assertThat(saved2.getDescription()).isNull();
    }

    @Test
    void shouldFailWhenRequiredIsNull(){
        assertThatThrownBy(() -> entityManager.persistAndFlush(
                Baan.builder()
                        .description("baan description")
                        .build()
        )).isInstanceOf(PersistenceException.class);
    }
}