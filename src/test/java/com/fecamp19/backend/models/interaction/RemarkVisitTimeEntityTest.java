package com.fecamp19.backend.models.interaction;

import com.fecamp19.backend.enums.ENGINEERDEPARTMENT;
import com.fecamp19.backend.enums.PROFILETYPE;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.models.classroom.Baan;
import com.fecamp19.backend.models.classroom.Classroom;
import com.fecamp19.backend.models.iam.Camper;
import com.fecamp19.backend.models.iam.Staff;
import com.fecamp19.backend.models.iam.User;
import jakarta.persistence.PersistenceException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class RemarkVisitTimeEntityTest {

    @Autowired
    TestEntityManager entityManager;

    Baan baan;
    Classroom classroom;
    User userStaff,userCamper;
    Staff staff;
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

        userStaff = User.builder()
                .username("staffUsername")
                .password("staffPassword")
                .profileType(PROFILETYPE.STAFF)
                .build();
        entityManager.persist(userStaff);

        userCamper = User.builder()
                .username("camperUsername")
                .password("camperPassword")
                .profileType(PROFILETYPE.CAMPER)
                .build();
        entityManager.persist(userCamper);

        staff = Staff.builder()
                .user(userStaff)
                .baan(baan)
                .name("staff name")
                .surname("staff surname")
                .nickname("staff nickname")
                .engineerDepartment(ENGINEERDEPARTMENT.ADME)
                .build();
        entityManager.persist(staff);

        camper = Camper.builder()
                .user(userCamper)
                .baan(baan)
                .name("camper name")
                .surname("camper surname")
                .nickname("camper nickname")
                .build();
        entityManager.persist(camper);
        entityManager.flush();
    }

    @Test
    void shouldPersistRemarkVisitTime(){
        LocalDateTime visitAt = LocalDateTime.now().truncatedTo(ChronoUnit.MILLIS);
        RemarkVisitTime rvt = RemarkVisitTime.builder()
                .id(new RemarkVisitTimePK())
                .staff(staff)
                .camper(camper)
                .visitAt(visitAt)
                .build();
        entityManager.persistAndFlush(rvt);
        entityManager.clear();
        RemarkVisitTime saved = entityManager.find(RemarkVisitTime.class, rvt.getId());
        assertThat(saved).isNotNull();
        assertThat(saved.getId()).isEqualTo(rvt.getId());
        assertThat(saved.getCreatedAt()).isNotNull();
        assertThat(saved.getVisitAt()).isEqualTo(visitAt);

        entityManager.clear();
        Staff savedStaff = entityManager.find(Staff.class, staff.getId());
        assertThat(savedStaff).isNotNull();
        assertThat(savedStaff.getRemarkVisitTimes()).hasSize(1);

        Camper savedCamper = entityManager.find(Camper.class, camper.getId());
        assertThat(savedCamper).isNotNull();
        assertThat(savedCamper.getRemarkVisitTimes()).hasSize(1);

        assertThat(
                savedStaff.getRemarkVisitTimes().getFirst().getId().getStaffId()
        ).isEqualTo(staff.getId());
        assertThat(
                savedStaff.getRemarkVisitTimes().getFirst().getId().getCamperId()
        ).isEqualTo(camper.getId());
        assertThat(
                savedCamper.getRemarkVisitTimes().getFirst().getId().getStaffId()
        ).isEqualTo(staff.getId());
        assertThat(
                savedCamper.getRemarkVisitTimes().getFirst().getId().getCamperId()
        ).isEqualTo(camper.getId());
    }

    @Test
    void shouldFailWhenRequiredIsNull(){
        assertThatThrownBy(() -> {
            entityManager.persistAndFlush(
                    RemarkVisitTime.builder()
                            .camper(camper)
                            .visitAt(LocalDateTime.now())
                            .build()
            );
        }).isInstanceOf(PersistenceException.class);
        assertThatThrownBy(() -> {
            entityManager.persistAndFlush(
                    RemarkVisitTime.builder()
                            .staff(staff)
                            .visitAt(LocalDateTime.now())
                            .build()
            );
        }).isInstanceOf(PersistenceException.class);
        assertThatThrownBy(() -> {
            entityManager.persistAndFlush(
                    RemarkVisitTime.builder()
                            .staff(staff)
                            .camper(camper)
                            .build()
            );
        }).isInstanceOf(PersistenceException.class);
    }
}
