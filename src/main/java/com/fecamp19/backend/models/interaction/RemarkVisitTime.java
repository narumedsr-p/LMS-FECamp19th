package com.fecamp19.backend.models.interaction;

import java.time.LocalDateTime;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import com.fecamp19.backend.models.BaseEntity;
import com.fecamp19.backend.models.iam.Camper;
import com.fecamp19.backend.models.iam.Staff;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
    name = "remark_visit_time",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "unique_staff_id_user_id",
            columnNames = {"staff_id", "user_id"}
        )
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@AttributeOverride(name = "id", column = @Column(name = "remark_visit_time_id"))
public class RemarkVisitTime extends BaseEntity {
    @ManyToOne
    @JoinColumn(name = "staff_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Staff staff;

    @ManyToOne
    @JoinColumn(name = "camper_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Camper camper;

    @Column(nullable = true)
    private LocalDateTime visitAt;
}
