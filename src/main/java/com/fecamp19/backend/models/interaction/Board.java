package com.fecamp19.backend.models.interaction;

import com.fecamp19.backend.enums.ENGINEERDEPARTMENT;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.models.BaseEntity;
import com.fecamp19.backend.models.classroom.Classroom;
import com.fecamp19.backend.models.iam.Camper;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "board")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@AttributeOverride(name = "id", column = @Column(name = "board_id"))
public class Board extends BaseEntity {
    @Enumerated(EnumType.STRING)
    private SUBJECT subject;

    @Enumerated(EnumType.STRING)
    private ENGINEERDEPARTMENT topic;

    private String description;

    @ManyToOne
    @JoinColumn(name = "classroom_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Classroom classroom;

    private LocalDateTime timestamp;

    private boolean resolved;

    @ManyToOne
    @JoinColumn(name = "camper_id", nullable = true)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private Camper camper;
}
