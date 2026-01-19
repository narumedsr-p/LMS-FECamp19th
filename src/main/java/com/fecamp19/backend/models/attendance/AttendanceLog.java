package com.fecamp19.backend.models.attendance;

import java.time.LocalDateTime;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.fecamp19.backend.models.BaseEntity;
import com.fecamp19.backend.models.iam.Staff;
import com.fecamp19.backend.models.iam.Camper;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "attendance_log")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@AttributeOverride(name = "id", column = @Column(name = "attendance_log_id"))
@EntityListeners(AuditingEntityListener.class)
public class AttendanceLog extends BaseEntity {
 
    @ManyToOne
    @JoinColumn(name = "camper_id")
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private Camper camper;

    @CreatedDate
    @Column(updatable = false, nullable = false)
    private LocalDateTime timestamp;

    @ManyToOne
    @JoinColumn(name = "staff_id")
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private Staff staff;

    @ManyToOne
    @JoinColumn(name = "attendance_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Attendance attendance;
}
