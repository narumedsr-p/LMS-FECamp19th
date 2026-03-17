package com.fecamp19.backend.models.interaction;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@Builder(toBuilder = true)
public class RemarkVisitTimePK implements Serializable {

    @Column(name = "staff_id")
    private Long staffId;

    @Column(name = "camper_id")
    private Long camperId;
}