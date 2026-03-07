package com.fecamp19.backend.models.interaction;

import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.models.BaseEntity;
import com.fecamp19.backend.models.classroom.Classroom;
import com.fecamp19.backend.models.classroom.Material;
import com.fecamp19.backend.models.iam.Camper;
import com.fecamp19.backend.models.iam.User;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Formula;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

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
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private SUBJECT subject;

    @Column(nullable = false)
    private String topic;

    @Column(nullable = false)
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    @JoinColumn(name = "creator_id")
    private User creator;

    private Boolean resolved;

    @ManyToOne
    @JoinColumn(name = "camper_id", nullable = true)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private Camper camper;

    @OneToMany(mappedBy = "board")
    private List<Material> materials;

    @Formula("(SELECT COUNT(*) FROM conversation c WHERE c.board_id = board_id)")
    private Integer interactionCount;

    @OneToMany(
        mappedBy = "board",
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    private List<Conversation> conversations;
}
