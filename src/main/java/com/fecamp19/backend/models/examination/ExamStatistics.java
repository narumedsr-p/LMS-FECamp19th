package com.fecamp19.backend.models.examination;

import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.TESTTYPE;
import com.fecamp19.backend.models.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "exam_statistics",
        uniqueConstraints = @UniqueConstraint(columnNames = {"test_type", "subject"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@AttributeOverride(name = "id", column = @Column(name = "exam_statistics_id"))
public class ExamStatistics extends BaseEntity {

    @Enumerated(EnumType.STRING)
    @Column(name = "test_type", nullable = false)
    private TESTTYPE testType;

    @Enumerated(EnumType.STRING)
    @Column(name = "subject", nullable = false)
    private SUBJECT subject;

    @Column(nullable = false)
    private double mean;

    @Column(nullable = false)
    private double median;

    @Column(name = "max_pct", nullable = false)
    private double max;

    @Column(name = "min_pct", nullable = false)
    private double min;

    @Column(nullable = false)
    private double sd;
}
