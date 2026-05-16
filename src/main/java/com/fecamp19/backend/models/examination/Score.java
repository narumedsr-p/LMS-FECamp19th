package com.fecamp19.backend.models.examination;

import java.time.LocalDateTime;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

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

    @Column(name = "graded_at")
    private LocalDateTime gradedAt;

    private float score;

    @Column(name = "full_score")
    private float fullScore;

    @Column(nullable = true)
    private Double percentile;
}
