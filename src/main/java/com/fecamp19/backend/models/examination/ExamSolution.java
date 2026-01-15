package com.fecamp19.backend.models.examination;

import com.fecamp19.backend.models.BaseEntity;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "exam_solution")
@Getter
@Setter
@NoArgsConstructor
//@AllArgsConstructor
@Builder
@AttributeOverride(name = "id", column = @Column(name = "solution_id"))
public class ExamSolution extends BaseEntity {
}
