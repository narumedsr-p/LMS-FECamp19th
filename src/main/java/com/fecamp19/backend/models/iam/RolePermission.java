package com.fecamp19.backend.models.iam;

import com.fecamp19.backend.models.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "role_permission",
        uniqueConstraints ={
        @UniqueConstraint(
                name = "unique_role_id_permission_id",
                columnNames = {"role_id", "permission_id"}
        )
        })
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
//@AllArgsConstructor
@Builder
@AttributeOverride(name = "id", column = @Column(name = "role_permission_id"))
public class RolePermission extends BaseEntity {

    @ManyToOne
    @JoinColumn(name = "role_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Role role;

    @ManyToOne
    @JoinColumn(name = "permission_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Permission permission;

}
