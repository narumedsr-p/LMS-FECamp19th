package com.fecamp19.backend.models.classroom;

import java.util.List;

import com.fecamp19.backend.models.BaseEntity;
import com.fecamp19.backend.models.iam.Camper;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "baan")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@AttributeOverride(name = "id", column = @Column(name = "baan_id"))
public class Baan extends BaseEntity {
    @OneToMany(mappedBy = "baan")
    private List<Camper> campers;

    @OneToMany(mappedBy = "baan")
    private List<Classroom> classrooms;

    @Column(nullable = false)
    private String title;
    
    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "schedule_url", columnDefinition = "TEXT")
    private String scheduleUrl;
}
