package com.fecamp19.backend.models.admin;

import com.fecamp19.backend.models.BaseEntity;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "site_phase")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@AttributeOverride(name = "id", column = @Column(name = "phase_id"))
public class SitePhase extends BaseEntity {
    @Column(name = "phase_name", unique = true, nullable = false)
    private String phaseName;
    @Builder.Default
    @Column(name = "is_active")
    private Boolean isActive = false;
    @Column(nullable = false)
    private String password;
    @Column(name = "phase_order", unique = true)
    private Integer order;
}
