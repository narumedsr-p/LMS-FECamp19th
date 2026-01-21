package com.fecamp19.backend.models.iam;

import com.fecamp19.backend.models.BaseEntity;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "permission")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
//@AllArgsConstructor
@Builder
@AttributeOverride(name = "id", column = @Column(name = "permission_id"))
public class Permission extends BaseEntity {

    @Column(name = "permission_type")
    private String permissionType;

}
