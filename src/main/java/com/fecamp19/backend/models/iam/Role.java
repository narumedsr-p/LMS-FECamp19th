package com.fecamp19.backend.models.iam;

import com.fecamp19.backend.enums.ROLE;
import com.fecamp19.backend.models.BaseEntity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.Set;

@Entity
@Table(name = "role")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@AttributeOverride(name = "id", column = @Column(name = "role_id"))
public class Role extends BaseEntity {

    @Column(name = "role_name")
    @Enumerated(EnumType.STRING)
    private ROLE roleName;

    @OneToMany(
            mappedBy = "role",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private Set<RolePermission> rolePermissions;
}
