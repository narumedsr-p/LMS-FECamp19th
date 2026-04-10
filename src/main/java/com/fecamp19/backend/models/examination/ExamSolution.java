package com.fecamp19.backend.models.examination;

import com.fecamp19.backend.enums.QType;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.TESTTYPE;
import com.fecamp19.backend.models.BaseEntity;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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
    @Column(name = "test_type")
    private TESTTYPE testType;

    @Enumerated(EnumType.STRING)
    private SUBJECT subject;

    @Enumerated(EnumType.STRING)
    @Column(name = "q_type")
    private QType qType;

    @Column(name = "question_number")
    private Integer questionNumber;

    private String exams;

    private String solutions;
}
