package com.fecamp19.backend.models.admin;

import com.fecamp19.backend.models.BaseEntity;
import com.fecamp19.backend.models.iam.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "phase_log")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@AttributeOverride(name = "id", column = @Column(name = "phase_log_id"))
public class SitePhaseLog extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "from_phase_id", nullable = false)
    private SitePhase fromPhase;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "to_phase_id", nullable = false)
    private SitePhase toPhase;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "changed_id", nullable = false)
    private User changedBy;
}
