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
public class MaterialEntityTest {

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
    void shouldPersistMaterial(){
        Material material = Material.builder()
                .classroom(classroom)
                .title("material title")
                .description("material description")
                .fileUrl("https://example.com/material-file")
                .build();
        entityManager.persistAndFlush(material);
        entityManager.clear();
        Material saved = entityManager.find(Material.class, material.getId());
        assertThat(saved).isNotNull();
        assertThat(saved.getId()).isEqualTo(material.getId());
        assertThat(saved.getCreatedAt()).isNotNull();
        assertThat(saved.getUpdatedAt()).isNotNull();
        assertThat(saved.getClassroom().getId()).isEqualTo(classroom.getId());
        assertThat(saved.getTitle()).isEqualTo(material.getTitle());
        assertThat(saved.getDescription()).isEqualTo(material.getDescription());
        assertThat(saved.getFileUrl()).isEqualTo(material.getFileUrl());

        Material material2 = Material.builder()
                .classroom(classroom)
                .title("material2 title")
                .build();
        entityManager.persistAndFlush(material2);
        entityManager.clear();
        Material saved2 = entityManager.find(Material.class, material2.getId());
        assertThat(saved2).isNotNull();
        assertThat(saved2.getId()).isEqualTo(material2.getId());
        assertThat(saved2.getCreatedAt()).isNotNull();
        assertThat(saved2.getUpdatedAt()).isNotNull();
        assertThat(saved2.getClassroom().getId()).isEqualTo(classroom.getId());
        assertThat(saved2.getTitle()).isEqualTo(material2.getTitle());
        assertThat(saved2.getDescription()).isNull();
        assertThat(saved2.getFileUrl()).isNull();

        Classroom savedClassroom = entityManager.find(Classroom.class, classroom.getId());
        assertThat(savedClassroom).isNotNull();
        assertThat(savedClassroom.getMaterials()).hasSize(2);
    }

    @Test
    void shouldFailWhenRequiredIsNull(){
        assertThatThrownBy(() -> entityManager.persistAndFlush(
                Material.builder()
                        .title("material title")
                        .description("material description")
                        .fileUrl("https://example.com/material-file")
                        .build()
        )).isInstanceOf(PersistenceException.class);
        assertThatThrownBy(() -> entityManager.persistAndFlush(
                Material.builder()
                        .classroom(classroom)
                        .description("material description")
                        .fileUrl("https://example.com/material-file")
                        .build()
        )).isInstanceOf(PersistenceException.class);
    }
}