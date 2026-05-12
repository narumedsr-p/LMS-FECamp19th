package com.fecamp19.backend.models.examination;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import com.fecamp19.backend.enums.QType;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.TESTTYPE;
import com.fecamp19.backend.models.BaseEntity;
import com.fecamp19.backend.models.iam.Camper;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "camper_answer")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@AttributeOverride(name = "id", column = @Column(name = "answer_id"))
public class CamperAnswer extends BaseEntity {
    @ManyToOne
    @JoinColumn(name = "camper_id", nullable = true)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Camper camper;

    @Column(name = "question_number")
    private Integer questionNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "test_type")
    private TESTTYPE testType;

    @Enumerated(EnumType.STRING)
    private SUBJECT subject;

    @Enumerated(EnumType.STRING)
    @Column(name = "q_type")
    private QType qType;

    private boolean correct;

    private String answers;
}
