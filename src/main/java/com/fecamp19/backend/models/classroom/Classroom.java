package com.fecamp19.backend.models.classroom;

import java.util.List;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.models.BaseEntity;
import com.fecamp19.backend.models.interaction.Board;
import com.fecamp19.backend.models.interaction.Feedback;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "classroom")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@AttributeOverride(name = "id", column = @Column(name = "class_id"))
public class Classroom extends BaseEntity {

    @OneToMany(mappedBy = "classroom")
    private List<Announcement> announcements;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SUBJECT subject;
    
    @ManyToOne
    @JoinColumn(name = "baan_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Baan baan;

    @OneToMany(mappedBy = "classroom")
    private List<Board> boards;

    @OneToMany(mappedBy = "classroom")
    private List<Feedback> feedbacks;

    @OneToMany(mappedBy = "classroom")
    private List<Material> materials;

    @OneToMany(mappedBy = "classroom")
    private List<ClassroomStaff> staffs;
}
