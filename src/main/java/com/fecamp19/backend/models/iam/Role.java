package com.fecamp19.backend.models.iam;

import com.fecamp19.backend.enums.ENGINEERDEPARTMENT;
import com.fecamp19.backend.models.BaseEntity;
import com.fecamp19.backend.models.classroom.Baan;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "role")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
//@AllArgsConstructor
@Builder
@AttributeOverride(name = "id", column = @Column(name = "role_id"))
public class Role extends BaseEntity {

    @Column(name = "role_name")
    private String roleName;

}
