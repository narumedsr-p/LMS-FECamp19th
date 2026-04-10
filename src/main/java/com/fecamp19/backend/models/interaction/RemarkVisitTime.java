package com.fecamp19.backend.models.interaction;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import com.fecamp19.backend.models.iam.Camper;
import com.fecamp19.backend.models.iam.Staff;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Entity
@Table(name = "remark_visit_time")
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RemarkVisitTime {

    @EmbeddedId
    private RemarkVisitTimePK id;

    @MapsId("staffId")
    @ManyToOne
    @JoinColumn(name = "staff_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Staff staff;

    @MapsId("camperId")
    @ManyToOne
    @JoinColumn(name = "camper_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Camper camper;

    @Column(name = "visit_at", nullable = false)
    private LocalDateTime visitAt;

    @CreatedDate
    @Column(name = "created_at",updatable = false, nullable = false)
    private LocalDateTime createdAt;
}