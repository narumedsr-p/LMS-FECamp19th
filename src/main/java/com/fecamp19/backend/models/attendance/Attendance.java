package com.fecamp19.backend.models.attendance;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.fecamp19.backend.models.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "attendance")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@AttributeOverride(name = "id", column = @Column(name = "attendance_id"))
@EntityListeners(AuditingEntityListener.class)
public class Attendance extends BaseEntity {

    @OneToMany(mappedBy = "attendance")
    private List<AttendanceLog> attendanceLogs;

    @CreatedDate
    @Column(updatable = false, nullable = false)
    private LocalDateTime date;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;
}
