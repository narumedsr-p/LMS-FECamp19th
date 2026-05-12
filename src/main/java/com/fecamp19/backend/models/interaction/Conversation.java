package com.fecamp19.backend.models.interaction;

import com.fecamp19.backend.models.BaseEntity;
import com.fecamp19.backend.models.classroom.Material;
import com.fecamp19.backend.models.iam.User;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "conversation")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@AttributeOverride(name = "id", column = @Column(name = "conversation_id"))
public class Conversation extends BaseEntity {
    // @Column(nullable = false)
    private String message;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = true)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private User user;

    @ManyToOne
    @JoinColumn(name = "board_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Board board;

    @OneToMany(mappedBy = "conversation")
    private List<Material> materials;

    @PrePersist
    @PreUpdate
    public void touchBoard() {
        if (board != null) {
            board.setUpdatedAt(LocalDateTime.now()); // บังคับให้แม่ Update เวลา
        }
    }
}
