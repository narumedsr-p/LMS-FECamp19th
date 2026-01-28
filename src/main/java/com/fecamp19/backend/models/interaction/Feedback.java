package com.fecamp19.backend.models.interaction;

import com.fecamp19.backend.models.BaseEntity;
import com.fecamp19.backend.models.classroom.Classroom;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "feedback")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@AttributeOverride(name = "id", column = @Column(name = "feedback_id"))
public class Feedback extends BaseEntity {
    @Column(nullable = false)
    private String title;

    private String description;

    @ManyToOne(optional = true)
    @JoinColumn(name = "class_id", nullable = true)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private Classroom classroom;
}
