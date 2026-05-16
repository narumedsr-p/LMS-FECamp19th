package com.fecamp19.backend.models.examination;

import com.fecamp19.backend.enums.TESTTYPE;
import com.fecamp19.backend.models.BaseEntity;
import com.fecamp19.backend.models.iam.Camper;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "exam_venue")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@AttributeOverride(name = "id", column = @Column(name = "exam_venue_id"))
public class ExamVenue extends BaseEntity {
    @ManyToOne
    @JoinColumn(name = "camper_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Camper camper;

    @Column(name = "exam_id")
    private String examId;

    @Enumerated(EnumType.STRING)
    @Column(name = "test_type", nullable = false)
    private TESTTYPE testType;

    private String building;

    private String room;

    private Integer seat;
}
