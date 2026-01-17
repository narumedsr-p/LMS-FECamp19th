package com.fecamp19.backend.models.classroom;

import java.time.LocalDateTime;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;

import com.fecamp19.backend.models.BaseEntity;
import com.fecamp19.backend.models.iam.Staff;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "remark")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@AttributeOverride(name = "id", column = @Column(name = "remark_id"))
public class Remark extends BaseEntity {

    @ManyToOne
    @JoinColumn(name = "staff_id", nullable = false)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private Staff staff;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime dateTime;
    
    @ManyToOne
    @JoinColumn(name = "baan_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Baan baan;

}
