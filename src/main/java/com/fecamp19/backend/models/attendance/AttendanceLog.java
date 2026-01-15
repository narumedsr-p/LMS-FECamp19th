package com.fecamp19.backend.models.attendance;

import com.fecamp19.backend.models.BaseEntity;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "attendance_log")
@Getter
@Setter
@NoArgsConstructor
//@AllArgsConstructor
@Builder
@AttributeOverride(name = "id", column = @Column(name = "attendance_log_id"))
public class AttendanceLog extends BaseEntity {
}
