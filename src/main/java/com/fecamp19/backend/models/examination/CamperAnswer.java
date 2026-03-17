package com.fecamp19.backend.models.examination;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import com.fecamp19.backend.models.BaseEntity;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.*;

import lombok.*;

import com.fecamp19.backend.models.iam.Camper;
import com.fecamp19.backend.enums.TESTTYPE;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.enums.QType;

@Entity
@Table(name = "camper_answer")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@AttributeOverride(name = "id", column = @Column(name = "answer_id"))
public class CamperAnswer extends BaseEntity {
    private String answers;

    @ManyToOne
    @JoinColumn(name = "camper_id", nullable = true)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Camper camper;

    // @Id
    // @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer question_number;

    @Enumerated(EnumType.STRING)
    private TESTTYPE testtype;

    @Enumerated(EnumType.STRING)
    private SUBJECT subject;

    @Enumerated(EnumType.STRING)
    private QType qtype;
}
