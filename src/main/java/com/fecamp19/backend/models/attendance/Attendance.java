package com.fecamp19.backend.models.attendance;

import com.fecamp19.backend.models.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;

@Entity
@Table(name = "attendance")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@AttributeOverride(name = "id", column = @Column(name = "attendance_id"))
public class Attendance extends BaseEntity {

    private LocalDate date;

    private String title;

    private String description;
}
