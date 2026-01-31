package com.fecamp19.backend.models.classroom;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
@EqualsAndHashCode
public class ClassroomStaffPK implements Serializable {
    
    @Column(name = "class_id")
    private Long classId;

    @Column(name = "staff_id")
    private Long staffId;
}
