package com.fecamp19.backend.models.examination;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import com.fecamp19.backend.models.BaseEntity;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.*;
import lombok.*;

import com.fecamp19.backend.models.iam.Camper;
import com.fecamp19.backend.enums.TESTTYPE;
import com.fecamp19.backend.enums.SUBJECT;

import java.time.LocalDateTime;

@Entity
@Table(name = "score")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@AttributeOverride(name = "id", column = @Column(name = "score_id"))
public class Score extends BaseEntity {
    @ManyToOne
    @JoinColumn(name = "camper_id", nullable = true)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Camper camper;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "test_type")
    private TESTTYPE testType;

    @Enumerated(EnumType.STRING)
    private SUBJECT subject;

    private LocalDateTime gradedAt;

    private float score;

}
