package com.fecamp19.backend.models.examination;

import com.fecamp19.backend.models.BaseEntity;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.*;

import lombok.*;

import com.fecamp19.backend.enums.TESTTYPE;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.QType;

@Entity
@Table(name = "exam_solution")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@AttributeOverride(name = "id", column = @Column(name = "solution_id"))
public class ExamSolution extends BaseEntity {
    @Enumerated(EnumType.STRING)
    private TESTTYPE testtype;

    @Enumerated(EnumType.STRING)
    private SUBJECT subject;

    @Enumerated(EnumType.STRING)
    private QType qtype;

    // @Id
    // @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer question_number;

    private String exams;

    private String solutions;
}
